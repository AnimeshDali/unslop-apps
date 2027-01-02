// A button as a linocut in two inks. At rest the second ink sits a little off, as it does in a print
// whose blocks were not lined up. Pressing it brings the two into line.
// Input  is what it does, its inks, and what is written on it.
// Output is a button with a wooden knock on the way down and a smaller one on the way up.
//
// Usage: from Compose
//   PrintButton(onClick = { ... }, ink = PrintInk.Brick) { Text("Lock these limits") }
package com.animeshdali.appbudget.ui

import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.animeshdali.appbudget.ui.theme.Cut
import com.animeshdali.appbudget.ui.theme.Leaf
import com.animeshdali.appbudget.ui.theme.Ochre
import kotlin.math.hypot

// The app's loudspeaker, or null where there is none, as in a picture of the screen.
val LocalSpeaker = staticCompositionLocalOf<Speaker?> { null }

// The ink on top, the one that is out of line beneath it, and what is written.
enum class PrintInk(val face: Color, val under: Color, val said: Color) {
    Brick(com.animeshdali.appbudget.ui.theme.Brick, Ochre, Cut),
    Green(com.animeshdali.appbudget.ui.theme.Green, Leaf, Cut),
}

private val OFF = 5.dp

@Composable
fun PrintButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    ink: PrintInk = PrintInk.Green,
    enabled: Boolean = true,
    settle: Boolean = true,
    content: @Composable RowScope.() -> Unit,
) {
    val speaker = LocalSpeaker.current
    val page = MaterialTheme.colorScheme.surface
    val ring = MaterialTheme.colorScheme.onSurface
    Pressable(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        settle = settle,
        travel = { down -> Offset(1f, 1f) * (OFF.toPx() * (down / 2f - 0.5f)) },
        paint = { down, focused ->
            val off = OFF.toPx()
            val box = Size(size.width - off, size.height - off)
            val slip = off * down / 2f
            printed(Offset(off - slip, off - slip), box, if (enabled) ink.under else ink.under.copy(alpha = 0.4f), seed = 3)
            // Where the two overlap the paper must not show through a dulled one.
            if (!enabled) printed(Offset(slip, slip), box, page, seed = 7)
            printed(Offset(slip, slip), box, if (enabled) ink.face else ink.face.copy(alpha = 0.55f), seed = 7)
            chatter(Offset(slip, slip), box, if (enabled) ink.under else page)
            if (focused) drawRect(ring, Offset(slip, slip) + Offset(4f, 4f), Size(box.width - 8f, box.height - 8f), style = Stroke(2.5.dp.toPx()))
        },
        onDown = { speaker?.play(if (ink == PrintInk.Brick) Struck(Material.WOOD, 0.8, 0.42) else Struck(Material.WOOD, 1.15, 0.24)) },
        onUp = { speaker?.play(Struck(Material.WOOD, 2.3, 0.14)) },
    ) {
        CompositionLocalProvider(
            LocalContentColor provides ink.said,
            LocalTextStyle provides MaterialTheme.typography.labelLarge,
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                content = content,
            )
        }
    }
}

// Function that prints a box whose edges were cut by hand.
internal fun DrawScope.printed(at: Offset, box: Size, ink: Color, seed: Int) {
    val corners = listOf(at, at + Offset(box.width, 0f), at + Offset(box.width, box.height), at + Offset(0f, box.height))
    val path = Path()
    var n = 0
    for (i in 0 until 4) {
        val a = corners[i]
        val b = corners[(i + 1) % 4]
        val long = hypot(b.x - a.x, b.y - a.y).coerceAtLeast(1f)
        val runs = (long / 22.dp.toPx()).toInt().coerceAtLeast(1)
        for (j in 0 until runs) {
            val off = (Living.scatter(seed * 977 + n++) - 0.5f) * 1.6.dp.toPx()
            val p = a + (b - a) * (j / runs.toFloat()) + Offset(-(b.y - a.y), b.x - a.x) * (off / long)
            if (n == 1) path.moveTo(p.x, p.y) else path.lineTo(p.x, p.y)
        }
    }
    path.close()
    drawPath(path, ink)
}

// Function that adds one cut of the knife to a path: thin, wide, thin.
internal fun Path.gouge(from: Offset, to: Offset, wide: Float) {
    val d = to - from
    val long = d.getDistance().coerceAtLeast(0.01f)
    val side = Offset(-d.y, d.x) * (wide / long)
    val middle = from + d * 0.42f
    moveTo(from.x, from.y)
    quadraticTo(middle.x + side.x, middle.y + side.y, to.x, to.y)
    quadraticTo(middle.x - side.x * 0.8f, middle.y - side.y * 0.8f, from.x, from.y)
    close()
}

// The marks a knife leaves at both ends of a block.
private fun DrawScope.chatter(at: Offset, box: Size, ink: Color) {
    val cuts = Path()
    val rows = (box.height / 9.dp.toPx()).toInt()
    for (i in 1 until rows) {
        val y = at.y + box.height * i / rows
        val a = (5f + Living.scatter(i * 7) * 9f).dp.toPx()
        val b = (5f + Living.scatter(i * 11) * 9f).dp.toPx()
        cuts.gouge(Offset(at.x + 3.dp.toPx(), y), Offset(at.x + 3.dp.toPx() + a, y), 1.2.dp.toPx())
        cuts.gouge(Offset(at.x + box.width - 3.dp.toPx(), y), Offset(at.x + box.width - 3.dp.toPx() - b, y), 1.2.dp.toPx())
    }
    drawPath(cuts, ink)
}
