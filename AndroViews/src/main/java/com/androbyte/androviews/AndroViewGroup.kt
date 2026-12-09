package com.androbyte.androviews

import android.view.ViewGroup

open class AndroViewGroup(override val view: ViewGroup): AndroView(view) {
    internal open fun <T : AndroView> addAndroView(temp: T): T {
        view.addView(temp.view)
        return temp
    }
    open fun <T : AndroView> removeAndroView(temp: T): T {
        view.removeView(temp.view)
        return temp
    }
    fun removeAllAndroViews() = view.removeAllViews()
}