package com.androbyte.androviews.types

import androidx.appcompat.widget.SwitchCompat
import com.androbyte.androviews.AndroView

class AndroViewSwitch(override val view: SwitchCompat) : AndroView(view) {
    fun text(str: String): AndroViewSwitch {
        view.text = str
        return this
    }

    fun isChecked(checked: Boolean): AndroViewSwitch {
        view.isChecked = checked
        return this
    }

    fun onCheckedChange(listener: (Boolean) -> Unit): AndroViewSwitch {
        view.setOnCheckedChangeListener { _, isChecked -> listener(isChecked) }
        return this
    }
}
