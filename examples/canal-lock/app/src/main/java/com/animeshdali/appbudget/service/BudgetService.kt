// Watches which app is on screen and puts the blocking panel up when the budget is spent.
// Input  is the committed settings, read fresh on every tick.
// Output is the blocking panel, a notification showing the time left, and the day's total
//   written to the ledger.
// Usage: started by MainActivity once the user turns the limits on, and by BootReceiver
//   after a restart. It is a foreground service, so it keeps running with the app closed.
// The measuring and deciding are not done here. They live in BudgetStatusReader, which the
// screen calls too, so the notification and the screen can never disagree.
package com.animeshdali.appbudget.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import com.animeshdali.appbudget.MainActivity
import com.animeshdali.appbudget.R
import com.animeshdali.appbudget.data.Prefs
import com.animeshdali.appbudget.usage.BlockReason
import com.animeshdali.appbudget.usage.BudgetStatus
import com.animeshdali.appbudget.usage.BudgetStatusReader
import com.animeshdali.appbudget.usage.DailyLedger
import com.animeshdali.appbudget.usage.UsageEventReader
import java.util.TimeZone
import java.util.concurrent.TimeUnit

class BudgetService : Service() {

    private lateinit var prefs: Prefs
    private lateinit var overlay: BlockOverlay
    private val handler = Handler(Looper.getMainLooper())
    private var lastPrunedDate: String? = null

    // The repeating check. Everything the service does happens here.
    private val tick = object : Runnable {
        override fun run() {
            try {
                check()
            } catch (e: Exception) {
                // A thrown tick must not kill the service, or the limits quietly stop
                // applying while the notification still says they are on.
                overlay.hide()
                updateNotification(getString(R.string.note_paused), getString(R.string.note_paused_why))
            }
            handler.postDelayed(this, TICK_MILLIS)
        }
    }

    override fun onCreate() {
        super.onCreate()
        prefs = Prefs(this)
        overlay = BlockOverlay(this)
        createNotificationChannel()
        startForeground(NOTIFICATION_ID, buildNotification(getString(R.string.note_starting), ""))
        handler.post(tick)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // START_STICKY so Android brings the service back if it kills it for memory.
        return START_STICKY
    }

    override fun onDestroy() {
        handler.removeCallbacks(tick)
        overlay.hide()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    // Function that does one round of the work: measure, decide, act.
    private fun check() {
        // Step 1: Without usage access there is nothing to measure, so say so rather than
        // sitting there looking as though the limits are on.
        if (!UsageEventReader.hasUsageAccess(this)) {
            overlay.hide()
            updateNotification(getString(R.string.note_access), getString(R.string.note_access_why))
            return
        }

        // Step 2: Measure and decide. writeLedger is true here because the service is what
        // keeps the record the weekly total is built from.
        val now = System.currentTimeMillis()
        val status = BudgetStatusReader.read(this, prefs, nowMillis = now, writeLedger = true)

        // Step 3: Trim the stored history once a day, so the store does not grow for ever.
        val zone = TimeZone.getDefault()
        val todayKey = DailyLedger.dateKey(now, zone)
        if (lastPrunedDate != todayKey) {
            prefs.pruneDailyTotals(now, zone)
            lastPrunedDate = todayKey
        }

        // Step 4: Act. The overlay needs its own permission, and the user can revoke it at
        // any time, so this is checked every tick rather than once at startup.
        if (status.decision.shouldBlock && BlockOverlay.hasOverlayPermission(this)) {
            val appLabel = labelFor(status.currentPackage)
            val detail = when (status.decision.reason) {
                BlockReason.WEEKLY_EXHAUSTED ->
                    getString(R.string.blocked_week)
                BlockReason.DAILY_EXHAUSTED ->
                    getString(R.string.blocked_today)
                else -> getString(R.string.blocked)
            }
            overlay.show(getString(R.string.blocked_title, appLabel), detail)
        } else {
            overlay.hide()
        }

        // Step 5: Keep the notification honest about what is going on.
        updateNotification(summaryLine(status), remainingLine(status))
    }

    // Function that writes the notification's first line.
    // Variables:
    // status is this tick's measurement.
    // Returns the line.
    private fun summaryLine(status: BudgetStatus): String = when {
        !status.insideWindow -> getString(R.string.note_starts_at, clock(status.settings.windowStartMinuteOfDay))
        status.decision.shouldBlock -> getString(R.string.note_blocking)
        else -> getString(R.string.limits_on)
    }

    // Function that writes the notification's second line.
    // Variables:
    // status is this tick's measurement.
    // Returns the line.
    private fun remainingLine(status: BudgetStatus): String {
        val parts = mutableListOf<String>()
        status.decision.dailyRemainingMillis?.let { parts.add(getString(R.string.note_left_today, duration(it))) }
        status.decision.weeklyRemainingMillis?.let { parts.add(getString(R.string.also_week, duration(it))) }
        if (parts.isEmpty()) parts.add(getString(R.string.no_limit))
        // A day with no record makes the weekly total a floor rather than an exact figure,
        // so say so rather than quietly reporting a number that is too generous.
        if (status.daysWithNoRecord.isNotEmpty()) {
            val gaps = status.daysWithNoRecord.size
            parts.add(resources.getQuantityString(R.plurals.not_recorded, gaps, gaps))
        }
        return parts.joinToString(" · ")
    }

    // Function that turns milliseconds into a short readable duration.
    // Variables:
    // millis is the duration.
    // Returns text such as "12 min" or "1 h 05 min".
    private fun duration(millis: Long): String {
        val totalMinutes = TimeUnit.MILLISECONDS.toMinutes(maxOf(0L, millis))
        return if (totalMinutes < 60) {
            getString(R.string.minutes, totalMinutes)
        } else {
            getString(R.string.hours_minutes, totalMinutes / 60, totalMinutes % 60)
        }
    }

    // Function that writes a minute-of-day as a clock time.
    // Variables:
    // minuteOfDay is minutes from midnight.
    // Returns text such as "17:00".
    private fun clock(minuteOfDay: Int): String =
        String.format("%02d:%02d", minuteOfDay / 60, minuteOfDay % 60)

    // Function that looks up an app's own name for the blocking panel.
    // Variables:
    // packageName is the app, or null.
    // Returns the app's label, or the package name when it cannot be read.
    private fun labelFor(packageName: String?): String {
        if (packageName == null) return getString(R.string.this_app)
        return try {
            val pm = packageManager
            pm.getApplicationLabel(pm.getApplicationInfo(packageName, 0)).toString()
        } catch (e: Exception) {
            packageName
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = getSystemService(NotificationManager::class.java) ?: return
        val channel = NotificationChannel(
            CHANNEL_ID,
            getString(R.string.app_name),
            // Low, so the running notification does not make a sound every time it updates.
            NotificationManager.IMPORTANCE_LOW,
        ).apply {
            description = getString(R.string.note_channel_why)
            setShowBadge(false)
        }
        manager.createNotificationChannel(channel)
    }

    private fun buildNotification(title: String, text: String): Notification {
        val openApp = PendingIntent.getActivity(
            this,
            0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE,
        )
        return Notification.Builder(this, CHANNEL_ID)
            .setContentTitle(title)
            .setContentText(text)
            .setSmallIcon(R.drawable.ic_notification)
            .setColor(getColor(R.color.green))
            .setContentIntent(openApp)
            .setOngoing(true)
            .build()
    }

    private fun updateNotification(title: String, text: String) {
        val manager = getSystemService(NotificationManager::class.java) ?: return
        manager.notify(NOTIFICATION_ID, buildNotification(title, text))
    }

    companion object {
        private const val CHANNEL_ID = "app_budget_running"
        private const val NOTIFICATION_ID = 1001

        // How often to check. Two seconds keeps the overshoot past the budget small without
        // noticeably costing battery, because each tick is a cheap read of an in-memory log.
        private const val TICK_MILLIS = 2_000L

        // Function that starts the service.
        // Variables:
        // context is any context.
        fun start(context: Context) {
            val intent = Intent(context, BudgetService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }

        // Function that stops the service.
        // Variables:
        // context is any context.
        fun stop(context: Context) {
            context.stopService(Intent(context, BudgetService::class.java))
        }
    }
}
