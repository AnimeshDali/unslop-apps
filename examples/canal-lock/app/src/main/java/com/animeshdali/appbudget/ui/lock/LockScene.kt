// Draws the canal lock as a linocut: flat inks, edges cut with a knife, and light made only by
// taking lino away.
// Input  is a canvas, its size, a LockPose, the water level on its way there, and the seconds.
// Output is the drawing. Everything that never moves is drawn once and kept as a picture.
//
// It uses Android's own canvas, so the page and the blocking window draw the same thing.
//   Step 1: the sky, cut in rays from the sun. Hills, poplars, the bank.
//   Step 2: the chamber's wall, and the board that counts the minutes.
//   Step 3: the boat, and the water in front of its hull.
//   Step 4: the stone on both sides, the gates and their beams, and the chain.
//
// Usage:
//   val scene = LockScene(LockInks.day)
//   scene.draw(canvas, width, height, sky = insetAtTheTop, pose, level, seconds)
// dip pushes the boat down for a moment, when somebody touches it.
package com.animeshdali.appbudget.ui.lock

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import com.animeshdali.appbudget.ui.Living
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.sin

// The inks the lock is printed in.
data class LockInks(
    val sky: Int, val ray: Int, val sun: Int, val far: Int, val land: Int, val ink: Int,
    val water: Int, val brick: Int, val ochre: Int, val leaf: Int, val cut: Int, val smoke: Int,
) {
    companion object {
        val day = LockInks(
            sky = 0xFFEAD9B2.toInt(), ray = 0xFFF4EBD9.toInt(), sun = 0xFFE0A526.toInt(), far = 0xFF8FA98A.toInt(),
            land = 0xFF1F4B3A.toInt(), ink = 0xFF1B2B23.toInt(), water = 0xFF2F6B57.toInt(), brick = 0xFFB5412C.toInt(),
            ochre = 0xFFE0A526.toInt(), leaf = 0xFF8FA98A.toInt(), cut = 0xFFF4EBD9.toInt(), smoke = 0xFF1B2B23.toInt(),
        )
        val night = LockInks(
            sky = 0xFF1B2A23.toInt(), ray = 0xFF32493D.toInt(), sun = 0xFFE9DFC8.toInt(), far = 0xFF2F4A3C.toInt(),
            land = 0xFF3E6350.toInt(), ink = 0xFF0A110D.toInt(), water = 0xFF2B5D4C.toInt(), brick = 0xFFC4553D.toInt(),
            ochre = 0xFFE6B044.toInt(), leaf = 0xFF86A58F.toInt(), cut = 0xFFD9CDB2.toInt(), smoke = 0xFFD9CDB2.toInt(),
        )
    }
}

// The drawing is laid out this wide and this high, and scaled to fit the width. These are the places
// in it that more than one part needs.
private const val WIDE = 411f
const val LOCK_TALL = 330f
private const val TOP = 150f            // the water when it is full
private const val LOW = LOCK_TALL - 52f // and when it is empty
private const val FLOOR = LOCK_TALL - 34f
private const val LEFT = 78f            // the chamber, from wall to wall
private const val RIGHT = 333f

class LockScene(private val inks: LockInks) {

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG)
    private val line = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
    }
    private val figures = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        textSize = 13f
        textAlign = Paint.Align.CENTER
    }
    private val marks = Path()
    private val shape = Path()
    private val oval = RectF()

    // What never moves, kept as two pictures: what is behind the water and what is in front of it.
    private var behind: Bitmap? = null
    private var before: Bitmap? = null
    private var madeFor: Any? = null

    fun draw(canvas: Canvas, width: Float, height: Float, sky: Float, pose: LockPose, level: Float, seconds: Float, dip: Float = 0f) {
        if (width < 1f || height < 1f) return
        val scale = width / WIDE
        val key = listOf(width.toInt(), height.toInt(), sky.toInt(), pose.gates, pose.chained, pose.full)
        if (key != madeFor) {
            madeFor = key
            behind = still(width, height, sky, scale) { back(it, pose, sky / scale) }
            before = still(width, height, sky, scale) { front(it, pose) }
        }
        canvas.drawBitmap(behind!!, 0f, 0f, null)
        canvas.save()
        canvas.translate(0f, sky)
        canvas.scale(scale, scale)
        val water = LOW + (TOP - LOW) * level
        if (pose.boat) boat(canvas, 124f, water + Living.breath(seconds, 4.8f) * 1.1f + dip, pose.awake, seconds)
        canvas.save()
        canvas.clipRect(LEFT, water, RIGHT, FLOOR + 6f)
        water(canvas, LEFT, RIGHT, water, FLOOR + 6f, seconds, 0.9f)
        if (pose.boat) {
            for (i in 0 until 9) {
                val x = 132f + r(i * 41) * 150f
                gouge(x, water + 7f + i * 2.2f, x + 26f + r(i) * 20f, water + 7f + i * 2.2f, 1.3f)
            }
            print(canvas, inks.brick, 0.75f)
        }
        canvas.restore()
        water(canvas, 0f, 44f, TOP, FLOOR + 10f, seconds, 1f)
        water(canvas, 360f, WIDE, LOW, FLOOR + 10f, seconds, 1f)
        canvas.restore()
        canvas.drawBitmap(before!!, 0f, 0f, null)
    }

    private fun still(width: Float, height: Float, sky: Float, scale: Float, drawn: (Canvas) -> Unit): Bitmap {
        val picture = Bitmap.createBitmap(width.toInt(), height.toInt(), Bitmap.Config.ARGB_8888)
        val canvas = Canvas(picture)
        canvas.translate(0f, sky)
        canvas.scale(scale, scale)
        drawn(canvas)
        return picture
    }

    // ---- The knife -------------------------------------------------------------------------------

    private fun r(n: Int) = Living.scatter(n)

    // Function that adds one cut: thin, wide, thin. They are collected and printed together.
    private fun gouge(x0: Float, y0: Float, x1: Float, y1: Float, wide: Float) {
        val dx = x1 - x0
        val dy = y1 - y0
        val long = max(0.01f, hypot(dx, dy))
        val nx = -dy / long * wide
        val ny = dx / long * wide
        val mx = x0 + dx * 0.42f
        val my = y0 + dy * 0.42f
        marks.moveTo(x0, y0)
        marks.quadTo(mx + nx, my + ny, x1, y1)
        marks.quadTo(mx - nx * 0.8f, my - ny * 0.8f, x0, y0)
        marks.close()
    }

    private fun print(canvas: Canvas, ink: Int, alpha: Float = 1f) {
        canvas.drawPath(marks, paint(ink, alpha))
        marks.rewind()
    }

    private fun paint(ink: Int, alpha: Float = 1f): Paint {
        fill.color = ink
        fill.alpha = (alpha * 255).toInt()
        return fill
    }

    // Function that prints a shape whose edges were cut in short straight runs that wander a little.
    private fun block(canvas: Canvas, ink: Int, seed: Int, rough: Float, vararg at: Float) {
        shape.rewind()
        val corners = at.size / 2
        var n = 0
        for (i in 0 until corners) {
            val xa = at[i * 2]
            val ya = at[i * 2 + 1]
            val xb = at[(i * 2 + 2) % at.size]
            val yb = at[(i * 2 + 3) % at.size]
            val long = max(0.01f, hypot(xb - xa, yb - ya))
            val runs = max(1, (long / 14f).toInt())
            for (j in 0 until runs) {
                val off = (r(seed * 977 + n++) - 0.5f) * rough * if (j == 0) 1f else 2f
                val x = xa + (xb - xa) * j / runs - (yb - ya) / long * off
                val y = ya + (yb - ya) * j / runs + (xb - xa) / long * off
                if (i == 0 && j == 0) shape.moveTo(x, y) else shape.lineTo(x, y)
            }
        }
        shape.close()
        canvas.drawPath(shape, paint(ink))
    }

    // ---- What never moves ------------------------------------------------------------------------

    private fun hill(x: Float) = 112f - 12f * sin(x / 61f + 0.6f) - 7f * sin(x / 23f)

    private fun back(canvas: Canvas, pose: LockPose, above: Float) {
        // Step 1: the sky goes up behind the status bar, and its rays run out from the sun.
        canvas.drawRect(0f, -above, WIDE, LOCK_TALL + 2f, paint(inks.sky))
        val sunX = 300f
        val sunY = 96f
        for (i in 0 until 150) {
            val a = PI.toFloat() + (i % 120 + r(i)) * PI.toFloat() / 60f
            if (sin(a) > 0.25f) continue
            val from = 44f + r(i * 3) * 190f
            val to = from + 26f + r(i * 5) * 60f
            gouge(sunX + cos(a) * from, sunY + sin(a) * from, sunX + cos(a) * to, sunY + sin(a) * to, 1.5f + r(i * 7) * 1.3f)
        }
        print(canvas, inks.ray)
        canvas.drawCircle(sunX, sunY, 27f, paint(inks.sun))

        // Step 2: the hills, and poplars along the towpath.
        val outline = ArrayList<Float>()
        for (x in 0..420 step 12) { outline += x.toFloat(); outline += hill(x.toFloat()) }
        outline += listOf(420f, 190f, 0f, 190f)
        block(canvas, inks.far, 3, 0.8f, *outline.toFloatArray())
        for (i in 0 until 46) {
            val x = r(i * 11) * 400f
            val y = hill(x) + 15f + r(i * 13) * 34f
            gouge(x, y, x + 16f + r(i) * 20f, y + 3f - r(i * 2) * 7f, 1.3f)
        }
        print(canvas, inks.sky, 0.9f)
        block(canvas, inks.far, 4, 0.8f, 350f, 146f, 415f, 140f, 415f, LOW + 8f, 350f, LOW + 8f)
        for (i in 0 until 40) {
            val x = 356f + r(i * 23) * 54f
            val y = 156f + r(i * 29) * (LOW - 166f)
            gouge(x, y + 5f, x + 2f + r(i) * 5f, y - 5f, 1.3f)
        }
        print(canvas, inks.land, 0.8f)
        floatArrayOf(18f, 36f, 57f, 74f, 352f, 371f, 394f).forEachIndexed { i, x ->
            val tip = 62f + r(i * 17) * 22f
            val wide = 7f + r(i * 19) * 3f
            shape.rewind()
            shape.moveTo(x, tip)
            shape.quadTo(x + wide * 1.5f, 118f, x + wide * 0.4f, 152f)
            shape.lineTo(x - wide * 0.4f, 152f)
            shape.quadTo(x - wide * 1.5f, 118f, x, tip)
            canvas.drawPath(shape, paint(inks.land))
            for (j in 0 until 6) {
                val y = tip + 16f + j * 12f
                gouge(x - wide * 0.55f + r(i + j) * 3f, y + 7f, x - wide * 0.05f + r(j) * 3f, y - 4f, 1.1f)
            }
        }
        print(canvas, inks.sky)

        // Step 3: the chamber's wall.
        block(canvas, inks.land, 5, 0.3f, LEFT, TOP - 14f, RIGHT, TOP - 14f, RIGHT, FLOOR + 6f, LEFT, FLOOR + 6f)
        for (row in 0 until 13) {
            val y = TOP - 4f + row * 13f
            var x = LEFT + 4f + (row % 2) * 14f
            while (x < RIGHT - 10f) {
                val wide = 22f + r(row * 31 + x.toInt()) * 8f
                gouge(x, y + r(x.toInt()) * 1.4f, minOf(x + wide, RIGHT - 6f), y - r(x.toInt() + 9) * 1.4f, 0.95f)
                if (r(x.toInt() * 3 + row) > 0.35f) gouge(x + wide + 1f, y + 2f, x + wide + 1.5f, y + 10f, 0.7f)
                x += wide + 4f
            }
        }
        print(canvas, inks.cut, 0.5f)

        // Step 4: the board. Its top mark is the whole limit.
        val full = pose.full ?: return
        canvas.drawRect(LEFT + 7f, TOP - 27f, LEFT + 33f, FLOOR, paint(inks.cut))
        for (i in 0..12) {
            val y = LOW + (TOP - LOW) * i / 12f
            canvas.drawRect(LEFT + 7f, y - 0.8f, LEFT + if (i % 4 == 0) 20f else 13f, y + 0.8f, paint(inks.ink))
        }
        figures.color = inks.brick
        for (i in 0..3) {
            val y = LOW + (TOP - LOW) * i / 3f
            val minutes = full * i / 3
            val said = if (full <= 180) "$minutes" else "${minutes / 60}h"
            canvas.drawText(said, LEFT + 21f, y - 3.5f, figures)
        }
    }

    private fun front(canvas: Canvas, pose: LockPose) {
        stone(canvas, 40f, LEFT, TOP - 16f, 11)
        stone(canvas, RIGHT, 364f, TOP - 16f, 12)
        stone(canvas, -4f, WIDE + 4f, FLOOR + 4f, 13)
        gate(canvas, 44f, -1, pose.gates)
        gate(canvas, RIGHT - 5f, 1, pose.gates)
        if (pose.chained) chain(canvas)
    }

    private fun stone(canvas: Canvas, x0: Float, x1: Float, y0: Float, seed: Int) {
        val y1 = LOCK_TALL + 6f
        block(canvas, inks.ink, seed, 0.9f, x0, y0, x1, y0, x1, y1, x0, y1)
        var row = 0
        var y = y0 + 5f
        while (y < y1 - 4f) {
            var x = x0 + 3f + (row % 2) * 11f
            while (x < x1 - 6f) {
                val wide = 17f + r(seed * row + x.toInt()) * 12f
                gouge(x, y, minOf(x + wide, x1 - 3f), y + r(x.toInt()) * 1.2f, 1.15f)
                x += wide + 5f
            }
            y += 11f
            row++
        }
        print(canvas, inks.cut, 0.85f)
    }

    private fun gate(canvas: Canvas, x: Float, way: Int, shut: Boolean) {
        val wide = 13f
        if (shut) {
            block(canvas, inks.brick, 21 + way, 0.7f, x, TOP - 12f, x + wide, TOP - 12f, x + wide, FLOOR + 8f, x, FLOOR + 8f)
            for (i in 0 until 3) gouge(x + 3f + i * 3.6f, TOP - 4f, x + 3f + i * 3.6f + r(i), FLOOR, 0.9f)
            print(canvas, inks.ink, 0.9f)
            for (y in floatArrayOf(TOP + 10f, TOP + 54f, FLOOR - 18f)) {
                block(canvas, inks.ink, y.toInt(), 0.5f, x - 2f, y, x + wide + 2f, y, x + wide + 2f, y + 5f, x - 2f, y + 5f)
            }
        }
        // The long beam that opens it. Open, it stands out over the water instead of along the bank.
        val out = if (shut) way else -way
        val from = if (out < 0) x + wide + 2f else x - 2f
        val to = if (out < 0) x - 36f else x + wide + 36f
        block(canvas, inks.ink, 31 + way, 0.6f, from, TOP - 24f, to, TOP - 21f, to, TOP - 12f, from, TOP - 11f)
        block(canvas, inks.cut, 33 + way, 0.5f, to, TOP - 22f, to + out * 8f, TOP - 22f, to + out * 8f, TOP - 11f, to, TOP - 11f)
        for (i in 0 until 3) gouge(from + out * (8f + i * 13f), TOP - 18f + i * 0.6f, from + out * (17f + i * 13f), TOP - 17f, 0.9f)
        print(canvas, inks.cut, 0.85f)
    }

    // Settings that are locked: a chain from the beam down to a ring in the stone, and a padlock.
    private fun chain(canvas: Canvas) {
        line.color = inks.cut
        line.strokeWidth = 1.9f
        for (i in 0 until 6) {
            val y = TOP - 10f + i * 6.4f
            val x = 356f + sin(i * 0.9f) * 1.6f
            if (i % 2 == 0) oval.set(x - 2.8f, y, x + 2.8f, y + 8f) else oval.set(x - 1f, y, x + 1f, y + 8f)
            canvas.drawOval(oval, line)
        }
        line.color = inks.ochre
        line.strokeWidth = 3f
        oval.set(350f, TOP + 27f, 362f, TOP + 43f)
        canvas.drawArc(oval, 180f, 180f, false, line)
        block(canvas, inks.ochre, 51, 0.5f, 346.5f, TOP + 35f, 365.5f, TOP + 35f, 365.5f, TOP + 52f, 346.5f, TOP + 52f)
        gouge(356f, TOP + 39f, 356f, TOP + 48f, 1.8f)
        print(canvas, inks.ink)
    }

    // ---- What moves ------------------------------------------------------------------------------

    private fun water(canvas: Canvas, x0: Float, x1: Float, y0: Float, y1: Float, seconds: Float, alpha: Float) {
        canvas.save()
        canvas.clipRect(x0, y0, x1, y1)
        canvas.drawRect(x0, y0, x1, y1, paint(inks.water, alpha))
        // The top is cut bright and the depths are cut thinly.
        for (bright in listOf(true, false)) {
            var n = 0
            var y = y0 + 2f
            while (y < y1) {
                var x = x0 - 30f + r(n) * 30f
                while (x < x1) {
                    val long = 16f + r(n * 3) * 34f
                    val drift = sin(seconds * 0.8f + (y - y0) * 0.2f) * 3f
                    if ((y < y0 + 12f) == bright) gouge(x + drift, y, x + long + drift, y + sin(x) * 0.8f, if (bright) 1.5f else 1f)
                    x += long + 10f + r(n * 7) * 26f
                    n++
                }
                y += 6.5f + (y - y0) * 0.03f
            }
            print(canvas, inks.cut, if (bright) 0.9f else 0.5f)
        }
        canvas.restore()
    }

    private fun boat(canvas: Canvas, x: Float, y: Float, awake: Boolean, seconds: Float) {
        // The smoke first, so that it comes from behind the roof. Dark on the sky, cut out of the wall.
        if (awake) {
            for (i in 0 until 5) {
                val k = (i + seconds * 0.35f) % 5f
                val wide = 2.5f + k * 1.7f
                val cx = x + 130f + k * 7f + sin(k * 1.7f + seconds) * 3f
                val cy = y - 62f - k * 9f
                line.color = if (cy > TOP - 14f) inks.cut else inks.smoke
                line.alpha = ((1f - k / 5f) * 255).toInt()
                line.strokeWidth = 1.7f
                oval.set(cx - wide, cy - wide, cx + wide, cy + wide)
                canvas.drawArc(oval, 150f + k * 30f, 250f, false, line)
            }
        }
        // The hull, with its line of ochre.
        block(canvas, inks.ink, 41, 0.6f, x - 8f, y - 12f, x + 186f, y - 12f, x + 198f, y - 16f, x + 192f, y + 9f, x + 2f, y + 9f)
        gouge(x - 2f, y - 7.5f, x + 190f, y - 8.5f, 1.2f)
        print(canvas, inks.ochre)
        // The cabin and its roof.
        block(canvas, inks.brick, 42, 0.6f, x + 14f, y - 36f, x + 142f, y - 36f, x + 146f, y - 12f, x + 10f, y - 12f)
        block(canvas, inks.ink, 43, 0.6f, x + 8f, y - 40f, x + 148f, y - 40f, x + 146f, y - 35f, x + 10f, y - 35f)
        // Three windows. Each lamp burns a little differently.
        for (i in 0 until 3) {
            val cx = x + 36f + i * 26f
            canvas.drawCircle(cx, y - 24f, 7.4f, paint(inks.ink))
            canvas.drawCircle(cx, y - 24f, 5.2f, paint(inks.land))
            if (awake) canvas.drawCircle(cx, y - 24f, 5.2f, paint(inks.ochre, 1f - 0.35f * Living.nowAndThen(seconds, 7f + i, 0.3f, i * 17)))
            gouge(cx - 3f, y - 22f, cx + 2.4f, y - 27f, 0.9f)
        }
        print(canvas, inks.cut, 0.9f)
        // The painted door.
        block(canvas, inks.land, 44, 0.5f, x + 112f, y - 32f, x + 136f, y - 32f, x + 136f, y - 16f, x + 112f, y - 16f)
        for (i in 0 until 6) {
            val a = i * PI.toFloat() / 3f
            canvas.drawCircle(x + 124f + cos(a) * 4.2f, y - 24f + sin(a) * 4.2f, 2.3f, paint(inks.cut))
        }
        canvas.drawCircle(x + 124f, y - 24f, 2.4f, paint(inks.ochre))
        // The chimney, a plant on the roof, and the tiller.
        block(canvas, inks.ink, 45, 0.4f, x + 126f, y - 56f, x + 134f, y - 56f, x + 134f, y - 39f, x + 126f, y - 39f)
        gouge(x + 125f, y - 52f, x + 135f, y - 52f, 0.9f)
        print(canvas, inks.ochre)
        // The leaves have dark edges, because the wall behind them is dark and the hills are not.
        for ((ink, wide) in listOf(inks.ink to 3.6f, inks.leaf to 2.1f)) {
            for (i in 0 until 7) gouge(x + 56f + (i - 3) * 1.5f, y - 45f, x + 56f + (i - 3) * 5.2f, y - 57f - r(i) * 4f, wide)
            print(canvas, ink)
        }
        block(canvas, inks.ochre, 46, 0.4f, x + 44f, y - 46f, x + 68f, y - 46f, x + 66f, y - 39f, x + 46f, y - 39f)
        gouge(x - 22f, y - 26f, x + 2f, y - 20f, 1.7f)
        gouge(x - 1f, y - 26f, x - 1f, y - 4f, 1.6f)
        print(canvas, inks.ink)
    }
}
