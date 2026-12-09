package com.androbyte.androviews.templates

import android.annotation.SuppressLint
import android.view.MotionEvent.ACTION_DOWN
import android.view.MotionEvent.ACTION_MOVE
import android.view.MotionEvent.ACTION_UP
import android.view.View
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.ScrollView
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.androview.Layout.getW
import com.androbyte.androviews.androview.animate
import com.androbyte.androviews.androview.onSwipe
import com.androbyte.androviews.px
import com.androbyte.androviews.toScope
import com.androbyte.androviews.types.AndroViewScroll
import com.androbyte.androviews.types.layout.AndroViewCard
import com.androbyte.androviews.types.layout.AndroViewCardRoot
import com.androbyte.androviews.types.layout.AndroViewColumn
import com.androbyte.androviews.types.layout.AndroViewFrame
import com.androbyte.androviews.types.layout.AndroViewRoot
import com.androbyte.androviews.types.layout.AndroViewRow
import com.google.android.material.card.MaterialCardView

fun AndroViewScope.Card(
    modifier: AndroViewCard.() -> Unit = {},
    content: AndroViewScope.() -> Unit = {}
): AndroViewCard {
    val view = MaterialCardView(context).apply {
        id = View.generateViewId()
    }
    val temp = AndroViewCard(view)
    val card = theme.card
    temp.apply {
        setBackgroundStyle(
            card.backgroundColor,
            card.radius,
            card.strokeWidth,
            card.strokeColor
        )
        contentPadding(card.contentPadding)
    }
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    newAndroView.toScope(theme).content()
    return newAndroView
}

@SuppressLint("ClickableViewAccessibility")
fun AndroViewScope.SwipeableCard(
    modifier: AndroViewCard.() -> Unit = {},
    onSwipeRight:(()->Unit)? = null,
    onSwipeLeft: (()->Unit)? = null,
    threshold: Float = 200f,
    animationSpeed: Float = 1F,
    animationDuration: Long? = null,
    content: AndroViewScope.()->Unit = {}
) : AndroViewCard {
    val card = Card(modifier, content)
    var xStarting = 0f
    var deltaX = 0f
    card.view.setOnTouchListener { view, event ->
        if (ACTION_DOWN == event.action){
            xStarting = event.rawX
        }
        if (ACTION_MOVE == event.action){
            deltaX = event.rawX - xStarting
            view.translationX = deltaX
            view.rotation = deltaX * 0.05f
        }
        if (ACTION_UP == event.action){
            if (deltaX > threshold){ //right
                if (onSwipeRight!=null) {
                    val delta = androView.getW().getPx().toFloat() - xStarting + (card.view.x/2)
                    card.animate {
                        alpha(0f)
                        translation(x = delta.px())
                        rotation(z = delta * 0.05f)
                        if (animationDuration!=null) setDuration(animationDuration)
                        setDuraitonBySpeed(animationSpeed)
                        withEnd { onSwipeRight() }
                        start()
                    }
                }
            } else if (deltaX < -threshold){ //left
                if (onSwipeLeft!=null){
                    val delta = 0 - xStarting - (card.view.x/2)
                    card.animate {
                        alpha(0F)
                        translation(x = delta.px())
                        rotation(z = delta * 0.05f)
                        if (animationDuration!=null) setDuration(animationDuration)
                        setDuraitonBySpeed(animationSpeed)
                        withEnd { onSwipeLeft() }
                        start()
                    }
                }
            } else { //toCenter
                card.animate {
                    translation(x = 0f.px()).rotation(z = 0F).start()
                }
            }
        }
        return@setOnTouchListener true
    }
    return card
}

fun AndroViewScope.CardRoot(
    modifier: AndroViewCardRoot.() -> Unit = {},
    content: AndroViewScope.() -> Unit = {}
) = CardRoot(modifier,content,false)

internal fun AndroViewScope.CardRoot(
    modifier: AndroViewCardRoot.() -> Unit = {},
    content: AndroViewScope.() -> Unit = {},
    onlyReturn: Boolean = false
): AndroViewCardRoot {
    var root : AndroViewRoot? = null
    val card = Card{root = Root(applyLogo = false)}
    val temp = AndroViewCardRoot(card,root!!)
    if (onlyReturn) androView.removeAndroView(card)
    //--
    val newAndroView = temp
    newAndroView.modifier()
    newAndroView.toScope(theme).content()
    return newAndroView
}


fun AndroViewScope.Column(
    modifier: AndroViewColumn.() -> Unit = {},
    content: AndroViewScope.() -> Unit = {}
): AndroViewColumn {
    val view = LinearLayout(context).apply {
        id = View.generateViewId()
        orientation = LinearLayout.VERTICAL
    }
    val temp = AndroViewColumn(view)
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    newAndroView.toScope(theme).content()
    return newAndroView
}

fun AndroViewScope.Row(
    modifier: AndroViewRow.() -> Unit = {},
    content: AndroViewScope.() -> Unit = {}
): AndroViewRow {
    val view = LinearLayout(context).apply {
        id = View.generateViewId()
        orientation = LinearLayout.HORIZONTAL
    }
    val temp = AndroViewRow(view)
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    newAndroView.toScope(theme).content()
    return newAndroView
}

fun AndroViewScope.Frame(
    modifier: AndroViewFrame.() -> Unit = {},
    content: AndroViewScope.() -> Unit = {}
): AndroViewFrame {
    val view = FrameLayout(context).apply {
        id = View.generateViewId()
    }
    val temp = AndroViewFrame(view)
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    newAndroView.toScope(theme).content()
    return newAndroView
}

fun AndroViewScope.Scroll(
    orientation: Orientation,
    modifier: AndroViewScroll.() -> Unit = {},
    content: AndroViewScope.() -> Unit = {}
): AndroViewScroll {
    val view = when (orientation) {
        Orientation.Vertical -> ScrollView(context)
        Orientation.Horizontal -> HorizontalScrollView(context)
    }.apply {
        id = View.generateViewId()
    }
    val temp = AndroViewScroll(view)
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    newAndroView.toScope(theme).content()
    return newAndroView
}

enum class Orientation { Vertical, Horizontal }
