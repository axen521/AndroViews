package com.androbyte.androviews.types.layout

import com.androbyte.androviews.AndroView
import com.androbyte.androviews.AndroViewGroup

class AndroViewCardRoot(val card: AndroViewCard, val root: AndroViewRoot) : AndroViewGroup(card.view){
    init {
        if (root.view.parent == null) {
            card.addAndroView(root)
        }
    }

    override fun <T : AndroView> addAndroView(temp: T): T {
        root.addAndroView(temp)
        return temp
    }
    override fun <T : AndroView> removeAndroView(temp: T): T {
        root.removeAndroView(temp)
        return temp
    }
}