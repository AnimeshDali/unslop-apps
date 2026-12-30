// Draws one released version of Danfe Watch to PNG files: its main screen, the whole page, and
// the screen that covers an app when its time runs out.
// Input  is the app's own code at that version, and sample settings stored by the test.
// Output is app/build/outputs/roborazzi/{screen,page,blocked}.png.
//
// The same file is used for every version, so the pictures differ only by the app's own code.
// Usage: see .github/workflows/render-danfe-watch.yml
package com.animeshdali.appbudget

import android.content.Intent
import android.content.pm.ActivityInfo
import android.content.pm.ApplicationInfo
import android.content.pm.ResolveInfo
import android.provider.Settings
import android.view.ContextThemeWrapper
import android.view.View
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.animeshdali.appbudget.data.Prefs
import com.animeshdali.appbudget.service.BlockOverlay
import com.animeshdali.appbudget.ui.BudgetScreen
import com.animeshdali.appbudget.usage.BudgetSettings
import com.github.takahirom.roborazzi.captureRoboImage
import java.util.concurrent.TimeUnit
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

// Sample apps, so the list has something in it. The first two are the ones being limited.
private val SAMPLE_APPS = listOf(
    "com.instagram.android" to "Instagram",
    "com.reddit.frontpage" to "Reddit",
    "sample.calendar" to "Calendar",
    "sample.camera" to "Camera",
    "sample.clock" to "Clock",
    "sample.maps" to "Maps",
    "sample.messages" to "Messages",
    "sample.photos" to "Photos",
)

@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h891dp-xhdpi")
class Shots {

    private val app get() = RuntimeEnvironment.getApplication()

    @Before
    fun setUp() {
        // Step 1: Turn animations off, so a picture is the same every time.
        Settings.Global.putFloat(app.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 0f)

        // Step 2: Put the sample apps on the phone.
        val launchable = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        val found = SAMPLE_APPS.map { (id, label) ->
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

        // Step 3: Store sample limits that run all day, so the time of the test does not matter.
        val prefs = Prefs(app)
        prefs.saveSettings(
            BudgetSettings(
                watchedPackages = setOf("com.instagram.android", "com.reddit.frontpage"),
                dailyBudgetMillis = TimeUnit.MINUTES.toMillis(30),
                weeklyBudgetMillis = TimeUnit.MINUTES.toMillis(180),
                windowStartMinuteOfDay = 0,
                windowEndMinuteOfDay = 24 * 60,
            ),
        )
        prefs.setServiceWanted(true)
    }

    private fun draw(name: String) = captureRoboImage("build/outputs/roborazzi/$name.png") {
        Themed {
            BudgetScreen(
                prefs = Prefs(app),
                hasUsageAccess = { true },
                hasOverlayPermission = { true },
                onOpenUsageAccessSettings = {},
                onOpenOverlaySettings = {},
                onOpenBatterySettings = {},
                onStartService = {},
                onStopService = {},
            )
        }
    }

    @Test
    fun `the main screen`() = draw("screen")

    @Test
    @Config(qualifiers = "w411dp-h2600dp-xhdpi")
    fun `the whole page`() = draw("page")

    @Test
    fun `the blocking screen`() {
        captureRoboImage("build/outputs/roborazzi/blocked.png") {
            AndroidView(
                factory = {
                    // A service draws this window with the app's own theme.
                    val themed = ContextThemeWrapper(app, app.applicationInfo.theme)
                    val text = String::class.java
                    val build = BlockOverlay::class.java.declaredMethods
                        .first { m -> m.name.startsWith("buildView") && m.parameterTypes.toList() == listOf(text, text) }
                    build.isAccessible = true
                    build.invoke(
                        BlockOverlay(themed),
                        "Instagram is out of time",
                        "Today's time is used up. It resets tomorrow.",
                    ) as View
                },
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}
