package com.androbyte.androviews.types.shimmer

import androidx.constraintlayout.widget.ConstraintLayout
import com.androbyte.androviews.AndroViewGroup
import com.androbyte.androviews.androview.fade

class AndroViewShimmerLayout(view: ConstraintLayout) : AndroViewGroup(view) {
    private val viewlist = mutableListOf<AndroViewShimmerView>()
    internal fun addChild(child: AndroViewShimmerView){ viewlist.add(child) }
    fun hide(){
        fade {
            viewlist.forEach { it.stopAnimation() }
        }
    }
}