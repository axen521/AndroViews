package com.androbyte.androviews.types

import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.widget.Button
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.IntegerValue
import com.androbyte.androviews.Theme
import com.androbyte.androviews.dp
import com.androbyte.androviews.px
import com.androbyte.flexplayer.FlexPlayer

class AndroViewButton(override val view: Button) : AndroView(view) {
    fun text(str: String): AndroViewButton {
        view.text = str
        return this
    }

    fun textColor(color: Int): AndroViewButton {
        view.setTextColor(color)
        return this
    }

    fun setBackgroundStyleFor(theme: Theme): AndroViewButton {
        val themeB = theme.button
        return setBackgroundStyle(themeB.backgroundColor,themeB.radius,themeB.strokeWidth,themeB.strokeColor,themeB.rippleColor)
    }

    fun setBackgroundStyle(
        color: Int = Color.BLACK,
        radius: Float = 70f,
        strokeWidth: IntegerValue = 3.px(),
        strokeColor: Int = Color.WHITE,
        rippleColor: Int = Color.argb(0.3F, 1F, 1F, 1F)
    ): AndroViewButton {
        val drawable = GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius
            setStroke(strokeWidth.Get(context).getPx(), ColorStateList.valueOf(strokeColor))
        }
        val rippleDrawable = RippleDrawable(
            ColorStateList.valueOf(rippleColor),
            drawable,
            null
        )
        view.background = rippleDrawable
        return this
    }
}
