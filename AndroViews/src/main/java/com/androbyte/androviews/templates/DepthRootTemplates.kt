package com.androbyte.androviews.templates

import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.toScope
import com.androbyte.androviews.types.AndroViewDepthRoot
import com.androbyte.androviews.types.DepthFrameLayout

fun AndroViewScope.DepthRoot(
    sensitivity: Float = 1.0f,
    enable3DTilt: Boolean = true,
    modifier: AndroViewDepthRoot.() -> Unit = {},
    content: AndroViewScope.() -> Unit = {}
): AndroViewDepthRoot {
    val frameLayout = DepthFrameLayout(context).apply {
        this.sensitivity = sensitivity
        this.enable3DTilt = enable3DTilt
    }
    //--
    val newAndroView = AndroViewDepthRoot(frameLayout)
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    newAndroView.toScope(theme).content()
    return newAndroView
}
