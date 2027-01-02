// A slider as a depth board lying on its side. What is set is under water.
// Input  is a value, its range and its step, and what to call it.
// Output is the new value, already on a step, with a small knock each time it passes one.
// It is Material's own slider underneath, so a keyboard and a screen reader work with it.
package com.animeshdali.appbudget.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import com.animeshdali.appbudget.ui.theme.Brick
import com.animeshdali.appbudget.ui.theme.Cut
import com.animeshdali.appbudget.ui.theme.InkDark
import com.animeshdali.appbudget.ui.theme.Ochre
import kotlin.math.roundToInt

// Function that draws the slider.
// Variables:
// name is what it sets, and said the value in words.
// step is which one it stands on, and steps how many there are, counted from 0.
// onStep is given the new one.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WaterSlider(name: String, said: String, step: Int, steps: Int, onStep: (Int) -> Unit, modifier: Modifier = Modifier) {
    val speaker = LocalSpeaker.current
    val paper = MaterialTheme.colorScheme.surfaceContainerHighest
    val lines = MaterialTheme.colorScheme.onSurfaceVariant
    Column(modifier) {
        Row(verticalAlignment = Alignment.Bottom) {
            Text(name, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            Text(said, style = MaterialTheme.typography.titleMedium)
        }
        Slider(
            value = step.coerceIn(0, steps).toFloat(),
            onValueChange = { new ->
                val at = new.roundToInt()
                if (at != step) {
                    speaker?.play(Struck(Material.WOOD, 2.6, 0.08))
                    onStep(at)
                }
            },
            valueRange = 0f..steps.toFloat(),
            modifier = Modifier.semantics {
                contentDescription = name
                stateDescription = said
            },
            thumb = {
                // A float, painted in bands.
                Canvas(Modifier.size(28.dp)) {
                    drawCircle(InkDark)
                    drawCircle(Ochre, size.minDimension / 2f - 3.dp.toPx())
                    drawCircle(Brick, size.minDimension / 2f - 8.dp.toPx())
                    drawPath(Path().apply { gouge(Offset(size.width * 0.3f, size.height * 0.34f), Offset(size.width * 0.62f, size.height * 0.24f), 1.5.dp.toPx()) }, Cut)
                }
            },
            track = {
                Canvas(Modifier.fillMaxWidth().height(20.dp)) {
                    val to = size.width * step.coerceIn(0, steps) / steps
                    printed(Offset.Zero, size, paper, seed = 5)
                    val marks = Path()
                    for (i in 1 until 24) {
                        val x = size.width * i / 24f
                        marks.gouge(Offset(x, size.height), Offset(x, size.height * if (i % 6 == 0) 0.35f else 0.66f), 0.8.dp.toPx())
                    }
                    drawPath(marks, lines)
                    if (to > 4f) {
                        printed(Offset.Zero, Size(to, size.height), com.animeshdali.appbudget.ui.theme.Green, seed = 9)
                        val waves = Path()
                        var n = 0
                        for (row in 0 until 3) {
                            var x = Living.scatter(row * 5) * 14.dp.toPx()
                            val y = size.height * (0.24f + row * 0.27f)
                            while (x < to - 8.dp.toPx()) {
                                val long = (9f + Living.scatter(n * 3) * 16f).dp.toPx()
                                waves.gouge(Offset(x, y), Offset(minOf(x + long, to - 4f), y), 0.9.dp.toPx())
                                x += long + (5f + Living.scatter(n * 7) * 12f).dp.toPx()
                                n++
                            }
                        }
                        drawPath(waves, Cut, alpha = 0.8f)
                    }
                }
            },
        )
    }
}
