package com.androbyte.androviews.types.glow

import com.androbyte.androviews.AndroViewGroup
import com.androbyte.androviews.FloatValue
import com.androbyte.androviews.templates.GlowingFrameLayout

class AndroViewGlowFrame(override val view: GlowingFrameLayout) : AndroViewGroup(view) {
    fun updateParameters(radius: Float? = null, size: FloatValue? = null, color: Int? = null) {
        view.updateParameters(radius, size?.Get(context)?.getPx(), color)
    }

    fun setGlowParameters(radius: Float, size: FloatValue, color: Int) {
        view.setGlowParameters(radius, size.Get(context).getPx(), color)
    }
}