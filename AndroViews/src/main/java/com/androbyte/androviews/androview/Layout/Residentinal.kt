package com.androbyte.androviews.androview.Layout

import android.widget.LinearLayout
import androidx.core.view.updateLayoutParams
import com.androbyte.androviews.AndroView

fun <T : AndroView> T.weight(weight: Float): T {
    ensureLayoutParams()
    view.updateLayoutParams<LinearLayout.LayoutParams> {
        this.weight = weight
    }
    return this
}

fun <T : AndroView> T.zIndex(elevation: Float): T = elevation(elevation)

fun <T : AndroView> T.elevation(elevation: Float): T {
    view.elevation = elevation
    return this
}