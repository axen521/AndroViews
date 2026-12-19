package com.androbyte.androviews.types.shimmer

import android.animation.ValueAnimator
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.Shader
import android.graphics.drawable.Drawable
import android.text.Highlights
import android.view.View
import com.androbyte.androviews.AndroView

class AndroViewShimmerView(view: View) : AndroView(view) {
    private var alphaAnimator: ValueAnimator? = null
    private var slidingGlowAnimator: ValueAnimator? = null
    var slidingHighlightColor: Int = Color.argb(0.85f, 1f, 1f, 1f)

    fun startAlphaAnimation(speed:Float = 1f){
        stopAnimation()
        view.post {
            val anim = ValueAnimator.ofFloat(1f, 0.25f).apply {
                duration = (750 / speed).toLong()
                repeatMode = ValueAnimator.REVERSE
                repeatCount = ValueAnimator.INFINITE
                addUpdateListener {
                    view.alpha = it.animatedValue as Float
                }
            }
            alphaAnimator = anim
            anim.start()
        }
    }

    fun startSlidingGlowAnimation(speed:Float = 1f){
        stopAnimation()
        view.post {
            view.clipToOutline = true
            val drawable = ShineDrawable(slidingHighlightColor)
            view.foreground = drawable
            drawable.setBounds(0, 0, view.width, view.height)

            val anim = ValueAnimator.ofFloat(0f, 1f).apply {
                duration = (1000 / speed).toLong()
                repeatCount = ValueAnimator.INFINITE
                addUpdateListener {
                    drawable.setProgress(it.animatedValue as Float)
                }
            }
            slidingGlowAnimator = anim
            anim.start()
        }
    }

    fun stopAnimation(){ 
        alphaAnimator?.cancel(); alphaAnimator = null
        slidingGlowAnimator?.cancel(); slidingGlowAnimator = null
        view.alpha = 1f
        view.foreground = null
    }
}

private class ShineDrawable(val slidingHighlightColor: Int) : Drawable() {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var progress = 0f

    fun setProgress(value: Float) {
        progress = value
        invalidateSelf()
    }

    override fun draw(canvas: Canvas) {
        val w = bounds.width().toFloat()
        val h = bounds.height().toFloat()
        if (w <= 0f || h <= 0f) return

        val shineWidth = w * 0.7f
        val startX = -shineWidth + (w + shineWidth * 2f) * progress
        val gradient = LinearGradient(
            startX, 0f, startX + shineWidth, 0f,
            intArrayOf(
                Color.TRANSPARENT,
                slidingHighlightColor,
                Color.TRANSPARENT
            ),
            floatArrayOf(0f, 0.5f, 1f),
            Shader.TileMode.CLAMP
        )
        paint.shader = gradient
        canvas.drawRect(bounds, paint)
    }

    override fun setAlpha(alpha: Int) { paint.alpha = alpha }
    override fun setColorFilter(cf: ColorFilter?) { paint.colorFilter = cf }
    @Deprecated("Deprecated in Java")
    override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
}
