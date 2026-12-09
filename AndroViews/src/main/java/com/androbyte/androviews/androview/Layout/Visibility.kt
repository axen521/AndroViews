package com.androbyte.androviews.androview.Layout

import android.view.View
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.types.Visibility

fun <T : AndroView> T.visible(): T = visibility(Visibility.Visible)
fun <T : AndroView> T.gone(): T = visibility(Visibility.Gone)
fun <T : AndroView> T.invisible(): T = visibility(Visibility.Invisible)

fun <T : AndroView> T.visibility(visibility: Visibility): T {
    view.visibility = when (visibility) {
        Visibility.Visible -> View.VISIBLE
        Visibility.Gone -> View.GONE
        Visibility.Invisible -> View.INVISIBLE
    }
    return this
}