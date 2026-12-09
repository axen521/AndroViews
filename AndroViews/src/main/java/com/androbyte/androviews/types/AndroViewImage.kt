package com.androbyte.androviews.types

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Bitmap
import android.graphics.drawable.Drawable
import android.widget.ImageView
import com.androbyte.androviews.DpToPx
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.IntegerValue
import com.androbyte.androviews.helpers.ImagePostManager
import kotlin.math.roundToInt
import com.androbyte.androviews.androview.*
import com.androbyte.androviews.androview.Layout.setH
import com.androbyte.androviews.androview.Layout.setW
import com.androbyte.androviews.helpers.IconObject

class AndroViewImage(override val view: ImageView) : AndroView(view) {
    fun asyncImage(path: String, specialResolutionWH: Pair<Int, Int> = Pair(view.width, view.height)) {
        ImagePostManager.list.add(Pair(specialResolutionWH, Pair(this, path)))
    }

    fun LoadAllImages() {
        ImagePostManager.startLoop()
    }

    fun asyncLoad(path: String, specialResolutionWH: Pair<Int, Int> = Pair(view.width, view.height)) {
        ImagePostManager.list.add(Pair(specialResolutionWH, Pair(this, path)))
        ImagePostManager.startLoop()
    }

    fun imageResource(resId: Int): AndroViewImage {
        view.setImageResource(resId)
        return this
    }

    fun imageDrawable(drawable: Drawable?): AndroViewImage {
        view.setImageDrawable(drawable)
        return this
    }

    fun imageBitmap(bitmap: Bitmap): AndroViewImage {
        view.setImageBitmap(bitmap)
        return this
    }

    fun imageIconObject(ic: IconObject) = imageBitmap(ic.loadBitmap(context))

    fun scaleType(scaleType: ImageView.ScaleType): AndroViewImage {
        view.scaleType = scaleType
        return this
    }

    fun tint(color: Int?): AndroViewImage {
        view.imageTintList = if (color == null) null else ColorStateList.valueOf(color)
        return this
    }
}

data class FullRatio(val ratio: Ratio, val ratioFixer: RatioFixer) {
    fun findResolution(context: Context): Resolution = ratioFixer.fix(ratio, context)
}
fun FullRatio(width: Float, height: Float, value: IntegerValue, ratioValue: RatioValueType): FullRatio {
    val ratio = Ratio(width, height)
    val ratioFixer = RatioFixer(value, ratioValue)
    return FullRatio(ratio, ratioFixer)
}

data class RatioFixer(val value: IntegerValue, val ratioValue: RatioValueType) {
    fun fix(ratio: Ratio,context: Context): Resolution {
        val ratioWH = ratio.width / ratio.height
        val valuePx = value.Get(context).getPx()
        return when (ratioValue) {
            RatioValueType.width -> Resolution(valuePx, (valuePx.toFloat() / ratioWH).roundToInt())
            RatioValueType.height -> Resolution((valuePx.toFloat() * ratioWH).roundToInt(), valuePx)
        }
    }
}

data class Ratio(val width: Float, val height: Float){
    fun fixer(fixer:RatioFixer): FullRatio {
        return FullRatio(this,fixer)
    }
    fun fixer(value: IntegerValue,ratioValue: RatioValueType) = fixer(RatioFixer(value,ratioValue))
}
enum class RatioValueType { width, height }
data class Resolution(val widthPx: Int, val heightPx: Int)

enum class Ratios(val value: Float){
    Landscape_16_9(16f/9f),
    Portait_9_16(9f/16f),
    Square(1f)
}

fun rt(width: Float,height: Float) = Ratio(width,height)
fun rt(widtheight:Float) = rt(widtheight,1f)
fun rt(ratios: Ratios) = rt(ratios.value)
