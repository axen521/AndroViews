package com.androbyte.androviews

open class AndroViewScope(open val androView: AndroViewGroup, val theme: Theme = Theme()){
    val context get() = androView.view.context
    fun launch(block:AndroViewScope.()->Unit){
        this.block()
    }
    fun withTheme(continueTheme: Theme,block:AndroViewScope.()->Unit){
        AndroViewScope(this.androView,continueTheme).launch(block)
    }
}