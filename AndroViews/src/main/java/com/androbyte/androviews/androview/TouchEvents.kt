package com.androbyte.androviews.androview

import android.annotation.SuppressLint
import android.view.GestureDetector
import android.view.MotionEvent
import com.androbyte.androviews.AndroView

@SuppressLint("ClickableViewAccessibility")
fun AndroView.onSwipe(
    onUp: () -> Unit = {},
    onDown: () -> Unit = {},
    onLeft: () -> Unit = {},
    onRight: () -> Unit = {},
    treshold: Int = 100,
    velocity: Int = 100
) {
    val detector = GestureDetector(context, object : GestureDetector.SimpleOnGestureListener() {
            private val THRESHOLD = treshold
            private val VELOCITY = velocity
            override fun onFling(e1: MotionEvent?, e2: MotionEvent, vX: Float, vY: Float): Boolean {
                if (e1 == null) return false
                val dY = e2.y - e1.y
                val dX = e2.x - e1.x
                if (Math.abs(dY) > Math.abs(dX)) {
                    if (Math.abs(dY) > THRESHOLD && Math.abs(vY) > VELOCITY) {
                        if (dY < 0) onUp() else onDown()
                        return true
                    }
                } else if (Math.abs(dX) > THRESHOLD && Math.abs(vX) > VELOCITY) {
                    if (dX < 0) onLeft() else onRight()
                    return true
                }
                return false
            }
        })
    view.setOnTouchListener { _, event -> detector.onTouchEvent(event) }
}