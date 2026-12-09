package com.androbyte.androviews.templates

import android.text.InputType
import android.view.Gravity
import android.view.View
import android.widget.EditText
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.androview.Layout.setH
import com.androbyte.androviews.androview.Layout.setW
import com.androbyte.androviews.androview.setBackgroundTint
import com.androbyte.androviews.dp
import com.androbyte.androviews.types.AndroViewInput
import com.androbyte.androviews.types.LayParams

fun AndroViewScope.Input(
    hintText: String = "",
    modifier: AndroViewInput.() -> Unit = {}
): AndroViewInput {
    val view = EditText(context).apply {
        id = View.generateViewId()
        hint = hintText
        inputType = InputType.TYPE_CLASS_TEXT
    }
    val temp = AndroViewInput(view)
    val input = theme.input
    temp.apply {
        textColor(input.textColor)
        hintColor(input.hintColor)
        cursorColor(input.cursorColor)
        setBackgroundTint(input.backgroundColor)
    }
    temp.setW(200.dp())
        .setH(LayParams.WrapContent)
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}

fun AndroViewScope.InputPassword(
    hintText: String = "",
    modifier: AndroViewInput.() -> Unit = {}
): AndroViewInput { return Input().inputType(InputType.TYPE_TEXT_VARIATION_PASSWORD) }

fun AndroViewScope.ScrollableInput(
    hintText: String = "",
    modifier: AndroViewInput.() -> Unit = {}
): AndroViewInput {
    val view = EditText(context).apply {
        id = View.generateViewId()
        hint = hintText
        inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_MULTI_LINE
        imeOptions = android.view.inputmethod.EditorInfo.IME_ACTION_DONE
        setRawInputType(InputType.TYPE_CLASS_TEXT)
        gravity = Gravity.TOP
    }
    val temp = AndroViewInput(view)
    val input = theme.input
    temp.apply {
        textColor(input.textColor)
        hintColor(input.hintColor)
        cursorColor(input.cursorColor)
        setBackgroundTint(input.backgroundColor)
    }
    temp.setW(200.dp())
        .setH(LayParams.WrapContent)
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}