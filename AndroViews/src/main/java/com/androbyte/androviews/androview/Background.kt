package com.androbyte.androviews.androview

import android.annotation.SuppressLint
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.FloatValue
import com.androbyte.androviews.IntegerValue
import com.androbyte.androviews.dp
import com.androbyte.androviews.px
import com.androbyte.androviews.types.FloatType

// --- Background Methods ---
fun <T : AndroView> T.setBackgroundTint(color: Int): T {
    view.backgroundTintList = ColorStateList.valueOf(color)
    return this
}

fun <T : AndroView> T.setBackground(color: Int): T {
    view.setBackgroundColor(color)
    return this
}

fun <T : AndroView> T.setBackground(drawable: Drawable): T {
    view.background = drawable
    return this
}

@SuppressLint("UseCompatLoadingForDrawables")
fun <T : AndroView> T.setBackgroundRes(resid:Int): T {
    view.background = context.resources.getDrawable(resid,null)
    return this
}

// Herhangi bir View'a hızlıca yuvarlatılmış köşe ve kenarlık verme
fun <T : AndroView> T.roundedCorners(
    radius: FloatValue = 16f.dp(),
    backgroundColor: Int = Color.TRANSPARENT,
    strokeWidth: IntegerValue = 0.px(),
    strokeColor: Int = Color.TRANSPARENT
): T {
    val drawable = GradientDrawable().apply {
        setColor(backgroundColor)
        cornerRadius = radius.Get(view.context).getPx()
        if (strokeWidth.value > 0) {
            setStroke(strokeWidth.Get(view.context).getPx(), strokeColor)
        }
    }
    view.background = drawable
    return this
}
