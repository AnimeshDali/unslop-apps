// Puts the lock at the top of the page and keeps it moving: the water finds its level, the boat rides
// on it, and dips with a knock when it is touched.
// Input  is the pose, and the height of the status bar it is drawn behind.
// Output is a drawing. What it shows is written right below it, so a screen reader passes it by.
package com.animeshdali.appbudget.ui.lock

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.animeshdali.appbudget.ui.LocalSpeaker
import com.animeshdali.appbudget.ui.Material
import com.animeshdali.appbudget.ui.Struck
import com.animeshdali.appbudget.ui.movementIsOff
import com.animeshdali.appbudget.ui.rememberLivingSeconds
import kotlinx.coroutines.launch

// Wider than this the lock would push the time off a tablet's first screen.
val WIDEST = 560.dp

@Composable
fun LockStage(pose: LockPose, behindStatusBar: Dp, modifier: Modifier = Modifier) {
    // Printed for the page it is on, whichever that is.
    val night = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val still = movementIsOff(LocalContext.current)
    val scene = remember(night) { LockScene(if (night) LockInks.night else LockInks.day) }
    val seconds by rememberLivingSeconds()
    val level = remember { Animatable(pose.level) }
    val dip = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    val speaker = LocalSpeaker.current

    // The water takes its time, like water. It is the page's one entrance.
    LaunchedEffect(pose.level) {
        if (still) level.snapTo(pose.level) else level.animateTo(pose.level, tween(1_400, easing = CubicBezierEasing(0.3f, 0f, 0.1f, 1f)))
    }

    BoxWithConstraints(modifier.widthIn(max = WIDEST).fillMaxWidth()) {
        val tall = maxWidth * (LOCK_TALL / 411f)
        Canvas(
            Modifier
                .fillMaxWidth()
                .height(tall + behindStatusBar)
                .clearAndSetSemantics {}
                .pointerInput(pose.boat) {
                    detectTapGestures {
                        if (!pose.boat) return@detectTapGestures
                        speaker?.play(Struck(Material.WOOD, 0.6, 0.3))
                        if (!still) scope.launch {
                            dip.animateTo(7f, tween(110))
                            dip.animateTo(0f, spring(dampingRatio = 0.25f, stiffness = 90f))
                        }
                    }
                },
        ) {
            drawIntoCanvas { canvas ->
                scene.draw(canvas.nativeCanvas, size.width, size.height, behindStatusBar.toPx(), pose, level.value, seconds, dip.value)
            }
        }
    }
}
