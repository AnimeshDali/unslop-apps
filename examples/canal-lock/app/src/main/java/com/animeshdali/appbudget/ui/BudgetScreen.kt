// The app's screen: the lock with the time that is left, and below it everything that is set once.
// Input  is the settings store and callbacks into Android for permissions and the service.
// Output is saved settings and a started or stopped service.
// Every save runs through SettingsGuard, as before. Nothing here decides what the lock allows.
package com.animeshdali.appbudget.ui

import android.content.Context
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.animeshdali.appbudget.R
import com.animeshdali.appbudget.data.Prefs
import com.animeshdali.appbudget.ui.lock.LockStage
import com.animeshdali.appbudget.ui.lock.WIDEST
import com.animeshdali.appbudget.ui.lock.leftNow
import com.animeshdali.appbudget.ui.lock.lockPose
import com.animeshdali.appbudget.ui.theme.Ochre
import com.animeshdali.appbudget.usage.BudgetSettings
import com.animeshdali.appbudget.usage.BudgetStatus
import com.animeshdali.appbudget.usage.BudgetStatusReader
import com.animeshdali.appbudget.usage.SettingsGuard
import java.text.DateFormat
import java.util.Calendar
import java.util.Date
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.delay

// How often the screen refreshes its figures while it is open.
private const val REFRESH_MILLIS = 3_000L

// The sliders. The last step of each is "no limit".
private const val DAILY_STEP = 5
private const val DAILY_STEPS = 37          // up to 3 hours, and then none
private const val WEEKLY_STEP = 30
private const val WEEKLY_STEPS = 43         // up to 21 hours, and then none
private const val START_STEP = 30

// The lock lengths the user may choose from. The first ends at midnight.
private val LOCK_CHOICES = listOf(
    R.string.lock_today to -1L,
    R.string.lock_day to TimeUnit.HOURS.toMillis(24),
    R.string.lock_week to TimeUnit.DAYS.toMillis(7),
    R.string.lock_month to TimeUnit.DAYS.toMillis(30),
)

private val EDGE = 24.dp

@Composable
fun BudgetScreen(
    prefs: Prefs,
    hasUsageAccess: () -> Boolean,
    hasOverlayPermission: () -> Boolean,
    onOpenUsageAccessSettings: () -> Unit,
    onOpenOverlaySettings: () -> Unit,
    onOpenBatterySettings: () -> Unit,
    onStartService: () -> Unit,
    onStopService: () -> Unit,
) {
    val context = LocalContext.current

    // Step 1: The saved settings, and the edited copy the user is working on.
    var committed by remember { mutableStateOf(prefs.loadSettings()) }
    var draft by remember { mutableStateOf(committed) }
    var status by remember { mutableStateOf<BudgetStatus?>(null) }
    var refusals by remember { mutableStateOf<List<String>>(emptyList()) }
    var serviceOn by remember { mutableStateOf(prefs.isServiceWanted()) }
    var usageAccess by remember { mutableStateOf(hasUsageAccess()) }
    var overlayAccess by remember { mutableStateOf(hasOverlayPermission()) }
    var now by remember { mutableStateOf(System.currentTimeMillis()) }
    var choosing by remember { mutableStateOf(false) }
    val apps = remember { InstalledApps.list(context) }

    // Step 2: The sounds, with their own switch.
    val look = remember { context.getSharedPreferences("look", Context.MODE_PRIVATE) }
    var sounds by remember { mutableStateOf(look.getBoolean("sounds", true)) }
    val speaker = remember { Speaker(context) }
    speaker.on = sounds
    DisposableEffect(speaker) { onDispose { speaker.close() } }

    // Step 3: Refresh the figures and the permissions while the screen is open. writeLedger is left
    // false, so opening the app never changes the record.
    LaunchedEffect(Unit) {
        while (true) {
            now = System.currentTimeMillis()
            usageAccess = hasUsageAccess()
            overlayAccess = hasOverlayPermission()
            committed = prefs.loadSettings()
            status = if (usageAccess) {
                BudgetStatusReader.read(context, prefs, nowMillis = now, writeLedger = false)
            } else {
                null
            }
            delay(REFRESH_MILLIS)
        }
    }

    val locked = committed.isLockedAt(now)
    fun turn(on: Boolean) {
        serviceOn = on
        prefs.setServiceWanted(on)
        if (on) onStartService() else onStopService()
    }

    CompositionLocalProvider(LocalSpeaker provides speaker) {
        Scaffold(
            bottomBar = {
                if (draft != committed) {
                    SaveBar(
                        refusals = refusals,
                        onSave = {
                            val verdict = SettingsGuard.check(committed, draft, System.currentTimeMillis())
                            if (verdict.allowed) {
                                prefs.saveSettings(draft)
                                committed = draft
                                refusals = emptyList()
                            } else {
                                refusals = verdict.refusals
                            }
                        },
                        onUndo = {
                            draft = committed
                            refusals = emptyList()
                        },
                    )
                }
            },
        ) { inner ->
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(bottom = inner.calculateBottomPadding() + 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                // ---- The lock, and what is left ----------------------------------------------
                item {
                    LockStage(
                        pose = lockPose(status, serviceOn && usageAccess, locked),
                        behindStatusBar = inner.calculateTopPadding(),
                    )
                }
                item {
                    Part(top = 16.dp) {
                        Headline(status, serviceOn, usageAccess)
                        Spacer(Modifier.height(24.dp))
                        // One main button, for whatever comes next.
                        when {
                            !usageAccess -> PrintButton(onOpenUsageAccessSettings, Modifier.fillMaxWidth(), PrintInk.Brick) {
                                Text(stringResource(R.string.grant_usage))
                            }
                            !serviceOn -> PrintButton({ turn(true) }, Modifier.fillMaxWidth(), PrintInk.Brick) {
                                Text(stringResource(R.string.turn_on))
                            }
                            locked -> Text(
                                stringResource(R.string.locked_until, moment(committed.lockedUntilMillis)),
                                style = MaterialTheme.typography.titleMedium,
                            )
                            else -> PrintButton({ choosing = true }, Modifier.fillMaxWidth(), PrintInk.Brick) {
                                Text(stringResource(R.string.lock))
                            }
                        }
                        if (usageAccess && !overlayAccess) {
                            Spacer(Modifier.height(24.dp))
                            Permission(stringResource(R.string.overlay), stringResource(R.string.overlay_why), false, onOpenOverlaySettings)
                        }
                    }
                }

                // ---- The limits --------------------------------------------------------------
                item {
                    Part(stringResource(R.string.limits)) {
                        // Whether they may be switched off is SettingsGuard's rule, asked rather than repeated.
                        val mayStop = SettingsGuard.mayStopService(committed, now)
                        SwitchRow(
                            name = stringResource(R.string.limits_on),
                            note = if (!mayStop && serviceOn) stringResource(R.string.limits_locked) else null,
                            on = serviceOn,
                            enabled = mayStop || !serviceOn,
                        ) { wanted -> if (wanted || mayStop) turn(wanted) }
                        Spacer(Modifier.height(16.dp))
                        WaterSlider(
                            name = stringResource(R.string.daily),
                            said = limitSaid(draft.dailyBudgetMillis),
                            step = stepOf(draft.dailyBudgetMillis, DAILY_STEP, DAILY_STEPS),
                            steps = DAILY_STEPS,
                            onStep = { draft = draft.copy(dailyBudgetMillis = millisOf(it, DAILY_STEP, DAILY_STEPS)) },
                        )
                        Spacer(Modifier.height(16.dp))
                        WaterSlider(
                            name = stringResource(R.string.weekly),
                            said = limitSaid(draft.weeklyBudgetMillis),
                            step = stepOf(draft.weeklyBudgetMillis, WEEKLY_STEP, WEEKLY_STEPS),
                            steps = WEEKLY_STEPS,
                            onStep = { draft = draft.copy(weeklyBudgetMillis = millisOf(it, WEEKLY_STEP, WEEKLY_STEPS)) },
                        )
                        Spacer(Modifier.height(16.dp))
                        WaterSlider(
                            name = stringResource(R.string.starts),
                            said = clock(draft.windowStartMinuteOfDay),
                            step = draft.windowStartMinuteOfDay / START_STEP,
                            steps = draft.windowEndMinuteOfDay / START_STEP - 1,
                            onStep = { draft = draft.copyWindowStart(it * START_STEP) },
                        )
                        Quiet(stringResource(R.string.starts_why, clock(draft.windowEndMinuteOfDay)))
                    }
                }

                // ---- The apps ----------------------------------------------------------------
                item {
                    Part(stringResource(R.string.apps)) {
                        val n = draft.watchedPackages.size
                        Quiet(pluralStringResource(R.plurals.apps_chosen, n, n))
                    }
                }
                // The chosen ones first, so a long list does not hide what is already set.
                val ordered = apps.sortedWith(
                    compareByDescending<InstalledApp> { it.packageName in committed.watchedPackages }.thenBy { it.label.lowercase() },
                )
                items(ordered, key = { it.packageName }) { app ->
                    val chosen = app.packageName in draft.watchedPackages
                    AppRow(
                        label = app.label,
                        chosen = chosen,
                        // While locked an app may be added but not taken off.
                        enabled = !(locked && app.packageName in committed.watchedPackages),
                    ) { want ->
                        draft = draft.copy(
                            watchedPackages = if (want) draft.watchedPackages + app.packageName else draft.watchedPackages - app.packageName,
                        )
                    }
                }

                // ---- Everything set once -------------------------------------------------------
                item {
                    Part(stringResource(R.string.this_phone)) {
                        Permission(stringResource(R.string.usage), stringResource(R.string.usage_why), usageAccess, onOpenUsageAccessSettings)
                        Spacer(Modifier.height(16.dp))
                        Permission(stringResource(R.string.overlay), stringResource(R.string.overlay_why), overlayAccess, onOpenOverlaySettings)
                        Spacer(Modifier.height(16.dp))
                        Text(stringResource(R.string.battery), style = MaterialTheme.typography.bodyLarge)
                        Quiet(stringResource(R.string.battery_why))
                        Spacer(Modifier.height(12.dp))
                        PrintButton(onOpenBatterySettings) { Text(stringResource(R.string.battery_open)) }
                        Spacer(Modifier.height(16.dp))
                        SwitchRow(stringResource(R.string.sounds), null, sounds, true) {
                            sounds = it
                            look.edit().putBoolean("sounds", it).apply()
                        }
                    }
                }
            }
        }

        if (choosing) {
            LockDialog(
                onClose = { choosing = false },
                onLock = { span ->
                    choosing = false
                    val until = if (span < 0) endOfToday(now) else now + span
                    val proposed = committed.copy(lockedUntilMillis = until)
                    val verdict = SettingsGuard.check(committed, proposed, now)
                    if (verdict.allowed) {
                        prefs.saveSettings(proposed)
                        committed = proposed
                        draft = proposed
                        refusals = emptyList()
                        // A lock with the limits off would do nothing, so turn them on.
                        if (!serviceOn) turn(true)
                        speaker.play(Struck(Material.METAL, 0.7, 0.4))
                    } else {
                        refusals = verdict.refusals
                    }
                },
            )
        }
    }
}

// ---- What is left ------------------------------------------------------------------------------

// The figure the whole page is for, in painted letters, and one or two quiet lines beneath it.
@Composable
private fun Headline(status: BudgetStatus?, serviceOn: Boolean, usageAccess: Boolean) {
    val left = status?.let { leftNow(it) }
    when {
        !usageAccess -> Say(stringResource(R.string.no_reading), stringResource(R.string.usage_why))
        !serviceOn -> Say(stringResource(R.string.off), stringResource(R.string.off_why))
        status == null -> Say(stringResource(R.string.measuring), null)
        !status.insideWindow -> Say(
            stringResource(R.string.starts_at, clock(status.settings.windowStartMinuteOfDay)),
            stringResource(R.string.starts_at_why),
        )
        left == null -> Say(stringResource(R.string.no_limit), stringResource(R.string.no_limit_why))
        else -> {
            Figure(left.millis)
            Text(
                stringResource(if (left.weekly) R.string.left_week else R.string.left_today),
                style = MaterialTheme.typography.titleMedium,
            )
            val week = status.decision.weeklyRemainingMillis
            if (!left.weekly && week != null) Quiet(stringResource(R.string.also_week, duration(week)))
            val gaps = status.daysWithNoRecord.size
            if (gaps > 0) Quiet(pluralStringResource(R.plurals.no_record, gaps, gaps))
        }
    }
}

@Composable
private fun Say(what: String, why: String?) {
    Text(what, style = MaterialTheme.typography.headlineMedium, modifier = Modifier.semantics { heading() })
    if (why != null) Quiet(why)
}

// The time, with the units smaller than the numbers, and an ochre shade to the letters.
@Composable
private fun Figure(millis: Long) {
    val minutes = TimeUnit.MILLISECONDS.toMinutes(maxOf(0L, millis))
    val units = SpanStyle(fontSize = 28.sp)
    val hour = stringResource(R.string.unit_hour)
    val minute = stringResource(R.string.unit_minute)
    val said = buildAnnotatedString {
        if (minutes >= 60) {
            append("${minutes / 60}")
            withStyle(units) { append(" $hour ") }
            append("${minutes % 60}".padStart(2, '0'))
        } else {
            append("$minutes")
        }
        withStyle(units) { append(" $minute") }
    }
    val by = with(LocalDensity.current) { 3.dp.toPx() }
    Text(said, style = MaterialTheme.typography.displayLarge.copy(shadow = Shadow(Ochre, Offset(by, by), 0f)))
}

// ---- The parts of the page -----------------------------------------------------------------------

// A section: a painted label with one long cut above it, and what belongs to it close below.
@Composable
private fun Part(title: String? = null, top: androidx.compose.ui.unit.Dp = 32.dp, content: @Composable () -> Unit) {
    Column(Modifier.widthIn(max = WIDEST).fillMaxWidth().padding(start = EDGE, end = EDGE, top = top)) {
        if (title != null) {
            val ink = MaterialTheme.colorScheme.outlineVariant
            Canvas(Modifier.fillMaxWidth().height(4.dp)) {
                drawPath(Path().apply { gouge(Offset(0f, size.height / 2f), Offset(size.width, size.height / 2f), size.height / 2f) }, ink)
            }
            Spacer(Modifier.height(16.dp))
            Text(title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.semantics { heading() })
            Spacer(Modifier.height(8.dp))
        }
        content()
    }
}

@Composable
private fun Quiet(text: String) =
    Text(text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

@Composable
private fun SwitchRow(name: String, note: String?, on: Boolean, enabled: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .toggleable(value = on, enabled = enabled, role = Role.Switch, onValueChange = onChange),
    ) {
        Column(Modifier.weight(1f)) {
            Text(name, style = MaterialTheme.typography.bodyLarge)
            if (note != null) Quiet(note)
        }
        Switch(checked = on, onCheckedChange = null, enabled = enabled)
    }
}

@Composable
private fun AppRow(label: String, chosen: Boolean, enabled: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .widthIn(max = WIDEST)
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .toggleable(value = chosen, enabled = enabled, role = Role.Checkbox, onValueChange = onChange)
            .padding(horizontal = EDGE),
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
        Checkbox(checked = chosen, onCheckedChange = null, enabled = enabled)
    }
}

@Composable
private fun Permission(name: String, why: String, granted: Boolean, onFix: () -> Unit) {
    Row(verticalAlignment = Alignment.Bottom) {
        Text(name, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
        if (granted) Quiet(stringResource(R.string.granted))
    }
    Quiet(why)
    if (!granted) {
        Spacer(Modifier.height(12.dp))
        PrintButton(onFix) { Text(stringResource(R.string.grant)) }
    }
}

// Shown only when there is something to save.
@Composable
private fun SaveBar(refusals: List<String>, onSave: () -> Unit, onUndo: () -> Unit) {
    Surface(color = MaterialTheme.colorScheme.surfaceContainer) {
        Box(Modifier.fillMaxWidth().navigationBarsPadding(), contentAlignment = Alignment.Center) {
            Column(Modifier.widthIn(max = WIDEST).fillMaxWidth().padding(horizontal = EDGE, vertical = 16.dp)) {
                refusals.forEach { Text(it, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.error) }
                if (refusals.isNotEmpty()) Spacer(Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    PrintButton(onSave, Modifier.weight(1f), settle = false) { Text(stringResource(R.string.save)) }
                    TextButton(onClick = onUndo) { Text(stringResource(R.string.undo)) }
                }
            }
        }
    }
}

// The question before the lock shuts.
@Composable
private fun LockDialog(onClose: () -> Unit, onLock: (Long) -> Unit) {
    Dialog(onDismissRequest = onClose) {
        LockChoices(onClose, onLock)
    }
}

@Composable
internal fun LockChoices(onClose: () -> Unit, onLock: (Long) -> Unit) {
    Surface(color = MaterialTheme.colorScheme.surface, shape = MaterialTheme.shapes.large) {
        Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(stringResource(R.string.lock_title), style = MaterialTheme.typography.headlineMedium, modifier = Modifier.semantics { heading() })
            Text(stringResource(R.string.lock_why), style = MaterialTheme.typography.bodyLarge)
            Quiet(stringResource(R.string.lock_honest))
            for ((name, span) in LOCK_CHOICES) {
                PrintButton({ onLock(span) }, Modifier.fillMaxWidth()) { Text(stringResource(name)) }
            }
            TextButton(onClick = onClose, modifier = Modifier.align(Alignment.CenterHorizontally)) { Text(stringResource(R.string.not_now)) }
        }
    }
}

// ---- Numbers into words ---------------------------------------------------------------------------

private fun stepOf(millis: Long, minutes: Int, steps: Int): Int =
    if (millis < 0) steps else (TimeUnit.MILLISECONDS.toMinutes(millis).toInt() / minutes).coerceAtMost(steps - 1)

private fun millisOf(step: Int, minutes: Int, steps: Int): Long =
    if (step >= steps) -1L else TimeUnit.MINUTES.toMillis(step.toLong() * minutes)

@Composable
private fun limitSaid(millis: Long): String = if (millis < 0) stringResource(R.string.no_limit) else duration(millis)

@Composable
private fun duration(millis: Long): String {
    val minutes = TimeUnit.MILLISECONDS.toMinutes(maxOf(0L, millis)).toInt()
    return if (minutes < 60) {
        stringResource(R.string.minutes, minutes)
    } else {
        stringResource(R.string.hours_minutes, minutes / 60, minutes % 60)
    }
}

// Function that writes a minute of the day as a clock time.
private fun clock(minuteOfDay: Int): String = String.format("%02d:%02d", minuteOfDay / 60, minuteOfDay % 60)

// Function that writes a moment the way the phone's language does.
private fun moment(millis: Long): String =
    DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT).format(Date(millis))

// Function that changes the window's start while keeping it inside the day and before the end.
private fun BudgetSettings.copyWindowStart(minute: Int): BudgetSettings {
    if (minute < 0 || minute >= windowEndMinuteOfDay) return this
    return copy(windowStartMinuteOfDay = minute)
}

// Function that gives the last millisecond of today, for the "rest of today" lock.
private fun endOfToday(nowMillis: Long): Long = Calendar.getInstance().apply {
    timeInMillis = nowMillis
    set(Calendar.HOUR_OF_DAY, 23)
    set(Calendar.MINUTE, 59)
    set(Calendar.SECOND, 59)
    set(Calendar.MILLISECOND, 0)
}.timeInMillis
