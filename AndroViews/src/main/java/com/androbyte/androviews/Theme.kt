package com.androbyte.androviews

import android.graphics.Color
import com.androbyte.androviews.androview.setBackground
import com.androbyte.androviews.androview.setBackgroundTint
import com.androbyte.androviews.types.*
import com.androbyte.androviews.types.layout.AndroViewCard
import com.androbyte.androviews.types.layout.AndroViewRoot

class Theme {
    val button = Button()
    val txt = Txt()
    val input = Input()
    val card = Card()
    val root = Root()
    val flexPlayerView = FlexPlayerView()

    data class Button(
        var backgroundColor : Int = Color.BLACK,
        var radius : Float = 70f,
        var strokeWidth : IntegerValue = 3.px(),
        var strokeColor : Int= Color.WHITE,
        var rippleColor:Int = Color.argb(0.3F, 1F, 1F, 1F),
        var textColor:Int = Color.WHITE
    )

    data class Txt(
        var textColor :Int = Color.WHITE,
        var textFont: Int? = null,
        var textSize : FloatValue = 5f.sp(),
        var backgroundColor :Int = Color.TRANSPARENT,
        var bold : Boolean= false,
        var italic: Boolean = false
    )

    data class Input (
        var textColor      : Int = Color.WHITE,
        var hintColor      : Int = Color.DKGRAY,
        var cursorColor    : Int = Color.WHITE,
        var backgroundColor: Int = Color.WHITE
    )

    data class Card (
        var backgroundColor : Int= Color.BLACK,
        var radius : Float= 50f,
        var strokeWidth : IntegerValue = 3.px(),
        var strokeColor : Int= Color.WHITE,
        var contentPadding : IntegerValue = 8.dp()
    )

    data class Root (
        var backgroundColor : Int = Color.BLACK
    )

    data class FlexPlayerView (
        var commonTintColor: Int = Color.WHITE
    )
}
