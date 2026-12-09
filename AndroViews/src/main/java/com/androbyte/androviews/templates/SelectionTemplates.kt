package com.androbyte.androviews.templates

import android.R
import android.graphics.Color
import android.view.View
import android.widget.CheckBox
import android.widget.ProgressBar
import android.widget.SeekBar
import androidx.appcompat.widget.SwitchCompat
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.types.AndroViewCheckBox
import com.androbyte.androviews.types.AndroViewProgress
import com.androbyte.androviews.types.AndroViewProgressHorizontal
import com.androbyte.androviews.types.AndroViewSeek
import com.androbyte.androviews.types.AndroViewSwitch

fun AndroViewScope.Switch(
    txt: String = "",
    checked: Boolean = false,
    modifier: AndroViewSwitch.() -> Unit = {}
): AndroViewSwitch {
    val view = SwitchCompat(context).apply {
        id = View.generateViewId()
        text = txt
        isChecked = checked
    }
    //--
    val newAndroView = AndroViewSwitch(view)
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}

fun AndroViewScope.CheckBox(
    txt: String = "",
    checked: Boolean = false,
    modifier: AndroViewCheckBox.() -> Unit = {}
): AndroViewCheckBox {
    val view = CheckBox(context).apply {
        id = View.generateViewId()
        text = txt
        isChecked = checked
    }
    //--
    val newAndroView = AndroViewCheckBox(view)
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}

fun AndroViewScope.Progress(
    isIndeterminate: Boolean = true,
    modifier: AndroViewProgress.() -> Unit = {}
): AndroViewProgress {
    val view = ProgressBar(context,null, R.attr.progressBarStyle).apply {
        id = View.generateViewId()
        this.isIndeterminate = isIndeterminate
    }
    view.max = 100
    view.min = 0
    val temp = AndroViewProgress(view)
    temp.tint(Color.WHITE)
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}

fun AndroViewScope.ProgressHorizontal(
    modifier: AndroViewProgressHorizontal.() -> Unit = {}
): AndroViewProgressHorizontal{
    val view = ProgressBar(context,null, R.attr.progressBarStyleHorizontal)
    val temp = AndroViewProgressHorizontal(view)
    temp.tint(Color.WHITE)
    view.max = 100
    view.min = 0
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}

fun AndroViewScope.Seek(
    isIndeterminate: Boolean = false,
    modifier: AndroViewSeek.() -> Unit = {}
): AndroViewSeek {
    val view = SeekBar(context).apply {
        id = View.generateViewId()
        this.isIndeterminate = isIndeterminate
    }
    //--
    val newAndroView = AndroViewSeek(view)
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}
