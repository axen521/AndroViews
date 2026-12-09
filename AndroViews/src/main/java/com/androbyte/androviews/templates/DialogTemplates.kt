package com.androbyte.androviews.templates

import android.graphics.Color
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.Theme
import com.androbyte.androviews.androview.Layout.elevation
import com.androbyte.androviews.androview.Layout.setH
import com.androbyte.androviews.androview.Layout.setW
import com.androbyte.androviews.androview.onClick
import com.androbyte.androviews.androview.setCenterLocation
import com.androbyte.androviews.dp
import com.androbyte.androviews.toScope
import com.androbyte.androviews.types.AndroViewDialogOverlay
import com.androbyte.androviews.types.LayParams
import com.androbyte.androviews.types.layout.AndroViewCard
import com.androbyte.androviews.types.layout.AndroViewRoot

internal fun AndroViewScope.DialogOverlay(isBottom: Boolean = false): AndroViewDialogOverlay {
    val frame = ConstraintLayout(context).apply {
        isClickable = true
        isFocusable = true
    }
    frame.setBackgroundColor(Color.argb(0.5F, 0F, 0F, 0F))
    val p = ViewGroup.LayoutParams.MATCH_PARENT
    frame.layoutParams = ViewGroup.LayoutParams(p, p)
    val temp = AndroViewDialogOverlay(frame, isBottom)
    temp.elevation(100f)// referans yükseklik
    temp.onClick { temp.hide() }
    return temp
}

fun AndroViewScope.Dialog(
    modifiers: (AndroViewDialogOverlay, AndroViewCard, AndroViewRoot) -> Unit = { _, _, _ -> },
    content: AndroViewScope.() -> Unit
): DialogAndroView {
    val overlay = DialogOverlay(true)
    var card :AndroViewCard? = null
    var root: AndroViewRoot? = null
    overlay.toScope(theme){
        card = Card().toScope(theme){
            root = Root(applyLogo = false)
        }
    }
    card!!;root!!

    card.setCenterLocation(50, 50)
    card.setW(300.dp()).setH(150.dp())
    //--
    val newAndroView = DialogAndroView(overlay, card, root)
    modifiers(
        newAndroView.overlay,
        newAndroView.card,
        newAndroView.root
    )
    newAndroView.root.toScope(theme).content()
    androView.addAndroView(newAndroView.overlay)
    return newAndroView
}

fun AndroViewScope.BottomSheet(
    modifiers: (AndroViewDialogOverlay, AndroViewCard, AndroViewRoot) -> Unit = { _, _, _ -> },
    content: AndroViewScope.() -> Unit
): DialogAndroView {
    val overlay = DialogOverlay(true)
    var card :AndroViewCard? = null
    var root: AndroViewRoot? = null
    overlay.toScope(theme){
        card = Card().toScope(theme){
            root = Root(applyLogo = false)
        }
    }
    card!!;root!!

    card.setCenterLocation(0, 100)
    card.setW(LayParams.MatchParent).setH(100.dp())
    //--
    val newAndroView = DialogAndroView(overlay, card, root)
    modifiers(
        newAndroView.overlay,
        newAndroView.card,
        newAndroView.root
    )
    newAndroView.root.toScope(theme).content()
    androView.addAndroView(newAndroView.overlay)
    return newAndroView
}

data class DialogAndroView(
    val overlay: AndroViewDialogOverlay,
    val card: AndroViewCard,
    val root: AndroViewRoot
)
