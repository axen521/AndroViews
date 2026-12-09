package com.androbyte.androviews.androview

import com.androbyte.androviews.AndroView
import com.androbyte.androviews.FloatValue

fun <T : AndroView> T.rotation(x: Float? = null,y: Float?=null,z: Float?=null, type: RotationType = RotationType.Until0and360, logic: Logic = Logic.Update) = rotation(Rotation(x,y,z),type,logic)
fun <T : AndroView> T.rotation(r : Rotation, type: RotationType = RotationType.Until0and360, logic: Logic = Logic.Update): T {
    fun setRotations(x:Float,y:Float,z: Float){ view.rotationX = x;view.rotationY = y;view.rotation = z }
    val rTyped = when(type){
        RotationType.Until0and360 -> {
            Rotation(
                r.x,
                r.y,
                r.z
            )
        }
        RotationType.Until0and100 -> {
            Rotation(
                if (r.x !=null) r.x/100F*360F else r.x,
                if (r.y !=null) r.y/100F*360F else r.y,
                if (r.z !=null) r.z/100F*360F else r.z
            )
        }
        RotationType.Until0and1 -> {
            Rotation(
                if (r.x !=null) r.x*360F else r.x,
                if (r.y !=null) r.y*360F else r.y,
                if (r.z !=null) r.z*360F else r.z
            )
        }
    }
    when(logic){
        Logic.Update -> {
            val x = rTyped.x ?: view.rotationX
            val y = rTyped.y ?: view.rotationY
            val z = rTyped.z ?: view.rotation
            setRotations(x,y,z)
        }
        Logic.Set -> {
            val x = rTyped.x ?: 0F
            val y = rTyped.y ?: 0F
            val z = rTyped.z ?: 0F
            setRotations(x,y,z)
        }
        Logic.Add -> {
            val x = (rTyped.x ?: 0F) + view.rotationX
            val y = (rTyped.y ?: 0F) + view.rotationY
            val z = (rTyped.z ?: 0F) + view.rotation
            setRotations(x,y,z)
        }
        Logic.Remove -> {
            val x = view.rotationX - (rTyped.x ?: 0F)
            val y = view.rotationY - (rTyped.y ?: 0F)
            val z = view.rotation  - (rTyped.z ?: 0F)
            setRotations(x,y,z)
        }
    }
    return this
}
enum class Logic{Update,Set,Add,Remove}
data class Rotation(val x: Float? = null,val y: Float? = null,val z:Float? = null) // yüzde olarak 0f-1f arası
enum class RotationType{Until0and360,Until0and100,Until0and1}
fun <T: AndroView> T.getRotationX() = view.rotationX
fun <T: AndroView> T.getRotationY() = view.rotationY
fun <T: AndroView> T.getRotationZ() = view.rotation

fun <T : AndroView> T.translation(x: FloatValue?=null, y: FloatValue?=null, z: FloatValue?=null, logic: Logic = Logic.Update): T {
    fun setTranslations(x:Float,y:Float,z: Float){ view.translationX = x;view.translationY = y;view.translationZ = z }
    class T(val x: Float?, val y: Float?, val z: Float?)
    val tTyped = T(
        x?.Get(context)?.getPx(),
        y?.Get(context)?.getPx(),
        z?.Get(context)?.getPx()
    )


    when(logic){
        Logic.Update -> {
            val x = tTyped.x ?: view.translationX
            val y = tTyped.y ?: view.translationY
            val z = tTyped.z ?: view.translationZ
            setTranslations(x,y,z)
        }
        Logic.Set -> {
            val x = tTyped.x ?: 0F
            val y = tTyped.y ?: 0F
            val z = tTyped.z ?: 0F
            setTranslations(x,y,z)
        }
        Logic.Add -> {
            val x = (tTyped.x ?: 0F) + view.translationX
            val y = (tTyped.y ?: 0F) + view.translationY
            val z = (tTyped.z ?: 0F) + view.translationZ
            setTranslations(x,y,z)
        }
        Logic.Remove -> {
            val x = view.translationX - (tTyped.x ?: 0F)
            val y = view.translationY - (tTyped.y ?: 0F)
            val z = view.translationZ - (tTyped.z ?: 0F)
            setTranslations(x,y,z)
        }
    }
    return this
}

fun <T: AndroView> T.getTranslationX() = view.translationX
fun <T: AndroView> T.getTranslationY() = view.translationY
fun <T: AndroView> T.getTranslationZ() = view.translationZ

fun <T: AndroView> T.scale(all: Float? = null, logic: Logic = Logic.Update) = scale(all,all,logic)
fun <T: AndroView> T.scale(x: Float?=null,y: Float?=null,logic: Logic = Logic.Update) = scale(Scale(x,y),logic)
fun <T: AndroView> T.scale(scale: Scale,logic:Logic = Logic.Update): T {
    when(logic){
        Logic.Update -> {
            if (scale.x != null) view.scaleX = scale.x
            if (scale.y != null) view.scaleY = scale.y
        }
        Logic.Set -> {
            if (scale.x != null) view.scaleX = scale.x else view.scaleX = 0F
            if (scale.y != null) view.scaleY = scale.y else view.scaleY = 0F
        }
        Logic.Add -> {
            if (scale.x != null) view.scaleX += scale.x
            if (scale.y != null) view.scaleY += scale.y
        }
        Logic.Remove -> {
            if (scale.x != null) view.scaleX -= scale.x
            if (scale.y != null) view.scaleY -= scale.y
        }
    }
    return this
}
data class Scale(val x:Float? = null,val y: Float? = null)
fun <T: AndroView> T.getScaleX() = view.scaleX
fun <T: AndroView> T.getScaleY() = view.scaleY

fun <T: AndroView> T.alpha(value: Float,logic: Logic = Logic.Set): T {
    when (logic) {
        Logic.Update -> view.alpha = value
        Logic.Set    -> view.alpha = value
        Logic.Add    -> view.alpha = value
        Logic.Remove -> view.alpha = value
    }
    return this
}
fun <T: AndroView> T.getAlpha() = view.alpha