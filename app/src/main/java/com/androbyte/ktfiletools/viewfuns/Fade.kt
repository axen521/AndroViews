package com.androbyte.ktfiletools.viewfuns

import android.view.View

fun View.fade(show: Boolean, duration: Long = 300, onEnd:()->Unit = {}) {
    animate().cancel()

    if (show) {
        alpha = 0f
        visibility = View.VISIBLE

        animate()
            .alpha(1f)
            .setDuration(duration)
            .withEndAction { onEnd() }
            .start()
    } else {
        animate()
            .alpha(0f)
            .setDuration(duration)
            .withEndAction {
                visibility = View.GONE
                onEnd()
            }
            .start()
    }
}

fun View.fadeOnlyAlpha(show: Boolean, duration: Long = 300) {
    if (show) {
        alpha = 0f
        animate()
            .alpha(1f)
            .setDuration(duration)
    } else {
        alpha = 1f
        animate()
            .alpha(0f)
            .setDuration(duration)
    }
}
