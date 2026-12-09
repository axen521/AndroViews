package com.androbyte.androviews.types

import androidx.constraintlayout.widget.ConstraintLayout
import com.androbyte.androviews.AndroViewGroup
import com.google.android.material.card.MaterialCardView
import com.androbyte.androviews.androview.*

class AndroViewDialogOverlay(override val view: ConstraintLayout, val isBottom: Boolean) : AndroViewGroup(view) {
    val card: MaterialCardView? get() = view.getChildAt(0) as? MaterialCardView
    val root: ConstraintLayout? get() = card?.getChildAt(0) as? ConstraintLayout

    var animationDuration = 300L

    fun hideNonAnimate() {
        fade(FadeTo.Hide, 0L)
        if (isBottom && card != null) {
            card?.animate()?.translationY(card!!.height.toFloat())?.setDuration(0L)
        }
    }

    fun hide() {
        fade(FadeTo.Hide, animationDuration)
        if (isBottom && card != null) {
            card?.animate()?.translationY(card!!.height.toFloat())?.setDuration(animationDuration)
        }
    }

    fun show() {
        fade(FadeTo.Show, animationDuration)
        if (isBottom && card != null) {
            card?.animate()?.translationY(0F)?.setDuration(animationDuration)
        }
    }
}
