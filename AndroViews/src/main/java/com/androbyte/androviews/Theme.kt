package com.androbyte.androviews

import android.graphics.Color
import androidx.core.graphics.toColorInt

class Theme {
    val button = Button()
    val txt = Txt()
    val input = Input()
    val card = Card()
    val root = Root()
    val flexPlayerView = FlexPlayerView()
    val toast = Toast()
    val shimmer = Shimmer()
    val badge = Badge()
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

    data class Toast(
        var backgroundColor: Int = Color.BLACK,
        var textColor: Int = Color.WHITE,
        var radius: Float = 36f
    )

    data class Shimmer(
        var backgroundColor: Int = Color.BLACK,
        var viewBackgroundColor: Int = "#3f3f3f".toColorInt(),
        var slidingHighlightColor: Int = Color.argb(0.85f, 1f, 1f, 1f)
    )

    data class Badge(
        var backgroundColor: Int = Color.RED,
        var textColor: Int = Color.WHITE
    )
    companion object {
        fun dark() = Theme().apply {
            root.backgroundColor = Color.parseColor("#121212")
            card.backgroundColor = Color.parseColor("#1E1E1E")
            txt.textColor = Color.WHITE
            button.backgroundColor = Color.parseColor("#BB86FC")
            button.textColor = Color.BLACK
        }
        fun light() = Theme().apply {
            root.backgroundColor = Color.parseColor("#FAFAFA")
            card.backgroundColor = Color.WHITE
            txt.textColor = Color.parseColor("#212121")
            button.backgroundColor = Color.parseColor("#6200EE")
            button.textColor = Color.WHITE
        }
    }
}
