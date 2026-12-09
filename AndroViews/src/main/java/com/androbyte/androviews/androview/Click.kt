package com.androbyte.androviews.androview

import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.RippleDrawable
import com.androbyte.androviews.AndroView

import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.roundToLong

// --- Clicks Methods ---
fun <T : AndroView> T.onClick(click: () -> Unit): AndroView {
    view.setOnClickListener { click() }
    return this
}

fun <T : AndroView> T.onLongClick(click: () -> Boolean): AndroView {
    view.setOnLongClickListener { click() }
    return this
}

fun <T : AndroView> T.setDoubleClick(
    doubleClick: () -> Unit,
    clickTime: Long = 300L,
    onClick: (() -> Unit)? = null,
): AndroView {
    var time = 0L
    var clickJob: Job? = null
    view.setOnClickListener {
        val now = System.currentTimeMillis()
        if (time == 0L) {
            time = now
            if (onClick != null) {
                clickJob = lifecycleScope()?.launch { delay(clickTime); onClick() }
            }
        } else {
            val delta = now - time
            if (delta <= clickTime) {
                clickJob?.cancel()
                doubleClick()
                time = 0L
            } else {
                time = now
                if (onClick != null) {
                    clickJob = lifecycleScope()?.launch { delay(clickTime); onClick() }
                }
            }
        }
    }
    return this
}

// Herhangi bir View'a tıklama dalgalanması (Ripple Effect) ekleme
fun <T : AndroView> T.rippleClick(
    rippleColor: Int = Color.argb(0.2f, 1f, 1f, 1f),
    onClick: () -> Unit
): T {
    val currentBg = view.background
    val ripple = RippleDrawable(ColorStateList.valueOf(rippleColor), currentBg, null)
    view.background = ripple
    view.setOnClickListener { onClick() }
    return this
}

fun <T : AndroView> T.animatedOnClick(clickAnimation: ClickAnimation = ClickAnimation(), onClick: () -> Unit): T {
    view.setOnClickListener {
        val anim = view.animate()
            if (clickAnimation.animationType == AnimationType.ScaleIn || clickAnimation.animationType == AnimationType.ScaleOut){
                anim
                    .scaleX(1f+clickAnimation.volume())
                    .scaleY(1f+clickAnimation.volume())
            }
                anim.setDuration(clickAnimation.duration())
            .withEndAction {
                view.animate().scaleX(1f).scaleY(1f).setDuration(clickAnimation.duration()).start()
                onClick()
            }.start()
    }
    return this
}
data class ClickAnimation(val animationType: AnimationType = AnimationType.ScaleIn, val volumeScale: Float = 1f, val durationScale:Float = 1f){
    fun volume() = animationType.volume * volumeScale
    fun duration() = (animationType.duration * durationScale).roundToLong()
}
enum class AnimationType(val volume: Float,val duration: Long) {
    ScaleIn(-0.05f,80L),
    ScaleOut(0.05f,80L)
}