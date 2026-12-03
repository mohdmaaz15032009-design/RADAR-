package com.maaz.radar

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View

class RadarView(context: Context) : View(context) {
    var angle = 90f
    var d1 = 400f

    val paint = Paint()
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawColor(Color.BLACK)
        paint.color = Color.GREEN
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 4f
        for (r in 1..3) {
            canvas.drawCircle(width / 2f, height.toFloat(), r * 220f, paint)
        }
        val x = width / 2f + Math.cos(Math.toRadians(180.0 - angle)).toFloat() * 660
        val y = height.toFloat() - Math.sin(Math.toRadians(180.0 - angle)).toFloat() * 660
        canvas.drawLine(width / 2f, height.toFloat(), x, y, paint)
        if (d1 < 100) {
            paint.color = Color.RED
            paint.style = Paint.Style.FILL
            val ox = width / 2f + Math.cos(Math.toRadians(180.0 - angle)).toFloat() * d1 * 6
            val oy = height.toFloat() - Math.sin(Math.toRadians(180.0 - angle)).toFloat() * d1 * 6
            canvas.drawCircle(ox, oy, 22f, paint)
        }
    }
    fun update(a: Int, dist1: Int) {
        angle = a.toFloat()
        d1 = dist1.toFloat()
        invalidate()
    }
}