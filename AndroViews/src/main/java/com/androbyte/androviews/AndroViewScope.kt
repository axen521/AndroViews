package com.androbyte.androviews

open class AndroViewScope(open val androView: AndroViewGroup, val theme: Theme = Theme()){ val context get() = androView.view.context }