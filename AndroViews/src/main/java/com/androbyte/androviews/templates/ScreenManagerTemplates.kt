package com.androbyte.androviews.templates

import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.ScreenManagerScope
import com.androbyte.androviews.types.layout.AndroViewRoot
import com.androbyte.androviews.types.screen.AndroViewScreenManager

fun AndroViewRoot.toScreenManager() = AndroViewScreenManager(view)
fun AndroViewScope.ScreenManager(
    modifier: AndroViewScreenManager.() -> Unit = {},
    content: ScreenManagerScope.()-> Unit = {}
): AndroViewScreenManager {
    val root = Root(applyLogo = false)
    //--
    val manager = AndroViewScreenManager(root.view)
    androView.addAndroView(manager)
    manager.modifier()
    ScreenManagerScope(manager,theme).content()
    return manager
}

