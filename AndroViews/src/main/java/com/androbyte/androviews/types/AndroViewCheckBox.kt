package com.androbyte.androviews.types

import android.widget.CheckBox
import com.androbyte.androviews.AndroState
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.androview.modifyWithState

class AndroViewCheckBox(override val view: CheckBox) : AndroView(view) {
    fun text(str: String): AndroViewCheckBox {
        view.text = str
        return this
    }

    fun isChecked(checked: Boolean): AndroViewCheckBox {
        view.isChecked = checked
        return this
    }

    fun isChecked() = view.isChecked

    fun onCheckedChange(listener: (Boolean) -> Unit): AndroViewCheckBox {
        view.setOnCheckedChangeListener { _, isChecked -> listener(isChecked) }
        return this
    }

    fun bindChecked(androState: AndroState<Boolean>): AndroViewCheckBox {
        var isUpdating = false
        onCheckedChange {
            if (!isUpdating){
                isUpdating = true
                if (androState.value != it){ androState.value = it }
                isUpdating = false
            }
        }
        modifyWithState(androState){ boolean ->
            if (!isUpdating && boolean != isChecked()) {
                isUpdating = true
                isChecked(boolean)
                isUpdating = false
            }
        }
        return this
    }
}
