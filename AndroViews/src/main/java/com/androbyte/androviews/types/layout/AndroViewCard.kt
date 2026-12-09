package com.androbyte.androviews.types.layout

import android.content.Context
import android.graphics.Color
import com.androbyte.androviews.AndroViewGroup
import com.androbyte.androviews.IntegerValue
import com.androbyte.androviews.px
import com.androbyte.androviews.types.ConstraintsHorizontal
import com.google.android.material.card.MaterialCardView

class AndroViewCard(override val view: MaterialCardView) : AndroViewGroup(view) {
    fun setBackgroundStyle(
        color: Int = Color.BLACK,
        radius: Float = 50F,
        strokeWidth: IntegerValue = 3.px(),
        strokeColor: Int = Color.WHITE
    ): AndroViewCard {
        view.setCardBackgroundColor(color)
        view.radius = radius
        view.strokeWidth = strokeWidth.Get(context).getPx()
        view.strokeColor = strokeColor
        return this
    }

    fun stroke(strokeW: IntegerValue, strokeC: Int = Color.WHITE): AndroViewCard {
        view.strokeWidth = strokeW.Get(context).getPx()
        view.strokeColor = strokeC
        return this
    }
    fun strokeColor(color: Int): AndroViewCard {
        view.strokeColor = color
        return this
    }

    fun cardBackgroundColor(color: Int): AndroViewCard {
        view.setCardBackgroundColor(color)
        return this
    }

    fun radius(radius: Float): AndroViewCard {
        view.radius = radius
        return this
    }

    fun cardElevation(elevation: Float): AndroViewCard {
        view.cardElevation = elevation
        return this
    }

    fun contentPadding(all: IntegerValue) = contentPadding(all,all,all,all)
    fun contentPadding(horizontal: IntegerValue,vertical: IntegerValue) = contentPadding(horizontal,vertical,horizontal,vertical)
    fun contentPadding(left: IntegerValue,top: IntegerValue,right: IntegerValue,bottom: IntegerValue): AndroViewCard {
        view.setContentPadding(left.px(context),top.px(context),right.px(context),bottom.px(context))
        return this
    }
}