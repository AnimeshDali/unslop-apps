// Draws the screens that the shared test in examples/danfe-watch/render does not: time partly used,
// the other states, the dark page, large text and a small phone.
// Input  is the app's own code, and sample settings and sample use stored by the test.
// Output is app/build/outputs/roborazzi/*.png.
package com.animeshdali.appbudget

import android.app.usage.UsageEvents
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.Intent
import android.content.pm.ActivityInfo
import android.content.pm.ApplicationInfo
import android.content.pm.ResolveInfo
import android.provider.Settings
import android.view.ContextThemeWrapper
import android.view.View
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.animeshdali.appbudget.data.Prefs
import com.animeshdali.appbudget.service.BlockOverlay
import com.animeshdali.appbudget.ui.BudgetScreen
import com.animeshdali.appbudget.ui.LockChoices
import com.animeshdali.appbudget.usage.BudgetSettings
import com.github.takahirom.roborazzi.captureRoboImage
import java.util.Calendar
import java.util.concurrent.TimeUnit
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

private const val PHONE = "w411dp-h891dp-xhdpi"
private const val PHONE_NIGHT = "w411dp-h891dp-night-xhdpi"

@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = PHONE)
class CanalShots {

    private val app get() = RuntimeEnvironment.getApplication()

    @Before
    fun setUp() {
        Settings.Global.putFloat(app.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 0f)
        val launchable = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        val found = listOf("com.instagram.android" to "Instagram", "com.reddit.frontpage" to "Reddit", "sample.maps" to "Maps").map { (id, label) ->
            ResolveInfo().apply {
                nonLocalizedLabel = label
                activityInfo = ActivityInfo().apply {
                    packageName = id
                    name = "$id.Main"
                    applicationInfo = ApplicationInfo().apply { packageName = id }
                }
            }
        }
        @Suppress("DEPRECATION")
        shadowOf(app.packageManager).addResolveInfoForIntent(launchable, found)
        store()
    }

    private fun store(start: Int = 0, lockedFor: Long = 0L, on: Boolean = true) {
        val prefs = Prefs(app)
        prefs.saveSettings(
            BudgetSettings(
                watchedPackages = setOf("com.instagram.android", "com.reddit.frontpage"),
                dailyBudgetMillis = TimeUnit.MINUTES.toMillis(30),
                weeklyBudgetMillis = TimeUnit.MINUTES.toMillis(180),
                windowStartMinuteOfDay = start,
                windowEndMinuteOfDay = 24 * 60,
                lockedUntilMillis = if (lockedFor > 0) System.currentTimeMillis() + lockedFor else 0L,
            ),
        )
        prefs.setServiceWanted(on)
    }

    // Sample use: one of the limited apps has been open until now.
    private fun use(seconds: Long) {
        val manager = app.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
        val now = System.currentTimeMillis()
        shadowOf(manager).addEvent("com.instagram.android", now - seconds * 1000L, UsageEvents.Event.MOVE_TO_FOREGROUND)
    }

    private fun draw(name: String, usageAccess: Boolean = true) = captureRoboImage("build/outputs/roborazzi/$name.png") {
        Themed {
            BudgetScreen(Prefs(app), { usageAccess }, { true }, {}, {}, {}, {}, {})
        }
    }

    private fun drawBlocked(name: String) = captureRoboImage("build/outputs/roborazzi/$name.png") {
        AndroidView(
            factory = { context ->
                val build = BlockOverlay::class.java.getDeclaredMethod("buildView", String::class.java, String::class.java)
                build.isAccessible = true
                build.invoke(BlockOverlay(ContextThemeWrapper(context, app.applicationInfo.theme)), "Instagram is out of time", "Today's time is used up. It resets tomorrow.") as View
            },
            modifier = Modifier.fillMaxSize(),
        )
    }

    @Test
    fun `some time used`() { use(690); draw("used") }

    @Test
    @Config(qualifiers = PHONE_NIGHT)
    fun `some time used, by night`() { use(690); draw("used-night") }

    @Test
    fun `all of it used`() { use(1900); draw("empty") }

    @Test
    fun `before the hours begin`() {
        // The window opens in the last minutes of the day, so that the test always comes before it.
        if (Calendar.getInstance().get(Calendar.HOUR_OF_DAY) < 23) { store(start = 23 * 60 + 30); draw("waiting") }
    }

    @Test
    fun `limits off`() { store(on = false); draw("off") }

    @Test
    fun `settings locked`() { store(lockedFor = TimeUnit.DAYS.toMillis(7)); use(300); draw("locked") }

    @Test
    fun `no permission yet`() = draw("no-access", usageAccess = false)

    @Test
    @Config(qualifiers = PHONE_NIGHT)
    fun `the blocking screen by night`() = drawBlocked("blocked-night")

    @Test
    @Config(qualifiers = "w891dp-h411dp-land-xhdpi")
    fun `the blocking screen on its side`() = drawBlocked("blocked-side")

    @Test
    @Config(qualifiers = "w320dp-h568dp-xhdpi")
    fun `a small phone`() { use(690); draw("small") }

    @Test
    @Config(qualifiers = "w411dp-h2200dp-xhdpi")
    fun `the largest text`() {
        RuntimeEnvironment.setFontScale(2f)
        use(690)
        draw("large-text")
    }

    @Test
    @Config(qualifiers = "w800dp-h1100dp-mdpi")
    fun `a tablet`() { use(690); draw("tablet") }

    @Test
    fun `the question before locking`() = captureRoboImage("build/outputs/roborazzi/question.png") {
        Themed { LockChoices({}, {}) }
    }

    @Test
    fun `the icon`() = captureRoboImage("build/outputs/roborazzi/icon.png") {
        Box(Modifier.padding(8.dp).size(72.dp).clip(CircleShape).background(Color(0xFFEAD9B2))) {
            Image(painterResource(R.drawable.ic_launcher_foreground), null, Modifier.requiredSize(108.dp))
        }
    }
}
