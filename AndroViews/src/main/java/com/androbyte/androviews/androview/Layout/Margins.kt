package com.androbyte.androviews.androview.Layout

import android.view.ViewGroup
import androidx.core.view.updateLayoutParams
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.IntegerValue
import com.androbyte.androviews.px


fun <T : AndroView> T.setMargins(all: IntegerValue): T =
    setMargins(all, all, all, all)

fun <T : AndroView> T.setMargins(horizontal: IntegerValue, vertical: IntegerValue): T =
    setMargins(horizontal, vertical, horizontal, vertical)

fun <T : AndroView> T.setMargins(left: IntegerValue = 0.px(), top: IntegerValue = 0.px(), right: IntegerValue = 0.px(), bottom: IntegerValue = 0.px()): T {
    ensureLayoutParams()
    val convert: (IntegerValue) -> Int = { int -> int.Get(context).getPx() }
    view.updateLayoutParams<ViewGroup.MarginLayoutParams> {
        setMargins(convert(left), convert(top), convert(right), convert(bottom))
    }
    return this
}