// A press that can be seen, heard and felt, with nothing drawn yet.
// Input  is what it does, and a function that draws it at any moment of the press.
// Output is a button that works with a finger, a keyboard and a screen reader.
//
// This file has no style on purpose. `paint` draws the button in the app's own art style: a block
// that sinks, a stamp that lines up, a key that tilts, a page corner that lifts. Write that part new
// for every app.
//
// Usage: from Compose
//   Pressable(
//       onClick = { ... },
//       paint = { down -> drawMyButton(down) },          // down: 0 at rest, 1 pressed, a little below 0 as it springs
//       travel = { down -> Offset(0f, down * 6.dp.toPx()) },   // what is written goes with it
//       onDown = { speaker.play(...) }, onUp = { speaker.play(...) },
//   ) { Text("Lock") }
// It needs Living.kt from the same folder.
//
// From unslop-apps by Animesh Dali, https://github.com/AnimeshDali/unslop-apps, CC BY 4.0.
package your.app.ui

import android.view.HapticFeedbackConstants
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// The shortest a press is shown for. A quick tap is over before the eye has seen it go down.
private const val LEAST_DOWN_MILLIS = 75L

// How long after letting go the button does its job, so that the way back up is seen before something
// opens on top of it.
private const val SETTLE_MILLIS = 110L

// Function that makes the button.
// Variables:
// onClick is what it does.
// paint draws it. Its first input is how far down it is, and its second whether it has the focus.
// travel says how far what is written moves, in pixels.
// enabled says whether it can be pressed. Draw one that cannot as already down, and say why beside it.
// settle waits for the way back up before doing its job. Turn it off for anything that must be quick.
// onDown and onUp are the places for its two sounds.
// content is what is written on it.
@Composable
fun Pressable(
    onClick: () -> Unit,
    paint: DrawScope.(down: Float, focused: Boolean) -> Unit,
    modifier: Modifier = Modifier,
    travel: Density.(down: Float) -> Offset = { Offset.Zero },
    enabled: Boolean = true,
    settle: Boolean = true,
    onDown: () -> Unit = {},
    onUp: () -> Unit = {},
    content: @Composable BoxScope.() -> Unit,
) {
    val source = remember { MutableInteractionSource() }
    val focused by source.collectIsFocusedAsState()
    val scope = rememberCoroutineScope()
    val view = LocalView.current
    val down = remember { Animatable(0f) }
    val heardDown by rememberUpdatedState(onDown)
    val heardUp by rememberUpdatedState(onUp)

    LaunchedEffect(source) {
        var since = 0L
        source.interactions.collect { touch ->
            when (touch) {
                is PressInteraction.Press -> {
                    since = System.nanoTime()
                    heardDown()
                    view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                    launch { down.animateTo(1f, tween(45)) }
                }
                is PressInteraction.Release, is PressInteraction.Cancel -> {
                    val shown = (System.nanoTime() - since) / 1_000_000L
                    launch {
                        delay((LEAST_DOWN_MILLIS - shown).coerceAtLeast(0L))
                        if (touch is PressInteraction.Release) {
                            heardUp()
                            view.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
                        }
                        // With animations off it goes back without the spring.
                        if (!movementIsOff(view.context)) {
                            down.animateTo(0f, spring(dampingRatio = 0.45f, stiffness = Spring.StiffnessMedium))
                        } else {
                            down.snapTo(0f)
                        }
                    }
                }
            }
        }
    }

    Box(
        modifier = modifier
            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
            .clickable(interactionSource = source, indication = null, enabled = enabled, role = Role.Button) {
                if (settle) {
                    scope.launch {
                        delay(LEAST_DOWN_MILLIS + SETTLE_MILLIS)
                        onClick()
                    }
                } else {
                    onClick()
                }
            }
            .drawBehind { paint(if (enabled) down.value else 1f, focused) },
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier.offset {
                val by = travel(if (enabled) down.value else 1f)
                IntOffset(by.x.toInt(), by.y.toInt())
            },
            contentAlignment = Alignment.Center,
            content = content,
        )
    }
}
