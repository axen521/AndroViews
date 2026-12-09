package com.androbyte.flexplayer.extensions

import android.annotation.SuppressLint
import android.view.GestureDetector
import android.view.MotionEvent
import androidx.media3.ui.PlayerView
import com.androbyte.flexplayer.FlexPlayer
import java.util.Locale
import java.util.concurrent.TimeUnit

// ==========================================
// 1. FORMATTED DURATIONS (FORMATLI SÜRELER)
// ==========================================

/**
 * Milisaniyeyi "MM:SS" veya "HH:MM:SS" formatında metne dönüştürür.
 */
fun Long.toFormattedTime(): String {
    if (this <= 0L) return "00:00"
    val totalSeconds = TimeUnit.MILLISECONDS.toSeconds(this)
    val seconds = totalSeconds % 60
    val minutes = (totalSeconds / 60) % 60
    val hours = totalSeconds / 3600

    return if (hours > 0) {
        String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds)
    } else {
        String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)
    }
}

/** FlexPlayer mevcut konumu formatlı string (ör. "01:23") */
val FlexPlayer.currentPositionFormatted: String
    get() = currentPosition.toFormattedTime()

/** FlexPlayer toplam süresi formatlı string (ör. "04:15") */
val FlexPlayer.durationFormatted: String
    get() = duration.coerceAtLeast(0L).toFormattedTime()

/** FlexPlayer kalan süre formatlı string (ör. "02:52") */
val FlexPlayer.remainingTimeFormatted: String
    get() = (duration - currentPosition).coerceAtLeast(0L).toFormattedTime()

/** FlexPlayer ilerleme metni (ör. "01:23 / 04:15") */
fun FlexPlayer.getProgressFormattedText(): String {
    return "$currentPositionFormatted / $durationFormatted"
}


// ==========================================
// 2. LONG PRESS 2X SPEED UP (BASILI TUTUNCA 2X HIZLANMA)
// ==========================================

/**
 * PlayerView'e basılı tutulduğunda oynatma hızını geçici olarak 2x yapar.
 * Bırakıldığında eski hıza geri döner.
 */
@SuppressLint("ClickableViewAccessibility")
fun PlayerView.setupLongPressSpeedUp(
    speedUpFactor: Float = 2.0f,
    onSpeedUpStateChanged: ((isSpeedingUp: Boolean) -> Unit)? = null
) {
    var originalSpeed = 1.0f
    var isSpeedingUp = false

    val gestureDetector = GestureDetector(context, object : GestureDetector.SimpleOnGestureListener() {
        override fun onLongPress(e: MotionEvent) {
            val player = player ?: return
            if (!isSpeedingUp) {
                isSpeedingUp = true
                originalSpeed = player.playbackParameters.speed
                player.setPlaybackSpeed(speedUpFactor)
                onSpeedUpStateChanged?.invoke(true)
            }
        }
    })

    setOnTouchListener { _, event ->
        gestureDetector.onTouchEvent(event)
        if (event.action == MotionEvent.ACTION_UP || event.action == MotionEvent.ACTION_CANCEL) {
            if (isSpeedingUp) {
                isSpeedingUp = false
                player?.setPlaybackSpeed(originalSpeed)
                onSpeedUpStateChanged?.invoke(false)
            }
        }
        false
    }
}


// ==========================================
// 3. DOUBLE TAP LEFT / RIGHT SEEK (SAĞ/SOL ÇİFT TIKLAMA İLE İLERİ/GERİ)
// ==========================================

/**
 * PlayerView'in sol yarısına çift tıklandığında geri,
 * sağ yarısına çift tıklandığında ileri sarar.
 */
@SuppressLint("ClickableViewAccessibility")
fun PlayerView.setupDoubleTapSeek(
    seekMs: Long = 10_000L,
    onSeek: ((isForward: Boolean, newPositionMs: Long) -> Unit)? = null
) {
    val gestureDetector = GestureDetector(context, object : GestureDetector.SimpleOnGestureListener() {
        override fun onDoubleTap(e: MotionEvent): Boolean {
            val player = player ?: return false
            if (player !is FlexPlayer) return false
            val viewWidth = width
            if (viewWidth <= 0) return false

            val touchX = e.x
            val isRightSide = touchX > viewWidth / 2f

            if (isRightSide) {
                player.seekForward(seekMs)
                onSeek?.invoke(true, player.currentPosition)
            } else {
                player.seekBackward(seekMs)
                onSeek?.invoke(false, player.currentPosition)
            }
            return true
        }
    })

    setOnTouchListener { _, event ->
        gestureDetector.onTouchEvent(event)
        false
    }
}


// ==========================================
// 4. COMBINED PLAYERVIEW GESTURES (HEPSİ BİR ARADA)
// ==========================================

/**
 * PlayerView üzerinde hem basılı tutunca 2x hızlanmayı hem de
 * sağ/sol çift tıklama ile ileri/geri sarmayı tek noktada bağlar.
 */
@SuppressLint("ClickableViewAccessibility")
fun PlayerView.setupPlayerGestures(
    speedUpFactor: Float = 2.0f,
    seekMs: Long = 10_000L,
    onSpeedUpStateChanged: ((isSpeedingUp: Boolean) -> Unit)? = null,
    onSeek: ((isForward: Boolean, newPositionMs: Long) -> Unit)? = null
) {
    var originalSpeed = 1.0f
    var isSpeedingUp = false

    val gestureDetector = GestureDetector(context, object : GestureDetector.SimpleOnGestureListener() {
        override fun onLongPress(e: MotionEvent) {
            val player = player ?: return
            if (!isSpeedingUp) {
                isSpeedingUp = true
                originalSpeed = player.playbackParameters.speed
                player.setPlaybackSpeed(speedUpFactor)
                onSpeedUpStateChanged?.invoke(true)
            }
        }

        override fun onDoubleTap(e: MotionEvent): Boolean {
            val player = player ?: return false
            if (player !is FlexPlayer) return false

            val viewWidth = width
            if (viewWidth <= 0) return false

            val touchX = e.x
            val isRightSide = touchX > viewWidth / 2f

            if (isRightSide) {
                player.seekForward(seekMs)
                onSeek?.invoke(true, player.currentPosition)
            } else {
                player.seekBackward(seekMs)
                onSeek?.invoke(false, player.currentPosition)
            }
            return true
        }
    })

    setOnTouchListener { _, event ->
        gestureDetector.onTouchEvent(event)
        if (event.action == MotionEvent.ACTION_UP || event.action == MotionEvent.ACTION_CANCEL) {
            if (isSpeedingUp) {
                isSpeedingUp = false
                player?.setPlaybackSpeed(originalSpeed)
                onSpeedUpStateChanged?.invoke(false)
            }
        }
        false
    }
}
