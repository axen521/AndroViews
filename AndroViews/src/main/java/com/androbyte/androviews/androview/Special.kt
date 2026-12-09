package com.androbyte.androviews.androview

import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.updateLayoutParams
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.types.ConstraintsHorizontal
import com.androbyte.androviews.types.ConstraintsVertical
import com.androbyte.androviews.types.FadeTo

// --- Special Methods ---
fun <T : AndroView> T.setCenterLocation(x: Int, y: Int): T {

    view.post {
        val parent = view.parent
        if (parent is ViewGroup) {
            if (view.layoutParams !is ConstraintLayout.LayoutParams) return@post
            view.updateLayoutParams<ConstraintLayout.LayoutParams> {
                startToStart = ConstraintLayout.LayoutParams.PARENT_ID
                endToEnd = ConstraintLayout.LayoutParams.PARENT_ID
                topToTop = ConstraintLayout.LayoutParams.PARENT_ID
                bottomToBottom = ConstraintLayout.LayoutParams.PARENT_ID
                horizontalBias = x / 100f
                verticalBias = y / 100f
            }
        }
    }
    return this
}

//OldFun
internal fun <T : AndroView> T.setConstraints(
    start: AndroView? = null, startTo: ConstraintsHorizontal = ConstraintsHorizontal.Start, startOn: Boolean = true,
    top: AndroView? = null, topTo: ConstraintsVertical = ConstraintsVertical.Top, topOn: Boolean = true,
    end: AndroView? = null, endTo: ConstraintsHorizontal = ConstraintsHorizontal.End, endOn: Boolean = true,
    bottom: AndroView? = null, bottomTo: ConstraintsVertical = ConstraintsVertical.Bottom, bottomOn: Boolean = true,
): T {
    view.post {
        val parent = view.parent
        if (parent is ViewGroup) {
            if (view.layoutParams !is ConstraintLayout.LayoutParams) return@post
            view.updateLayoutParams<ConstraintLayout.LayoutParams> {
                if (startOn) {
                    val startId = start?.view?.id ?: ConstraintLayout.LayoutParams.PARENT_ID
                    when (startTo) {
                        ConstraintsHorizontal.Start -> startToStart = startId
                        ConstraintsHorizontal.End -> startToEnd = startId
                    }
                }

                if (endOn) {
                    val endId = end?.view?.id ?: ConstraintLayout.LayoutParams.PARENT_ID
                    when (endTo) {
                        ConstraintsHorizontal.Start -> endToStart = endId
                        ConstraintsHorizontal.End -> endToEnd = endId
                    }
                }

                if (topOn) {
                    val topId = top?.view?.id ?: ConstraintLayout.LayoutParams.PARENT_ID
                    when (topTo) {
                        ConstraintsVertical.Top -> topToTop = topId
                        ConstraintsVertical.Bottom -> topToBottom = topId
                    }
                }

                if (bottomOn) {
                    val bottomId = bottom?.view?.id ?: ConstraintLayout.LayoutParams.PARENT_ID
                    when (bottomTo) {
                        ConstraintsVertical.Top -> bottomToTop = bottomId
                        ConstraintsVertical.Bottom -> bottomToBottom = bottomId
                    }
                }
            }
        }
    }
    return this
}

class ConstraintsHorizontalsFunction{
    fun toStart(androView:AndroView) = ConstraintHorizontal(androView, ConstraintsHorizontal.Start)
    fun toEnd(androView:AndroView) = ConstraintHorizontal(androView, ConstraintsHorizontal.End)
}
data class ConstraintHorizontal(val androView: AndroView,val constraint: ConstraintsHorizontal)
class ConstraintsVerticalsFunction{
    fun toTop(androView:AndroView) = ConstraintVertical(androView, ConstraintsVertical.Top)
    fun toBottom(androView:AndroView) = ConstraintVertical(androView, ConstraintsVertical.Bottom)
}
data class ConstraintVertical(val androView: AndroView,val constraint: ConstraintsVertical)

fun <T : AndroView> T.setConstraints(
    start: (ConstraintsHorizontalsFunction.()->ConstraintHorizontal?)? = null,
    top: (ConstraintsVerticalsFunction.()->ConstraintVertical?)? = null,
    end: (ConstraintsHorizontalsFunction.()->ConstraintHorizontal?)? = null,
    bottom: (ConstraintsVerticalsFunction.()->ConstraintVertical?)? = null,
    onlyInitThese: Boolean = false
): T {


    val s = start != null
    val t = top != null
    val b = bottom != null
    val e = end != null
    if ((start == null && top == null) && (bottom == null && end == null)){
        setConstraints(startOn = true)
        return this
    }
    val start = start?.let { ConstraintsHorizontalsFunction().it() }
    val end = end?.let { ConstraintsHorizontalsFunction().it() }
    val top = top?.let { ConstraintsVerticalsFunction().it() }
    val bottom = bottom?.let { ConstraintsVerticalsFunction().it() }

    setConstraints(
        start = start?.androView,
        startTo = start?.constraint ?:ConstraintsHorizontal.Start,

        end = end?.androView,
        endTo = end?.constraint ?:ConstraintsHorizontal.End,

        top = top?.androView,
        topTo = top?.constraint ?:ConstraintsVertical.Top,

        bottom = bottom?.androView,
        bottomTo = bottom?.constraint ?:ConstraintsVertical.Bottom,

        startOn = if(onlyInitThese) s else if (s) start != null else true,
        topOn = if(onlyInitThese) t else if (t) top != null else true,
        bottomOn = if(onlyInitThese) b else if (b) bottom != null else true,
        endOn = if(onlyInitThese) e else if (e) end != null else true
    )
    return this
}

fun <T : AndroView> T.fade(fadeTo: FadeTo = FadeTo.Hide, duration: Long = 300L, onEnd: () -> Unit = {}): T {
    with(view) {
        animate().cancel()
        if (fadeTo == FadeTo.Show) {
            alpha = 0f
            visibility = View.VISIBLE
            animate()
                .alpha(1f)
                .setDuration(duration)
                .withEndAction { onEnd() }
                .start()
        } else {
            animate()
                .alpha(0f)
                .setDuration(duration)
                .withEndAction {
                    visibility = View.GONE
                    onEnd()
                }
                .start()
        }
    }
    return this
}