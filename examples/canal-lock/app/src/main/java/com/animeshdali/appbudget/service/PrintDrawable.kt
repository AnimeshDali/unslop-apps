// The two-ink button for windows without Compose. The same idea as PrintButton: out of line at rest,
// in line while it is pressed.
// Input  is the ink on top, the ink beneath it, and the screen's density.
// Output is a background that answers to being pressed and to having the focus.
package com.animeshdali.appbudget.service

import android.graphics.Canvas
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PixelFormat
import android.graphics.drawable.Drawable
import com.animeshdali.appbudget.ui.Living

class PrintDrawable(private val face: Int, private val under: Int, private val density: Float) : Drawable() {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val path = Path()
    private var down = false
    private var focused = false

    override fun isStateful() = true

    override fun onStateChange(state: IntArray): Boolean {
        down = android.R.attr.state_pressed in state
        focused = android.R.attr.state_focused in state
        invalidateSelf()
        return true
    }

    override fun draw(canvas: Canvas) {
        val off = 5f * density
        val wide = bounds.width() - off
        val tall = bounds.height() - off
        val slip = if (down) off / 2f else 0f
        block(canvas, off - slip, off - slip, wide, tall, under, 3)
        block(canvas, slip, slip, wide, tall, face, 7)
        // The knife's marks at both ends, and a line round it all when it has the focus.
        paint.color = under
        paint.style = Paint.Style.STROKE
        paint.strokeCap = Paint.Cap.ROUND
        paint.strokeWidth = 1.6f * density
        val rows = (tall / (9f * density)).toInt()
        for (i in 1 until rows) {
            val y = slip + tall * i / rows
            val a = (5f + Living.scatter(i * 7) * 9f) * density
            val b = (5f + Living.scatter(i * 11) * 9f) * density
            canvas.drawLine(slip + 5f * density, y, slip + a, y, paint)
            canvas.drawLine(slip + wide - 5f * density, y, slip + wide - b, y, paint)
        }
        if (focused) {
            paint.strokeWidth = 2.5f * density
            canvas.drawRect(slip + off, slip + off, slip + wide - off, slip + tall - off, paint)
        }
        paint.style = Paint.Style.FILL
    }

    private fun block(canvas: Canvas, x: Float, y: Float, wide: Float, tall: Float, ink: Int, seed: Int) {
        val at = floatArrayOf(x, y, x + wide, y, x + wide, y + tall, x, y + tall)
        path.rewind()
        var n = 0
        for (i in 0 until 4) {
            val xa = at[i * 2]
            val ya = at[i * 2 + 1]
            val xb = at[(i * 2 + 2) % 8]
            val yb = at[(i * 2 + 3) % 8]
            val runs = (maxOf(Math.abs(xb - xa), Math.abs(yb - ya)) / (22f * density)).toInt().coerceAtLeast(1)
            for (j in 0 until runs) {
                val slant = (Living.scatter(seed * 977 + n) - 0.5f) * 1.6f * density
                val px = xa + (xb - xa) * j / runs + if (ya == yb) 0f else slant
                val py = ya + (yb - ya) * j / runs + if (ya == yb) slant else 0f
                if (n++ == 0) path.moveTo(px, py) else path.lineTo(px, py)
            }
        }
        path.close()
        paint.style = Paint.Style.FILL
        paint.color = ink
        canvas.drawPath(path, paint)
    }

    override fun setAlpha(alpha: Int) = Unit
    override fun setColorFilter(filter: ColorFilter?) = Unit

    @Deprecated("Still asked for by older phones")
    override fun getOpacity() = PixelFormat.TRANSLUCENT
}
