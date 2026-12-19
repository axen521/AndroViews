package com.androbyte.androviews.templates

import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.view.Gravity
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.R
import com.androbyte.androviews.androview.Layout.elevation
import com.androbyte.androviews.androview.Layout.gone
import com.androbyte.androviews.androview.Layout.setMargins
import com.androbyte.androviews.androview.Layout.setPadding
import com.androbyte.androviews.androview.Layout.setSize
import com.androbyte.androviews.androview.Layout.setW
import com.androbyte.androviews.androview.setBackground
import com.androbyte.androviews.androview.setBackgroundRes
import com.androbyte.androviews.androview.setBackgroundTint
import com.androbyte.androviews.androview.setCenterLocation
import com.androbyte.androviews.androview.setConstraints
import com.androbyte.androviews.dp
import com.androbyte.androviews.helpers.IconObject
import com.androbyte.androviews.types.AndroViewBadge
import com.androbyte.androviews.types.AndroViewBadgeCountable
import com.androbyte.androviews.types.AndroViewDialogOverlay
import com.androbyte.androviews.types.AndroViewImage
import com.androbyte.androviews.types.AndroViewInput
import com.androbyte.androviews.types.LayParams
import com.androbyte.androviews.types.layout.AndroViewCard
import com.androbyte.androviews.types.layout.AndroViewRoot
import com.androbyte.androviews.types.notice.AndroViewToast

fun AndroViewScope.Toast(
    showText: String = "",
    modifier: AndroViewToast.() -> Unit = {}
): AndroViewToast {
    var view: TextView? = null
    val card = Card { view = Txt(showText).view }
    val temp = AndroViewToast(view!!,card) // It is already added to the screen
    card.setCenterLocation(50,100).setMargins(bottom = 50.dp()).gone().contentPadding(36.dp(),10.dp())
    card.radius(theme.toast.radius).cardBackgroundColor(theme.toast.backgroundColor)
    temp.textColor(theme.toast.textColor)
    temp.modifier()
    if (showText != "") {
        temp.showText()
    }
    return temp
}

fun AndroViewScope.ToastNative(text: String){ Toast.makeText(context,text, Toast.LENGTH_SHORT).show() }

fun AndroViewScope.AttentionDialog(
    modifiers: (AndroViewDialogOverlay, AndroViewCard, AndroViewRoot) -> Unit = { _, _, _ -> },
    icon: IconObject? = null,
    title: String = "",
    description: String = "",
    agreeButtonText: String = "Agree",
    agreeButtonOnclick: ()->Unit = {}
): DialogAndroView{
    var overlay: AndroViewDialogOverlay? = null
    val dialog = Dialog({o,c,r->overlay=o;modifiers(o,c,r)}) {
        var image: AndroViewImage? = null
        if (icon!=null) image = Image { imageIconObject(icon);setCenterLocation(0,0) }
        val title = Txt(title)
        if (image==null) title.setCenterLocation(50,0) else title.setConstraints(start = {toEnd(image)}, bottom = {null})
        Txt(description) { setConstraints(top = {toBottom(title)}).setW(LayParams.MatchParent) }
        val cancelButton = Button("Cancel") { overlay?.hide() }
        cancelButton.setCenterLocation(0,100)
        val agreeButton = Button(agreeButtonText) { overlay?.hide() ; agreeButtonOnclick() }
        agreeButton.setCenterLocation(100,100)
    }
    return dialog
}

fun AndroViewScope.Badge(toAndroView: AndroView, modifier: AndroViewBadge.() -> Unit = {}): AndroViewBadge{
    val temp = AndroViewBadge(View(context))
    androView.addAndroView(temp)
    val elevation = toAndroView.view.elevation + 10f
    temp.setBackgroundRes(R.drawable.badge_background).elevation(elevation).setSize(8.dp()).setConstraints(onlyInitThese = true, end = {toEnd(toAndroView)}, top = {toTop(toAndroView)})
    temp.setBackgroundTint(theme.badge.backgroundColor)
    temp.modifier()
    return temp
}

fun AndroViewScope.Badge(toAndroView: AndroView,count:Int, modifier: AndroViewBadgeCountable.() -> Unit = {}): AndroViewBadgeCountable{
    val temp = AndroViewBadgeCountable(TextView(context).apply {
        text = count.toString() ; textAlignment = TextView.TEXT_ALIGNMENT_CENTER; textSize = 12f
    })
    androView.addAndroView(temp)
    val elevation = toAndroView.view.elevation + 10f
    temp.setBackgroundRes(R.drawable.badge_background).elevation(elevation).setSize(16.dp()).setConstraints(onlyInitThese = true, end = {toEnd(toAndroView)}, top = {toTop(toAndroView)})
    temp.setBackgroundTint(theme.badge.backgroundColor).view.setTextColor(theme.badge.textColor)
    temp.modifier()
    return temp
}