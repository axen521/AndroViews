package com.androbyte.androviews

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path

object AndroViewVectors {

    private const val VIEWPORT_SIZE = 108f

    /**
     * Vector1: Mavi A/V sembolü ve #80A8E5 arka plan.
     */
    fun drawVector1(canvas: Canvas) {
        draw(
            canvas = canvas,
            backgroundColor = Color.rgb(128, 168, 229),
            shadowColor = Color.BLACK,
            mainColor = Color.rgb(48, 127, 255),
            lineColor = Color.rgb(204, 224, 255)
        )
    }

    /**
     * Vector2: Siyah-beyaz, yarı saydam sembol.
     * Arka plan şeffaftır.
     */
    fun drawVector2(canvas: Canvas) {
        draw(
            canvas = canvas,
            backgroundColor = null,
            shadowColor = Color.parseColor("#7F444444"),
            mainColor = Color.parseColor("#7FFFFFFF"),
            lineColor = Color.parseColor("#BFFFFFFF")
        )
    }

    private fun draw(
        canvas: Canvas,
        backgroundColor: Int?,
        shadowColor: Int,
        mainColor: Int,
        lineColor: Int
    ) {
        // Arka planı canvas'ın tamamına uygula.
        if (backgroundColor != null) {
            canvas.drawColor(backgroundColor)
        }

        // 108x108 viewport'u koruyarak canvas'a sığdır.
        val scale = minOf(
            canvas.width / VIEWPORT_SIZE,
            canvas.height / VIEWPORT_SIZE
        )

        if (scale <= 0f) return

        val offsetX = (canvas.width - VIEWPORT_SIZE * scale) / 2f
        val offsetY = (canvas.height - VIEWPORT_SIZE * scale) / 2f

        val saveCount = canvas.save()

        canvas.translate(offsetX, offsetY)
        canvas.scale(scale, scale)

        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }

        // 1. Gölge: Alttaki V
        paint.color = shadowColor
        paint.strokeWidth = 6.8f

        val shadow = Path().apply {
            moveTo(40f, 54f)
            lineTo(54f, 76f)
            lineTo(68f, 54f)
        }

        canvas.drawPath(shadow, paint)

        // 2. Ana Λ
        paint.color = mainColor
        paint.strokeWidth = 7f

        val main = Path().apply {
            moveTo(40f, 54f)
            lineTo(54f, 32f)
            lineTo(68f, 54f)
        }

        canvas.drawPath(main, paint)

        // 3. A harfini oluşturan yatay çizgi
        paint.color = lineColor
        paint.strokeWidth = 5f

        val crossbar = Path().apply {
            moveTo(47f, 48f)
            lineTo(69f, 48f)
        }

        canvas.drawPath(crossbar, paint)

        canvas.restoreToCount(saveCount)
    }
}
