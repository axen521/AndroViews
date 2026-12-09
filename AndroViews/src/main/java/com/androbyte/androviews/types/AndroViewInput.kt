package com.androbyte.androviews.types

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Path
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import androidx.core.content.ContextCompat
import com.androbyte.androviews.AndroState
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.androview.lifecycleScope
import com.androbyte.androviews.androview.modifyWithState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class AndroViewInput(override val view: EditText) : AndroView(view) {
    fun text(str: String): AndroViewInput {
        view.setText(str)
        return this
    }

    fun text(): String = view.text.toString()

    fun hint(str: String): AndroViewInput {
        view.hint = str
        return this
    }

    fun textColor(color: Int): AndroViewInput {
        view.setTextColor(color)
        return this
    }
    fun cursorColor(color: Int): AndroViewInput {
        val dr = view.textCursorDrawable
        dr?.setTint(color)
        view.textCursorDrawable = dr
        return this
    }

    fun hintColor(color: Int): AndroViewInput {
        view.setHintTextColor(color)
        return this
    }

    fun inputType(type: Int): AndroViewInput {
        view.inputType = type
        return this
    }

    fun onEnterKey(func: () -> Unit) {
        with(view) {
            setOnEditorActionListener { _, actionId, event ->
                if (actionId == EditorInfo.IME_ACTION_DONE ||
                    (event?.keyCode == KeyEvent.KEYCODE_ENTER && event.action == KeyEvent.ACTION_DOWN)
                ) {
                    func()
                    true
                } else {
                    false
                }
            }
        }
    }

    fun onAnyKey(beforeChanged: () -> Unit = {}, afterChanged: () -> Unit = {}, changedTime: (v: EditText) -> Unit) {
        with(view) {
            addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                    beforeChanged()
                }

                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    changedTime(this@with)
                }

                override fun afterTextChanged(s: Editable?) {
                    afterChanged()
                }
            })
        }
    }

    fun shake(): AndroViewInput {
        view.animate()
            .translationXBy(20f)
            .setDuration(50)
            .withEndAction {
                view.animate().translationXBy(-40f).setDuration(50).withEndAction {
                    view.animate().translationX(0f).setDuration(50).start()
                }.start()
            }.start()
        return this
    }

    fun onDelayedAnyKey(
        delayMs: Long = 300L,
        action: (String) -> Unit
    ) {
        var searchJob: Job? = null
        onAnyKey {
            searchJob?.cancel()
            searchJob = lifecycleScope()?.launch {
                delay(delayMs)
                action(text())
            }
        }
    }

    fun bindText(state: AndroState<String>): AndroViewInput {
        var isUpdating = false // İki yönlü tetikleme kilidi (Flag)

        // 1. UI -> State (Kullanıcı klavyeden yazınca State'i güncelle)
        onAnyKey {
            if (!isUpdating) {
                isUpdating = true
                val currentText = view.text.toString()
                if (state.value != currentText) {
                    state.value = currentText
                }
                isUpdating = false
            }
        }

        // 2. State -> UI (State kod tarafından değiştiğinde UI'ı güncelle)
        modifyWithState(state) { newValue ->
            if (!isUpdating && view.text.toString() != newValue) {
                isUpdating = true

                // Mevcut imleç konumunu kaydet
                val selectionStart = view.selectionStart

                view.setText(newValue)

                // İmleç konumunu koru (metin uzunluğunu aşmayacak şekilde)
                val newCursorPos = selectionStart.coerceAtMost(newValue.length)
                if (newCursorPos >= 0) {
                    view.setSelection(newCursorPos)
                }

                isUpdating = false
            }
        }
        return this
    }



}
