package com.androbyte.androviews.types.screen

import androidx.constraintlayout.widget.ConstraintLayout
import com.androbyte.androviews.AndroViewGroup

class AndroViewScreen(override val view: ConstraintLayout) : AndroViewGroup(view) {
    var onShow = {}
    var onRemove = {}
    var onShowed = {}
    var onRemoved = {}
}