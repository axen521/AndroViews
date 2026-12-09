package com.androbyte.androviews.templates

import android.content.Context
import android.graphics.Color
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.IntegerValue
import com.androbyte.androviews.androview.*
import com.androbyte.androviews.androview.Layout.setH
import com.androbyte.androviews.androview.Layout.setPadding
import com.androbyte.androviews.androview.Layout.setW
import com.androbyte.androviews.dp
import com.androbyte.androviews.px
import com.androbyte.androviews.toScope
import com.androbyte.androviews.types.AndroViewButton
import com.androbyte.androviews.types.AndroViewCustom
import com.androbyte.androviews.types.layout.AndroViewRoot
import com.androbyte.androviews.types.AndroViewSpacer
import com.androbyte.androviews.types.AndroViewTxt
import com.androbyte.androviews.types.LayParams

fun AndroViewScope.Button(
    txt: String = "",
    modifier: AndroViewButton.() -> Unit = {},
    onClick: () -> Unit = {}
): AndroViewButton {
    val view = Button(context).apply {
        isAllCaps = false
        id = View.generateViewId()
    }
    val template = AndroViewButton(view)
    template.setBackgroundStyleFor(theme)
        .text(txt)
        .textColor(theme.button.textColor)
        .setW(LayParams.WrapContent)
        .setPadding(12.dp())
        .animatedOnClick { onClick() }
    //--
    val newAndroView = template
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}

fun AndroViewScope.Root( //Mecburi logo ekleme
    modifier: AndroViewRoot.() -> Unit = {},
    content: AndroViewScope.() -> Unit
) = Root(modifier,content,true)
internal fun AndroViewScope.Root(
    modifier: AndroViewRoot.() -> Unit = {},
    content: AndroViewScope.() -> Unit = {},
    applyLogo: Boolean = true,
    onlyReturn: Boolean = false
): AndroViewRoot {
    val view = ConstraintLayout(context).apply { id = View.generateViewId() }
    val temp = AndroViewRoot(view)
    temp.setBackground(theme.root.backgroundColor)
    temp.setW(LayParams.MatchParent)
    temp.setH(LayParams.MatchParent)
    if (applyLogo){
        temp.toScope(theme).AVLogo(2).setConstraints(startOn = false, topOn = false)
    }
    if (onlyReturn) return temp
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    newAndroView.toScope(theme).content()
    return newAndroView
}

fun AndroViewScope.Spacer(
    w: IntegerValue = 0.px(),
    h: IntegerValue = 0.px(),
    modifier: AndroViewSpacer.() -> Unit = {}
): AndroViewSpacer {
    val view = View(context).apply { id = View.generateViewId() }
    val temp = AndroViewSpacer(view)
    temp.setW(w)
    temp.setH(h)
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}

fun AndroViewScope.Txt(
    txt: String,
    modifier: AndroViewTxt.() -> Unit = {}
): AndroViewTxt {
    val view = TextView(context).apply {
        text = txt
        id = View.generateViewId()
    }
    val temp = AndroViewTxt(view)
    val txt = theme.txt
    temp.apply {
        textColor(txt.textColor)
        textSize(txt.textSize)
        setBackground(txt.backgroundColor)
        if (txt.bold) bold()
        if (txt.italic) italic()
        if (txt.textFont != null) textFont(txt.textFont!!)
    }
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}

fun <T : View> AndroViewScope.CustomView(
    factory: (Context) -> T,
    modifier: AndroViewCustom.() -> Unit = {}
): AndroViewCustom {
    val rawView = factory(context).apply {
        if (id == View.NO_ID) id = View.generateViewId()
    }
    val newAndroView = AndroViewCustom(rawView)
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}

fun <T: View> AndroViewScope.CustomView(
    view : T,
    modifier: AndroViewCustom.() -> Unit = {}
): AndroViewCustom {
    val newAndroView = AndroViewCustom(view)
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}