package com.androbyte.androviews.androview.Layout

import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.updateLayoutParams
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.DpToPx
import com.androbyte.androviews.IntegerValue
import com.androbyte.androviews.PxToDp
import com.androbyte.androviews.androview.Layout.setH
import com.androbyte.androviews.androview.Layout.setW
import com.androbyte.androviews.px
import com.androbyte.androviews.types.FullRatio
import com.androbyte.androviews.types.LayParams
import com.androbyte.androviews.types.Ratio
import com.androbyte.androviews.types.RatioValueType
import com.androbyte.androviews.types.Resolution

fun <T : AndroView> T.ensureLayoutParams(): ViewGroup.LayoutParams {
    if (view.layoutParams == null) {
        view.layoutParams = ConstraintLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }
    return view.layoutParams
}

fun <T : AndroView> T.setSize(w: IntegerValue, h: IntegerValue): T {
    setW(w)
    setH(h)
    return this
}

fun <T : AndroView> T.setSize(size: IntegerValue): T {
    setW(size)
    setH(size)
    return this
}

fun <T : AndroView> T.setSize(paramW: LayParams, paramH: LayParams): T{
    setW(paramW)
    setH(paramH)
    return this
}

fun <T : AndroView> T.setSize(params: LayParams): T {
    setW(params)
    setH(params)
    return this
}


fun <T : AndroView> T.setW(w: IntegerValue): T {
    ensureLayoutParams()
    view.updateLayoutParams { width = w.Get(context).getPx() }
    return this
}

fun <T : AndroView> T.setW(paramW: LayParams): T {
    ensureLayoutParams()
    val whenParamW = when (paramW) {
        LayParams.MatchParent -> ViewGroup.LayoutParams.MATCH_PARENT
        LayParams.MatchConstraint -> ConstraintLayout.LayoutParams.MATCH_CONSTRAINT
        LayParams.WrapContent -> ViewGroup.LayoutParams.WRAP_CONTENT
    }
    view.updateLayoutParams { width = whenParamW }
    return this
}

fun <T : AndroView> T.setH(h: IntegerValue): T {
    ensureLayoutParams()
    view.updateLayoutParams { height = h.Get(context).getPx() }
    return this
}

fun <T : AndroView> T.setH(paramH: LayParams): T {
    ensureLayoutParams()
    val whenParamH = when (paramH) {
        LayParams.MatchParent -> ViewGroup.LayoutParams.MATCH_PARENT
        LayParams.MatchConstraint -> ConstraintLayout.LayoutParams.MATCH_CONSTRAINT
        LayParams.WrapContent -> ViewGroup.LayoutParams.WRAP_CONTENT
    }
    view.updateLayoutParams { height = whenParamH }
    return this
}

fun <T : AndroView> T.getW(): IntegerValue.Get = view.width.px().Get(view.context)
fun <T : AndroView> T.getH(): IntegerValue.Get = view.height.px().Get(view.context)

fun <T : AndroView> T.applyRatio(fullRatio: FullRatio) {
    val res = fullRatio.findResolution(context)
    applyResolution(res)
}

fun <T : AndroView> T.applyRatio(ratio: Ratio,ratioFixValue: RatioFixValueFunction.()-> FullRatio) {
    val res = RatioFixValueFunction(ratio).ratioFixValue().findResolution(context)
    applyResolution(res)
}
class RatioFixValueFunction(val ratio: Ratio){
    fun width(value : IntegerValue) = ratio.fixer(value, RatioValueType.width)
    fun height(value : IntegerValue) = ratio.fixer(value, RatioValueType.height)
}

fun <T : AndroView> T.applyResolution(resolution: Resolution) {
    setW(resolution.widthPx.px())
    setH(resolution.heightPx.px())
}