package com.androbyte.androviews.types.layout

import android.widget.LinearLayout
import com.androbyte.androviews.AndroViewGroup

class AndroViewColumn(override val view: LinearLayout) : AndroViewGroup(view) {
    fun gravity(gravity: Int): AndroViewColumn {
        view.gravity = gravity
        return this
    }

    fun horizontalGravity(gravity: Int): AndroViewColumn {
        view.setHorizontalGravity(gravity)
        return this
    }

    fun verticalGravity(gravity: Int): AndroViewColumn {
        view.setVerticalGravity(gravity)
        return this
    }

    fun weightSum(weightSum: Float): AndroViewColumn {
        view.weightSum = weightSum
        return this
    }

    fun isBaselineAligned(aligned: Boolean): AndroViewColumn {
        view.isBaselineAligned = aligned
        return this
    }
}