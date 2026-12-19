package com.androbyte.androviews

import android.view.View
import com.androbyte.androviews.androview.setBackground
import com.androbyte.androviews.androview.setBackgroundTint
import com.androbyte.androviews.types.shimmer.AndroViewShimmerLayout
import com.androbyte.androviews.types.shimmer.AndroViewShimmerView

class ShimmerLayoutScope(override val androView: AndroViewShimmerLayout,theme: Theme = Theme()) : AndroViewScope(androView,theme) {
    fun ShimmerView(
        modifier: AndroViewShimmerView.()->Unit = {},
        animation: ShimmerAnimation? = null
    ): AndroViewShimmerView {
        val view = View(context)
        val temp = AndroViewShimmerView(view)
        view.setBackgroundResource(R.drawable.clipped_background)
        androView.addAndroView(temp)
        temp.setBackgroundTint(theme.shimmer.viewBackgroundColor).slidingHighlightColor = theme.shimmer.slidingHighlightColor
        temp.modifier()
        androView.addChild(temp)
        if (animation is ShimmerAnimation.AlphaAnimation) temp.startAlphaAnimation(animation.speed)
        if (animation is ShimmerAnimation.SlidingGlowAnimation) temp.startSlidingGlowAnimation(animation.speed)
        return temp
    }
}

sealed interface ShimmerAnimation {
    data class AlphaAnimation(var speed: Float = 1f) : ShimmerAnimation
    data class SlidingGlowAnimation(var speed: Float = 1f) : ShimmerAnimation
}