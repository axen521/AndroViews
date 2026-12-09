package com.androbyte.androviews.types

import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.ScrollView
import com.androbyte.androviews.AndroViewGroup

class AndroViewScroll(override val view: FrameLayout) : AndroViewGroup(view) {
    fun isFillViewport(fill: Boolean): AndroViewScroll {
        when (val v = view) {
            is ScrollView -> v.isFillViewport = fill
            is HorizontalScrollView -> v.isFillViewport = fill
        }
        return this
    }

    fun isSmoothScrollingEnabled(enabled: Boolean): AndroViewScroll {
        when (val v = view) {
            is ScrollView -> v.isSmoothScrollingEnabled = enabled
            is HorizontalScrollView -> v.isSmoothScrollingEnabled = enabled
        }
        return this
    }

    fun smoothScrollTo(x: Int, y: Int): AndroViewScroll {
        when (val v = view) {
            is ScrollView -> v.smoothScrollTo(x, y)
            is HorizontalScrollView -> v.smoothScrollTo(x, y)
        }
        return this
    }

    fun scrollTo(x: Int, y: Int): AndroViewScroll {
        view.scrollTo(x, y)
        return this
    }
}
