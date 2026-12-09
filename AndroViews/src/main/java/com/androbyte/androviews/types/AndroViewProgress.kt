package com.androbyte.androviews.types

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.View
import android.widget.ProgressBar
import com.androbyte.androviews.AndroView

open class AndroViewProgress(override val view: ProgressBar) : AndroView(view) {

    fun setValue(value:Int? = null): AndroViewProgress {
        if (value == null){ progress(0) ; isIndeterminate(true)
        } else { progress(value) ; isIndeterminate(false) }
        return this
    }

    fun isIndeterminate(indeterminate: Boolean): AndroViewProgress {
        view.isIndeterminate = indeterminate
        return this
    }

    fun tint(color: Int,type : ProgressTintType){
        if (type == ProgressTintType.progress) {
            view.progressTintList = ColorStateList.valueOf(color)
        } else {
            view.indeterminateTintList = ColorStateList.valueOf(color)
        }
    }

    fun tint(color: Int){
        view.progressTintList = ColorStateList.valueOf(color)
        view.indeterminateTintList = ColorStateList.valueOf(color)
    }

    fun progress(value: Int): AndroViewProgress {
        view.progress = value
        return this
    }

    fun max(value: Int): AndroViewProgress {
        view.max = value
        return this
    }
}

enum class ProgressTintType{progress,indeterminate}