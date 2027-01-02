// Draws the full-screen blocking panel over whatever app is on screen.
// Input  is the app context and the message to show.
// Output is a window added to or removed from the screen.
// Built from plain Views rather than Compose, because an overlay window has no Activity to
// give Compose the lifecycle owners it needs.
package com.animeshdali.appbudget.service

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.graphics.Typeface
import android.os.Build
import android.provider.Settings
import android.util.TypedValue
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.compose.ui.graphics.toArgb
import com.animeshdali.appbudget.R
import com.animeshdali.appbudget.ui.LivingView
import com.animeshdali.appbudget.ui.lock.LOCK_TALL
import com.animeshdali.appbudget.ui.lock.LockInks
import com.animeshdali.appbudget.ui.lock.LockPose
import com.animeshdali.appbudget.ui.lock.LockScene
import com.animeshdali.appbudget.ui.theme.Brick
import com.animeshdali.appbudget.ui.theme.Cut
import com.animeshdali.appbudget.ui.theme.Night1
import com.animeshdali.appbudget.ui.theme.NightText
import com.animeshdali.appbudget.ui.theme.NightTextQuiet
import com.animeshdali.appbudget.ui.theme.Ochre
import com.animeshdali.appbudget.ui.theme.Paper1
import com.animeshdali.appbudget.ui.theme.PaperText
import com.animeshdali.appbudget.ui.theme.PaperTextQuiet

class BlockOverlay(private val context: Context) {

    private val windowManager: WindowManager? =
        context.getSystemService(Context.WINDOW_SERVICE) as? WindowManager

    private var view: View? = null

    // Function that reports whether the overlay is on screen.
    val isShowing: Boolean get() = view != null

    // Function that reports whether the user has granted the draw-over-other-apps permission.
    // Without it the overlay cannot be added and the app cannot block anything.
    // Variables:
    // context is any context.
    // Returns true when the overlay may be drawn.
    companion object {
        fun hasOverlayPermission(context: Context): Boolean = Settings.canDrawOverlays(context)
    }

    // Function that puts the panel on screen, or updates its text if it is already there.
    // Variables:
    // headline is the large line, for example "Instagram is out of time".
    // detail is the smaller line underneath explaining when it comes back.
    fun show(headline: String, detail: String) {
        val wm = windowManager ?: return

        // Step 1: If it is already up, only the words need changing.
        val existing = view
        if (existing != null) {
            existing.findViewById<TextView>(ID_HEADLINE)?.text = headline
            existing.findViewById<TextView>(ID_DETAIL)?.text = detail
            return
        }

        // Step 2: Build the panel.
        val root = buildView(headline, detail)

        // Step 3: Add it as an overlay window. TYPE_APPLICATION_OVERLAY is the only type a
        // normal app may use from Android 8 onwards.
        val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        } else {
            @Suppress("DEPRECATION")
            WindowManager.LayoutParams.TYPE_PHONE
        }

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            type,
            // Focusable, so the button and the back key work. Without focus the panel would
            // sit there with no way to dismiss it, which is how a blocker traps its user.
            WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
            android.graphics.PixelFormat.OPAQUE,
        )
        params.gravity = Gravity.CENTER

        try {
            wm.addView(root, params)
            view = root
        } catch (e: WindowManager.BadTokenException) {
            // The permission was revoked between the check and the add. Nothing to do but
            // leave the screen alone; the service re-checks on its next tick.
            view = null
        }
    }

    // Function that takes the panel off screen. Safe to call when it is not showing.
    fun hide() {
        val wm = windowManager ?: return
        val existing = view ?: return
        try {
            wm.removeView(existing)
        } catch (e: IllegalArgumentException) {
            // Already gone, for instance because the window was torn down with the service.
        }
        view = null
    }

    // Function that builds the panel's views: the lock with its water gone, and the words below it.
    // Variables:
    // headline is the large line.
    // detail is the smaller line.
    // Returns the root view.
    private fun buildView(headline: String, detail: String): View {
        val density = context.resources.displayMetrics.density
        fun dp(value: Int): Int = (value * density).toInt()
        val atNight = context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES
        val painted = Typeface.create(Typeface.SERIF, Typeface.BOLD)

        // Step 1: The same drawing as on the page, at the moment the time is gone.
        val scene = LockScene(if (atNight) LockInks.night else LockInks.day)
        val pose = LockPose(level = 0f, awake = false, full = null)
        val screen = context.resources.displayMetrics
        // At most half the height, so that the button is on the screen of a phone on its side too. Upright,
        // the sky goes on up until the drawing fills a good half.
        val tall = minOf(screen.widthPixels * LOCK_TALL / 411f, screen.heightPixels * 0.5f).toInt()
        val wide = (tall * 411f / LOCK_TALL).toInt()
        val sky = maxOf(dp(32), (screen.heightPixels * 0.58f).toInt() - tall)
        val lock = LivingView(context) { canvas, width, height, seconds ->
            scene.draw(canvas, width, height, sky.toFloat(), pose, pose.level, seconds)
        }
        lock.importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO

        // Step 2: The words.
        val headlineView = TextView(context).apply {
            id = ID_HEADLINE
            text = headline
            typeface = painted
            setTextColor((if (atNight) NightText else PaperText).toArgb())
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 30f)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) isAccessibilityHeading = true
        }
        val detailView = TextView(context).apply {
            id = ID_DETAIL
            text = detail
            setTextColor((if (atNight) NightTextQuiet else PaperTextQuiet).toArgb())
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)
            setLineSpacing(0f, 1.25f)
            setPadding(0, dp(8), 0, dp(32))
        }

        // Step 3: The one button, in the same two inks as on the page.
        val homeButton = TextView(context).apply {
            text = context.getString(R.string.go_home)
            typeface = painted
            gravity = Gravity.CENTER
            setTextColor(Cut.toArgb())
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 18f)
            setPadding(dp(24), dp(16), dp(29), dp(21))
            background = PrintDrawable(Brick.toArgb(), Ochre.toArgb(), density)
            isClickable = true
            isFocusable = true
            accessibilityDelegate = object : View.AccessibilityDelegate() {
                override fun onInitializeAccessibilityNodeInfo(host: View, info: AccessibilityNodeInfo) {
                    super.onInitializeAccessibilityNodeInfo(host, info)
                    info.className = "android.widget.Button"
                }
            }
            setOnClickListener { goHome() }
        }

        // Step 4: Put them together. It scrolls, for a phone on its side or very large text.
        val words = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(24), dp(24), dp(24), dp(40))
            addView(headlineView)
            addView(detailView)
            addView(homeButton, LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT))
        }
        val page = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            addView(lock, LinearLayout.LayoutParams(wide, tall + sky).apply { gravity = Gravity.CENTER_HORIZONTAL })
            addView(words)
        }
        val root = ScrollView(context).apply {
            setBackgroundColor((if (atNight) Night1 else Paper1).toArgb())
            isFillViewport = true
            isFocusableInTouchMode = true
            addView(page)
        }

        // The back key leaves the blocked app rather than dismissing the panel over it,
        // because dismissing it would hand the app straight back.
        root.setOnKeyListener { _, keyCode, keyEvent ->
            if (keyCode == KeyEvent.KEYCODE_BACK && keyEvent.action == KeyEvent.ACTION_UP) {
                goHome()
                true
            } else {
                false
            }
        }

        return root
    }

    // Function that sends the user to the home screen and takes the panel down.
    private fun goHome() {
        hide()
        val intent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_HOME)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        context.startActivity(intent)
    }
}

private const val ID_HEADLINE = 0x7F001001
private const val ID_DETAIL = 0x7F001002
