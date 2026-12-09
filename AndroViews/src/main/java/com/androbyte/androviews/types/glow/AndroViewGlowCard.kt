package com.androbyte.androviews.types.glow

import com.androbyte.androviews.AndroView
import com.androbyte.androviews.AndroViewGroup
import com.androbyte.androviews.FloatValue
import com.androbyte.androviews.templates.GlowingFrameLayout
import com.androbyte.androviews.types.layout.AndroViewCard

class AndroViewGlowCard(override val view: GlowingFrameLayout, val card: AndroViewCard) : AndroViewGroup(view) {
    fun updateParameters(radius: Float? = null, size: FloatValue? = null, color: Int? = null) {
        view.updateParameters(radius, size?.Get(context)?.getPx(), color)
        if (radius!=null) card.radius(radius)
        if (color !=null) card.strokeColor(color)
    }

    override fun <T : AndroView> addAndroView(temp: T): T {
        card.addAndroView(temp)
        return temp
    }

    override fun <T : AndroView> removeAndroView(temp: T): T {
        card.removeAndroView(temp)
        return temp
    }

    fun setGlowParameters(radius: Float, size: FloatValue, color: Int) {
        view.setGlowParameters(radius, size.Get(context).getPx(), color)
        card.radius(radius)
        card.strokeColor(color)
    }
}