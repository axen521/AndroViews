package com.androbyte.androviews.androview

import android.view.View
import android.view.ViewPropertyAnimator
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.FloatValue
import kotlin.math.roundToInt
import kotlin.math.roundToLong

fun <T : AndroView> T.animateV( viewAnimate : ViewPropertyAnimator.()->Unit){ view.animate().viewAnimate() }

fun <T : AndroView> T.animate( animator : AndroViewAnimator.()->Unit ) = AndroViewAnimator(view.animate(),view).animator()

class AndroViewAnimator(val animator:ViewPropertyAnimator,val view: View){
    fun translation(x: FloatValue?=null, y: FloatValue?=null, z: FloatValue?=null, logic: Logic = Logic.Update): AndroViewAnimator {
        fun setTranslations(x:Float,y:Float,z: Float){ animator.translationX(x);animator.translationY(y);animator.translationZ(z)}
        class T(val x: Float?, val y:Float?, val z:Float?)
        val tTyped = T(
            x?.Get(view.context)?.getPx(),
            y?.Get(view.context)?.getPx(),
            z?.Get(view.context)?.getPx()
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
    fun rotation(x: Float? = null,y: Float?=null,z: Float?=null, type: RotationType = RotationType.Until0and360, logic: Logic = Logic.Update) = rotation(Rotation(x,y,z),type,logic)
    fun rotation(r : Rotation, type: RotationType = RotationType.Until0and360, logic: Logic = Logic.Update): AndroViewAnimator {
        fun setRotations(x:Float,y:Float,z: Float){ animator.rotationX(x);animator.rotationY(y);animator.rotation(z) }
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
    fun alpha(value: Float,logic: Logic = Logic.Set): AndroViewAnimator {
        when (logic) {
            Logic.Update -> animator.alpha(value)
            Logic.Set    -> animator.alpha(value)
            Logic.Add    -> animator.alpha(value)
            Logic.Remove -> animator.alpha(value)
        }
        return this
    }
    fun scale(all : Float? = null,logic: Logic = Logic.Update) = scale(all,all,logic)
    fun scale(x: Float?=null,y: Float?=null,logic: Logic = Logic.Update) = scale(Scale(x,y),logic)
    fun scale(scale: Scale,logic:Logic = Logic.Update): AndroViewAnimator {
        when(logic){
            Logic.Update -> {
                if (scale.x != null) animator.scaleX(scale.x)
                if (scale.y != null) animator.scaleY(scale.y)
            }
            Logic.Set -> {
                if (scale.x != null) animator.scaleX(scale.x) else animator.scaleX(0F)
                if (scale.y != null) animator.scaleY(scale.y) else animator.scaleY(0F)
            }
            Logic.Add -> {
                if (scale.x != null) animator.scaleX(view.scaleX + scale.x)
                if (scale.y != null) animator.scaleY(view.scaleY + scale.y)
            }
            Logic.Remove -> {
                if (scale.x != null) animator.scaleX(view.scaleX - scale.x)
                if (scale.y != null) animator.scaleY(view.scaleY - scale.y)
            }
        }
        return this
    }

    fun withEnd(onEnd:()->Unit){
        animator.withEndAction { onEnd() }
    }
    fun setDuration(timeMillis:Long): AndroViewAnimator { animator.setDuration(timeMillis) ; return this}
    fun setDuraitonBySpeed(speed: Float): AndroViewAnimator { animator.setDuration((animator.duration / speed).roundToLong()) ; return this }
    fun start(){ animator.start() }
    fun cancel(){ animator.cancel() }
}