package com.androbyte.androviews.types.layout

import android.widget.LinearLayout
import com.androbyte.androviews.AndroViewGroup

class AndroViewRow(override val view: LinearLayout) : AndroViewGroup(view) {
    fun gravity(gravity: Int): AndroViewRow {
        view.gravity = gravity
        return this
    }

    fun horizontalGravity(gravity: Int): AndroViewRow {
        view.setHorizontalGravity(gravity)
        return this
    }

    fun verticalGravity(gravity: Int): AndroViewRow {
        view.setVerticalGravity(gravity)
        return this
    }

    fun weightSum(weightSum: Float): AndroViewRow {
        view.weightSum = weightSum
        return this
    }

    fun isBaselineAligned(aligned: Boolean): AndroViewRow {
        view.isBaselineAligned = aligned
        return this
    }
}