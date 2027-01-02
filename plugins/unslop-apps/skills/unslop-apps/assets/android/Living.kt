// What the one living thing in an app needs, whatever it is: a clock, small idle movements, and a view
// for windows that have no Compose, such as an overlay.
// Input  is a function that draws the thing at one moment.
// Output is that drawing, moving while somebody can see it, and still when animations are off.
//
// The thing itself is not here on purpose. Draw it new for every app, as a function of its pose, and
// let the pose come from what the app knows.
//
// Usage: from Compose
//   val seconds by rememberLivingSeconds()
//   Canvas(Modifier.fillMaxWidth().height(300.dp)) { drawMyThing(pose, seconds) }
// Usage: from a View or an overlay window
//   LivingView(context) { canvas, width, height, seconds -> myThing.draw(canvas, width, height, pose, seconds) }
//
// From unslop-apps by Animesh Dali, https://github.com/AnimeshDali/unslop-apps, CC BY 4.0.
package your.app.ui

import android.animation.ValueAnimator
import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.provider.Settings
import android.view.Choreographer
import android.view.View
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlin.math.PI
import kotlin.math.floor
import kotlin.math.sin

// A frame that took longer than this counts as this long, so nothing jumps after a hitch.
private const val LONGEST_STEP = 0.05f

// Function that says whether the user has asked for no movement. A loop you write yourself does not
// stop by itself, so ask this before starting one.
fun movementIsOff(context: Context): Boolean = !ValueAnimator.areAnimatorsEnabled() ||
    Settings.Global.getFloat(context.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f) == 0f

object Living {

    // Function that gives a slow swell, for breathing, floating and glowing.
    // Variables:
    // seconds is the clock, and period how long one swell takes. 3 to 5 is calm.
    // Returns -1 to 1.
    fun breath(seconds: Float, period: Float = 4f): Float = sin(seconds / period * 2f * PI.toFloat())

    // Function that gives something short that happens now and then: a blink, a glance, a flicker, a drip.
    // Variables:
    // seconds is the clock. every is about how often, and lasts how long one takes.
    // seed tells two things apart, so that they never happen together.
    // Returns 0 most of the time, rising to 1 and back while it happens.
    fun nowAndThen(seconds: Float, every: Float = 4f, lasts: Float = 0.16f, seed: Int = 0): Float {
        val turn = floor(seconds / every).toInt()
        val starts = scatter(turn * 31 + seed) * (every - lasts)
        val at = (seconds - turn * every - starts) / lasts
        return if (at <= 0f || at >= 1f) 0f else sin(at * PI.toFloat())
    }

    // Function that gives a scattered value that is the same every time for the same number. Use it
    // for every small difference between leaves, bricks or feathers, so that they stay put.
    // Returns 0 to 1.
    fun scatter(n: Int): Float {
        var h = n * 374761393 + 668265263
        h = (h xor (h ushr 13)) * 1274126177
        return ((h xor (h ushr 16)) and 0xFFFF) / 65535f
    }
}

// Something that follows a value the way a real thing would, and settles on it.
// Usage: val level = Follower(1f); on every frame: level.toward(target, step)
class Follower(var value: Float, private val quickness: Float = 9f) {
    private var speed = 0f

    fun toward(target: Float, step: Float): Float {
        // Critically damped: it arrives without swinging past.
        val pull = quickness * quickness * (target - value) - 2f * quickness * speed
        speed += pull * step
        value += speed * step
        return value
    }
}

// Function that gives the seconds this thing has been alive for. They stop while the app is out of
// sight, and never start when animations are off.
@Composable
fun rememberLivingSeconds(): State<Float> {
    val seconds = remember { mutableFloatStateOf(0f) }
    val owner = LocalLifecycleOwner.current
    val context = LocalContext.current
    LaunchedEffect(owner) {
        if (movementIsOff(context)) return@LaunchedEffect
        owner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            var last = withFrameNanos { it }
            while (true) {
                withFrameNanos { now ->
                    seconds.floatValue += ((now - last) / 1e9f).coerceIn(0f, LONGEST_STEP)
                    last = now
                }
            }
        }
    }
    return seconds
}

// The same for a window that has no Compose.
@SuppressLint("ViewConstructor")
class LivingView(
    context: Context,
    private val paint: (canvas: Canvas, width: Float, height: Float, seconds: Float) -> Unit,
) : View(context) {

    private var seconds = 0f
    private var last = 0L
    private var running = false

    private val frame = object : Choreographer.FrameCallback {
        override fun doFrame(now: Long) {
            if (!running) return
            if (last != 0L) seconds += ((now - last) / 1e9f).coerceIn(0f, LONGEST_STEP)
            last = now
            invalidate()
            Choreographer.getInstance().postFrameCallback(this)
        }
    }

    override fun onWindowVisibilityChanged(visibility: Int) {
        super.onWindowVisibilityChanged(visibility)
        run(visibility == VISIBLE && !movementIsOff(context))
    }

    override fun onDetachedFromWindow() {
        run(false)
        super.onDetachedFromWindow()
    }

    override fun onDraw(canvas: Canvas) = paint(canvas, width.toFloat(), height.toFloat(), seconds)

    private fun run(wanted: Boolean) {
        if (wanted == running) return
        running = wanted
        last = 0L
        if (wanted) Choreographer.getInstance().postFrameCallback(frame)
    }
}
