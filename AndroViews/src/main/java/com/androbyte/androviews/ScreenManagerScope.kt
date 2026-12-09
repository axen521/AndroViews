package com.androbyte.androviews

import android.annotation.SuppressLint
import com.androbyte.androviews.androview.Layout.setH
import com.androbyte.androviews.androview.Layout.setMargins
import com.androbyte.androviews.androview.Layout.setPadding
import com.androbyte.androviews.templates.CardRoot
import com.androbyte.androviews.templates.Root
import com.androbyte.androviews.types.layout.AndroViewRoot
import com.androbyte.androviews.types.screen.AndroViewBottomBar
import com.androbyte.androviews.types.screen.AndroViewScreen
import com.androbyte.androviews.types.screen.AndroViewScreenManager
import com.androbyte.androviews.types.screen.AndroViewTopBar
import com.androbyte.androviews.types.screen.NavigateAnimation

class ScreenManagerScope(override val androView: AndroViewScreenManager, theme: Theme) : AndroViewScope(androView, theme) {
    inner class Screen{
        val screensL = arrayListOf<AndroViewScreen>()
        val screens : Array<AndroViewScreen> get() = screensL.toTypedArray()
        @SuppressLint("NotConstructor")
        fun Screen(
            modifier: AndroViewScreen.() -> Unit = {},
            content: ScreenScope.()->Unit = {}
        ): AndroViewScreen {
            val root = Root(applyLogo = false, onlyReturn = true)
            //--
            val temp = AndroViewScreen(root.view)
            temp.modifier()
            ScreenScope(temp,theme).content()
            screensL.add(temp)
            return temp
        }
    }
    inner class Bar{
        var bottomBar : AndroViewBottomBar? = null
        var topBar : AndroViewTopBar? = null
        fun TopBar(
            height: IntegerValue = 60.dp(),
            cardModifier: AndroViewTopBar.() -> Unit = {},
            rootModifier: AndroViewRoot.()->Unit = {},
            content: AndroViewScope.()->Unit = {}
        ): AndroViewTopBar {
            val cardRoot = CardRoot(onlyReturn = true)
            cardRoot.setMargins(top = (-16).dp())
            cardRoot.root.setMargins(top = 16.dp())
            //--
            val temp = AndroViewTopBar(cardRoot)
            temp.cardModifier()
            cardRoot.root.toScope(theme,content)
            cardRoot.root.setH(height).rootModifier()
            topBar = temp
            return temp
        }
        fun BottomBar(
            height: IntegerValue = 60.dp(),
            cardModifier: AndroViewBottomBar.() -> Unit = {},
            rootModifier: AndroViewRoot.()->Unit = {},
            content: AndroViewScope.()->Unit = {}
        ): AndroViewBottomBar {
            val cardRoot = CardRoot(onlyReturn = true)
            cardRoot.setMargins(bottom = (-16).dp())
            cardRoot.root.setPadding(bottom = 16.dp())
            //--
            val temp = AndroViewBottomBar(cardRoot)
            temp.cardModifier()
            cardRoot.root.toScope(theme,content)
            cardRoot.root.setH(height).rootModifier()
            bottomBar = temp
            return temp
        }
    }
    fun Screens(screen : Screen.()-> Unit){
        val screenC = Screen()
        screenC.screen()
        androView.putScreens(screenC.screens)
    }
    fun Bars(bar : Bar.()->Unit){
        val barC = Bar()
        barC.bar()
        androView.putBars(barC.bottomBar,barC.topBar)
    }

}
fun ScreenManagerScope.navigateTo(sc : AndroViewScreen?,animation: NavigateAnimation = NavigateAnimation.Fade){
    if (sc != null ) androView.navigateTo(sc,animation)
}

class ScreenScope(override val androView: AndroViewScreen, theme: Theme) : AndroViewScope(androView, theme) {
    fun onShow(onShow:()-> Unit){
        this.androView.onShow = onShow
    }
    fun onRemove(onRemove:()-> Unit){
        this.androView.onRemove = onRemove
    }
    fun onShowed(onShowed:()-> Unit){
        this.androView.onShowed = onShowed
    }
    fun onRemoved(onRemoved:()-> Unit){
        this.androView.onRemoved = onRemoved
    }
}