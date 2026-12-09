package com.androbyte.androviews

import android.content.Context
import android.graphics.Color
import android.util.DisplayMetrics
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import com.androbyte.androviews.androview.Layout.setH
import com.androbyte.androviews.androview.Layout.setW
import com.androbyte.androviews.androview.post
import com.androbyte.androviews.androview.setBackground
import com.androbyte.androviews.androview.setConstraints

import com.androbyte.androviews.templates.AVLogo
import com.androbyte.androviews.templates.Root
import com.androbyte.androviews.templates.toScreenManager
import com.androbyte.androviews.types.layout.AndroViewRoot
import com.androbyte.androviews.types.LayParams
import com.androbyte.androviews.types.screen.AndroViewScreen
import com.androbyte.androviews.types.screen.AndroViewScreenManager
import kotlin.math.roundToInt

fun <T : AndroView> ViewGroup.addAndroView(template: T): T {
    addView(template.view)
    return template
}

fun ConstraintLayout.asScreenManager(theme: Theme = Theme(), content: ScreenManagerScope.()-> Unit): AndroViewScreenManager {
    val temp = asRoot(theme)
    val manager = temp.toScreenManager()
    ScreenManagerScope(manager, theme).content()
    return manager
}

fun ViewGroup.createRoot(
    theme: Theme = Theme()
): AndroViewRoot {
    val rootView = ConstraintLayout(context)
    addView(rootView)
    return rootView.asRoot(theme)
}

fun ViewGroup.createScope(
    theme: Theme = Theme(),
    block: AndroViewScope.() -> Unit
) {
    val root = createRoot(theme)
    root.toScope(theme).block()
}

fun View.toAndroView() = AndroView(this)
fun ViewGroup.toAndroView() = AndroViewGroup(this)
fun AndroView.toView() = this.view
fun AndroViewGroup.toScope(theme: Theme = Theme()) = AndroViewScope(this,theme)
fun <T : AndroViewGroup> T.toScope(theme: Theme = Theme(),block: AndroViewScope.() -> Unit): T {AndroViewScope(this,theme).block() ; return this}

fun ConstraintLayout.asRoot(theme: Theme): AndroViewRoot {
    val temp = AndroViewRoot(this)
    temp.setBackground(theme.root.backgroundColor)
    temp.setW(LayParams.MatchParent)
    temp.setH(LayParams.MatchParent)
    temp.toScope(theme){ AVLogo(2).setConstraints(start = {null}, top = {null}) }
    return temp
}

fun ConstraintLayout.asScope(
    theme: Theme = Theme(),
    block: AndroViewScope.() -> Unit = {}
): AndroViewRoot {
    val temp = asRoot(theme)
    temp.toScope(theme).block()
    return temp
}
