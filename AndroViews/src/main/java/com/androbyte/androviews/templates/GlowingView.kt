package com.androbyte.androviews.templates

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.BlurMaskFilter
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.widget.FrameLayout
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.DpToPx
import com.androbyte.androviews.toScope
import com.androbyte.androviews.types.glow.AndroViewGlowFrame

fun AndroViewScope.GlowFrame(
    modifier: AndroViewGlowFrame.() -> Unit = {},
    content: AndroViewScope.() -> Unit = {}
): AndroViewGlowFrame {
    val view = GlowingFrameLayout(context)
    //--
    val newAndroview = AndroViewGlowFrame(view)
    androView.addAndroView(newAndroview)
    newAndroview.modifier()
    newAndroview.toScope(theme).content()
    return newAndroview
}

class GlowingFrameLayout(context: Context) : FrameLayout(context) {

    private var glowColor = Color.WHITE
    private var cornerRadius = 70f
    private var glowSize = 10f.DpToPx(context)

    init {
        setWillNotDraw(false)
        this.id = generateViewId()
        updateLayout()
    }

    private val glowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        maskFilter = BlurMaskFilter(glowSize, BlurMaskFilter.Blur.OUTER)
        color = glowColor
    }

    @SuppressLint("DrawAllocation")
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        glowPaint.apply {
            maskFilter = BlurMaskFilter(glowSize, BlurMaskFilter.Blur.OUTER)
            color = glowColor
        }

        // Parlamanın çizileceği dikdörtgen alan (Padding düşülmüş alan)
        val rect = RectF(
            glowSize,
            glowSize,
            width - glowSize,
            height - glowSize
        )

        canvas.drawRoundRect(rect, cornerRadius, cornerRadius, glowPaint)
    }

    fun updateParameters(radius: Float? = null, size: Float? = null, color: Int? = null) {
        if (radius != null) this.cornerRadius = radius
        if (color != null) this.glowColor = color
        if (size != null) this.glowSize = size

        updateLayout()
    }
    fun setGlowParameters(radius: Float, size: Float, color: Int) {
        this.cornerRadius = radius
        this.glowSize = size
        this.glowColor = color
        updateLayout()
    }

    private fun updateLayout() {
        val pad = glowSize.toInt()
        setPadding(pad,pad,pad,pad)
    }

}
