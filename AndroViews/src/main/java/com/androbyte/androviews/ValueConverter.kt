package com.androbyte.androviews

import android.content.Context
import android.util.DisplayMetrics
import android.view.View
import com.androbyte.androviews.types.FloatType
import com.androbyte.androviews.types.IntType
import kotlin.math.roundToInt

//Geliştiricinin hesaplamaları kendisi yapmasında yardımcı olacak eleman
class ValueConverter(context: Context){
    var displayMetrics :DisplayMetrics? = null
    init {
        displayMetrics = context.resources.displayMetrics
    }
    fun dpToPx(int:Int) = int.DpToPx()
    fun pxToDp(int:Int) = int.PxToDp()

    fun dpToPx(float:Float) = float.DpToPx()
    fun pxToDp(float:Float) = float.PxToDp()

    fun spToPx(float:Float) = float.SpToPx()
    fun pxToSp(float:Float) = float.PxToSp()

    private fun Int.DpToPx(): Int { return (this * displayMetrics!!.density).roundToInt() }
    private fun Int.PxToDp(): Int { return (this.toFloat() / displayMetrics!!.density).roundToInt() }

    private fun Float.DpToPx(): Float { return (this * displayMetrics!!.density) }
    private fun Float.PxToDp(): Float { return (this / displayMetrics!!.density) }

    private fun Float.SpToPx(): Float { return this * displayMetrics!!.scaledDensity }
    private fun Float.PxToSp(): Float { return this / displayMetrics!!.scaledDensity }

}

// getConverter
fun View.getValueConverter() = ValueConverter(context)
fun Context.getValueConverter() = ValueConverter(this)
fun AndroView.getValueConverter() = ValueConverter(view.context)
fun AndroViewScope.getValueConverter() = ValueConverter(context)

// Direkt dönüşümler için
fun Int.DpToPx(context: Context): Int { return (this * context.resources.displayMetrics.density).roundToInt() }
fun Int.PxToDp(context: Context): Int { return (this.toFloat() / context.resources.displayMetrics.density).roundToInt() }

fun Float.DpToPx(context: Context): Float { return (this * context.resources.displayMetrics.density) }
fun Float.PxToDp(context: Context): Float { return (this / context.resources.displayMetrics.density) }

fun Float.SpToPx(context: Context): Float { return this * context.resources.displayMetrics.scaledDensity }
fun Float.PxToSp(context: Context): Float { return this / context.resources.displayMetrics.scaledDensity }

// Genelde Projenin kendisi veya geliştiricinin sınıflar arası değer paylaşımı yapması için oluşturuldu, genelde constucter elemanı olarak kullanılır
@ConsistentCopyVisibility
data class IntegerValue internal constructor(val value:Int, private val type: IntType){
    inner class Get(context: Context){
        val valueConverter = ValueConverter(context)
        fun getPx() = with(valueConverter) { when (type) {IntType.Dp -> dpToPx(value)else -> value } }
        fun getDp() = with(valueConverter) { when (type) {IntType.Px -> pxToDp(value) else -> value } }
    }
    fun px(context: Context) = this.Get(context).getPx()
    fun dp(context: Context) = this.Get(context).getDp()
}
@ConsistentCopyVisibility
data class FloatValue internal constructor(val value:Float, private val type: FloatType){
    inner class Get(context: Context){
        val valueConverter = ValueConverter(context)
        fun getPx() = with(valueConverter) {
            when (type) {FloatType.Sp -> spToPx(value);FloatType.Dp -> dpToPx(value)else -> value }
        }
        fun getSp() = with(valueConverter) {
            when (type){FloatType.Sp -> value;FloatType.Dp -> pxToSp(dpToPx(value))else -> pxToSp(value) }
        }
        fun getDp() = with(valueConverter) {
            when (type){FloatType.Dp -> value;FloatType.Sp -> pxToDp(spToPx(value))else -> pxToDp(value) }
        }
    }
    fun px(context: Context) = this.Get(context).getPx()
    fun dp(context: Context) = this.Get(context).getDp()
    fun sp(context: Context) = this.Get(context).getSp()
}

//Kolaylık amaçlı extentionlar
fun Int.dp() = IntegerValue(this,IntType.Dp)
fun Int.px() = IntegerValue(this,IntType.Px)

fun Float.dp() = FloatValue(this,FloatType.Dp)
fun Float.px() = FloatValue(this,FloatType.Px)
fun Float.sp() = FloatValue(this,FloatType.Sp)