package com.androbyte.androviews.templates

import com.androbyte.androviews.AndroView
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.toScope
import com.androbyte.androviews.types.glow.AndroViewGlowCard
import com.androbyte.androviews.types.layout.AndroViewCard

fun AndroViewScope.GlowCard(
    modifier: AndroViewGlowCard.() -> Unit = {},
    content: AndroViewScope.() -> Unit = {}
): AndroViewGlowCard {
    var card: AndroViewCard? = null
    val glow = GlowFrame()
    glow.toScope(theme){
        card = Card()
    }
    //--
    val newAndroview = AndroViewGlowCard(glow.view,card!!)
    androView.addAndroView(newAndroview)
    newAndroview.modifier()
    newAndroview.card.toScope(theme).content()
    return newAndroview
}
