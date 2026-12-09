package com.androbyte.androviews.types.screen

import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.addCallback
import androidx.constraintlayout.widget.ConstraintLayout
import com.androbyte.androviews.AndroViewGroup
import com.androbyte.androviews.androview.Layout.gone
import com.androbyte.androviews.androview.Layout.setH
import com.androbyte.androviews.androview.Layout.setW
import com.androbyte.androviews.androview.Layout.visible
import com.androbyte.androviews.androview.alpha
import com.androbyte.androviews.androview.animate
import com.androbyte.androviews.androview.fade
import com.androbyte.androviews.androview.scale
import com.androbyte.androviews.androview.setCenterLocation
import com.androbyte.androviews.androview.setConstraints
import com.androbyte.androviews.androview.translation
import com.androbyte.androviews.px
import com.androbyte.androviews.types.ConstraintsVertical
import com.androbyte.androviews.types.FadeTo
import com.androbyte.androviews.types.LayParams

class AndroViewScreenManager(view: ConstraintLayout) : AndroViewGroup(view) {
    private var isInited = false
    private var _screens : Array<AndroViewScreen>? = null
    val screens get() = _screens!!
    private var onScreenInited : (()->Unit)? = null

    private var _screen : AndroViewScreen? = null
    val screen get() = _screen!!

    private var _topBar : AndroViewTopBar? = null
    val topBar get() = _topBar!!

    private var _bottomBar : AndroViewBottomBar? = null
    val bottomBar get() = _bottomBar!!


    private val backStack = ArrayDeque<AndroViewScreen>()
    val canGoBack: Boolean get() = backStack.size > 1

    fun putScreens(screens: Array<AndroViewScreen>,defaultScreenIndex:Int = 0): AndroViewScreenManager {
        if (isInited) {
            _screens!!.forEach {
                removeAndroView(it)
            }
        }
        _screens = screens
        _screen = screens[defaultScreenIndex]

        backStack.clear()
        backStack.add(_screen!!)

        screens.forEach {
            addAndroView(it)
            if (it != screen){
                it.gone()
            } else {
                screen.onShow()
                screen.onShowed()
            }
        }
        onScreenInited?.invoke()
        isInited = true

        return this
    }
    fun putBars(topBar: AndroViewTopBar?=null,bottomBar: AndroViewBottomBar?=null)= putBars(bottomBar,topBar)
    fun putBars(bottomBar: AndroViewBottomBar?=null,topBar: AndroViewTopBar?=null): AndroViewScreenManager {
        var b = false
        var t = false
        if (bottomBar!=null){
            b = true
            if (_bottomBar!=null){
                removeAndroView(_bottomBar!!)
            }
            _bottomBar = bottomBar
            addAndroView(bottomBar)
            bottomBar.setCenterLocation(50,100).setW(LayParams.MatchConstraint).setH(LayParams.WrapContent)
        }

        if (topBar!=null){
            t = true
            if (_topBar!=null){
                removeAndroView(_topBar!!)
            }
            _topBar = topBar
            addAndroView(topBar)
            topBar.setCenterLocation(50,0).setW(LayParams.MatchConstraint).setH(LayParams.WrapContent)
        }

        val launch : ()-> Unit = {
            if (b){
                if (b.and(t)){
                    screen.setConstraints(top = topBar, topTo = ConstraintsVertical.Bottom, bottom = bottomBar, bottomTo = ConstraintsVertical.Top)
                } else {
                    screen.setConstraints(bottom = bottomBar, bottomTo = ConstraintsVertical.Top)
                }
            } else if (t){
                screen.setConstraints(top = topBar, topTo = ConstraintsVertical.Bottom)
            }
            if (b.or(t)){
                screen.setH(LayParams.MatchConstraint)
            }
        }
        if (isInited) launch()
        onScreenInited = launch
        return this
    }

    fun navigateTo(screen: AndroViewScreen, animation: NavigateAnimation = NavigateAnimation.Fade, addToBackStack: Boolean = true){
        if (screen==_screen) return
        if (_screen == null && _screens == null) return
        val oldScreen = _screen!!

        // Ekran boyutlarını al (Eğer henüz render olmadıysa ekran genişliğini fallback al)
        val width = if (view.width > 0) view.width.toFloat() else view.resources.displayMetrics.widthPixels.toFloat()
        val height = if (view.height > 0) view.height.toFloat() else view.resources.displayMetrics.heightPixels.toFloat()

        when(animation){
            NavigateAnimation.None->{oldScreen.onRemove();oldScreen.gone().onRemoved();screen.onShow();screen.visible().onShowed()}
            NavigateAnimation.Fade->{oldScreen.onRemove();oldScreen.fade{ oldScreen.alpha(1f).onRemoved();screen.onShow();screen.fade(FadeTo.Show) { screen.onShowed() } }}
            NavigateAnimation.ZoomOutToZoomOut -> {oldScreen.onRemove();oldScreen.animate { scale(1.2f).alpha(0f).withEnd { oldScreen.gone().scale(1f).alpha(1f).onRemoved();screen.onShow();screen.scale(0.8f).visible().alpha(0F).animate { scale(1F).alpha(1F).withEnd { screen.onShowed() } } } }}
            NavigateAnimation.ZoomInToZoomOut  -> {oldScreen.onRemove();oldScreen.animate { scale(0.8f).alpha(0f).withEnd { oldScreen.gone().scale(1f).alpha(1f).onRemoved();screen.onShow();screen.scale(0.8f).visible().alpha(0F).animate { scale(1F).alpha(1F).withEnd { screen.onShowed() } } } }}
            NavigateAnimation.ZoomOutToZoomIn  -> {oldScreen.onRemove();oldScreen.animate { scale(1.2f).alpha(0f).withEnd { oldScreen.gone().scale(1f).alpha(1f).onRemoved();screen.onShow();screen.scale(1.2f).visible().alpha(0F).animate { scale(1F).alpha(1F).withEnd { screen.onShowed() } } } }}
            NavigateAnimation.ZoomInToZoomIn   -> {oldScreen.onRemove();oldScreen.animate { scale(0.8f).alpha(0f).withEnd { oldScreen.gone().scale(1f).alpha(1f).onRemoved();screen.onShow();screen.scale(1.2f).visible().alpha(0F).animate { scale(1F).alpha(1F).withEnd { screen.onShowed() } } } }}


            // --- ⏩ KAYMA (SLIDE) ANİMASYONLARI ---

            // 1. Sağdan Sola Kayma (İleri Gitme Efekti: Standart Android Sayfa Açılışı)
            NavigateAnimation.MoveLeft -> {
                oldScreen.onRemove()
                oldScreen.animate {
                    translation(x = (-width).px()).withEnd {
                        oldScreen.gone().translation(x = 0f.px()).onRemoved()
                    }
                }
                screen.onShow()
                screen.view.translationX = width // Yeni ekran sağdan girer
                screen.visible()
                screen.animate {
                    translation(x = 0f.px()).withEnd { screen.onShowed() }
                }
            }

            // 2. Soldan Sağa Kayma (Geri Dönme Efekti: Standart Back Tuşu Efekti)
            NavigateAnimation.MoveRight -> {
                oldScreen.onRemove()
                oldScreen.animate {
                    translation(x = width.px()).withEnd {
                        oldScreen.gone().translation(x = 0f.px()).onRemoved()
                    }
                }
                screen.onShow()
                screen.view.translationX = -width // Yeni ekran soldan girer
                screen.visible()
                screen.animate {
                    translation(x = 0f.px()).withEnd { screen.onShowed() }
                }
            }

            // 3. Aşağıdan Yukarıya Kayma (Modal / BottomSheet Açılış Efekti)
            NavigateAnimation.MoveUp -> {
                oldScreen.onRemove()
                oldScreen.animate {
                    translation(y = (-height).px()).withEnd {
                        oldScreen.gone().translation(y = 0f.px()).onRemoved()
                    }
                }
                screen.onShow()
                screen.view.translationY = height // Yeni ekran aşağıdan girer
                screen.visible()
                screen.animate {
                    translation(y = 0f.px()).withEnd { screen.onShowed() }
                }
            }

            // 4. Yukarıdan Aşağıya Kayma (Pencere Kapanış / Notification Efekti)
            NavigateAnimation.MoveDown -> {
                oldScreen.onRemove()
                oldScreen.animate {
                    translation(y = height.px()).withEnd {
                        oldScreen.gone().translation(y = 0f.px()).onRemoved()
                    }
                }
                screen.onShow()
                screen.view.translationY = -height // Yeni ekran yukarıdan girer
                screen.visible()
                screen.animate {
                    translation(y = 0f.px()).withEnd { screen.onShowed() }
                }
            }

            else -> {}
        }

        _screen = screen

        if (addToBackStack) {
            // Eğer zaten en üstteyse mükerrer ekleme yapma
            if (backStack.lastOrNull() != screen) {
                backStack.add(screen)
            }
        }

        onScreenInited?.invoke()
    }

    fun back(animation: NavigateAnimation = NavigateAnimation.Fade): Boolean {
        if (backStack.size <= 1) { return false } // Geri dönülecek ekran yoksa false döndür
        backStack.removeLast() // Şu anki aktif ekranı yığından çıkar
        val previousScreen = backStack.last() // Bir önceki ekranı al
        navigateTo(previousScreen, animation, addToBackStack = false) // addToBackStack = false diyerek geri geçişi başlat
        return true
    }
    fun attachBackButton(activity: ComponentActivity, animation: NavigateAnimation = NavigateAnimation.Fade): AndroViewScreenManager {
        activity.onBackPressedDispatcher.addCallback(activity, object :
            OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (!back(animation)) {
                    isEnabled = false
                    activity.onBackPressedDispatcher.onBackPressed() // Ekran kalmadıysa uygulamadan çık / varsayılan back çalışsın
                }
            }
        })
        return this
    }
}



enum class NavigateAnimation { None, Fade, ZoomOutToZoomOut, ZoomOutToZoomIn, ZoomInToZoomOut, ZoomInToZoomIn, MoveRight, MoveLeft, MoveUp, MoveDown }