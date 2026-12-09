package com.androbyte.androviews.androview.Layout

import com.androbyte.androviews.AndroView
import com.androbyte.androviews.IntegerValue
import com.androbyte.androviews.px

fun <T : AndroView> T.setPadding(all: IntegerValue): T =
    setPadding(all, all, all, all)

fun <T : AndroView> T.setPadding(horizontal: IntegerValue, vertical: IntegerValue): T =
    setPadding(horizontal, vertical, horizontal, vertical)

fun <T : AndroView> T.setPadding(left: IntegerValue = 0.px(), top: IntegerValue = 0.px(), right: IntegerValue = 0.px(), bottom: IntegerValue = 0.px()): T {
    ensureLayoutParams()
    val convert: (IntegerValue) -> Int = { int -> int.Get(context).getPx() }
    view.setPadding(convert(left), convert(top), convert(right), convert(bottom))
    return this
}