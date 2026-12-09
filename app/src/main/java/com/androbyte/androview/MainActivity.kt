package com.androbyte.androview

import android.annotation.SuppressLint
import android.bluetooth.BluetoothGatt
import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModel
import com.androbyte.androviews.androview.*
import com.androbyte.androviews.*
import com.androbyte.androviews.androview.Layout.applyRatio
import com.androbyte.androviews.androview.Layout.elevation
import com.androbyte.androviews.androview.Layout.getH
import com.androbyte.androviews.androview.Layout.getW
import com.androbyte.androviews.androview.Layout.gone
import com.androbyte.androviews.androview.Layout.setH
import com.androbyte.androviews.androview.Layout.setSize
import com.androbyte.androviews.androview.Layout.setW
import com.androbyte.androviews.androview.Layout.visible
import com.androbyte.androviews.androview.Layout.weight
import com.androbyte.androviews.templates.*
import com.androbyte.androviews.types.*
import com.androbyte.androviews.types.screen.AndroViewScreen
import com.androbyte.androviews.types.screen.AndroViewScreenManager
import com.androbyte.androviews.types.screen.NavigateAnimation
import com.androbyte.flexplayer.extensions.setSource
import com.androbyte.ktfiletools.coroutinefuns.runIO
import com.androbyte.ktfiletools.coroutinefuns.runMain
import com.androbyte.ktfiletools.coroutinefuns.withMain
import kotlinx.coroutines.delay
import java.io.File

// Bu activity test için oluşturulmuştur projeye dahil değildir

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        testScreen(findViewById<ConstraintLayout>(R.id.main))
    }
}
//
//fun Context.test(onThisView: ViewGroup? = null) {
//    val temps = AndroViewTemplates(this)
//    val container = onThisView ?: ConstraintLayout(this)
//    val root = container.createAndroViewRoot(temps)
//    val button = root.addAndroView(temps.Button("Hello"))
//    val txt = root.addAndroView(temps.Txt("Hello"))
//    val image = root.addAndroView(temps.Image(R.drawable.ic_launcher_foreground))
//    val input = root.addAndroView(temps.Input("Enter Url..."))
//
//    button.setCenterLocation(50, 50)
//    txt.setConstraints(
//        top = {null},
//        bottom = {toTop(button)},
//    )
//
//    txt.setSize(8.dp())
//
//    image.setConstraints(
//        top = {null},
//        bottom = {toTop(txt)}
//    )
//    input.setConstraints(
//        bottom = {null},
//        top = {toBottom(button)}
//    )
//
//    runIO {
//        delay(1000)
//        withMain {
//            button.text("Reload")
//        }
//    }
//}
//
//fun ComponentActivity.testTree(onThisView: ViewGroup? = null) {
//    val listenable = false
//
//    val container = onThisView ?: ConstraintLayout(this)
//
//    var hide: (() -> Unit)? = null
//    var show: (() -> Unit)? = null
//
//    val theme = Theme()
//
//    container.createAndroViewTreeRoot(theme) {
//        Splash()
//        val bvS = BrowserScreen(this@testTree) { elevation(111f).setConstraints().gone() }
//        val h = androView.getH().getPx()
//        Column({ setCenterLocation(50, 50); gravity(Gravity.CENTER_HORIZONTAL) }) {
//            Button("Hey").animatedOnClick {show?.invoke()}
//            Button("Hello").animatedOnClick { bvS.visible() }
//            Txt(h.toString()) {
//                setW(LayParams.MatchParent)
//                gravity(Gravity.CENTER_HORIZONTAL)
//            }
//            Input("Enter") {
//                onEnterKey {
//                    Toast.makeText(this@testTree, text(), Toast.LENGTH_LONG).show()
//                    this.shake()
//                }
//            }
//        }
//        val list = listOf(0, 1, 2, 3, 4, 5, 6, 7, 7, 7, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 1, 2, 3, 4, 5, 6, 7, 7, 7, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9)
//        List(list, modifier = { setCenterLocation(30, 50) }) {
//            Txt(it.toString())
//        }
//        Card { AVLogo(2) }
//
//        BottomSheet({ overlay, card, root ->
//            overlay.animationSpeed = 500L
//            hide = { overlay.hide() }
//            show = { overlay.show() }
//        }) {
//            val txt = Txt("Seçenekler") {
//                setCenterLocation(10, 10)
//            }
//
//            val androState = androStateOf("Seçenekler")
//            txt.modifyWithState(androState){
//                text(it)
//            }
//            Row({ setW(LayParams.MatchParent); setCenterLocation(50, 100) }) {
//                Button("1",{weight(1f)}) { androState.value += "1" }
//                Button("Kapat",{weight(1f)}) { hide?.invoke() }
//            }
//        }
//
//        val images = arrayListOf<String>()
//        val dir = temps.context.filesDir
//        dir.mkdirs()
//        val mainstr = dir.path
//        val liststr = listOf("2.jpg", "3.jpg", "6.jpg", "8.jpg")
//        liststr.forEach {
//            val inputStream = assets.open(it)
//            val outputStream = File(dir, it).outputStream()
//            inputStream.copyTo(outputStream)
//            images.add("$mainstr/$it")
//        }
//
//        val imageAndroViews = arrayListOf<AndroViewImage>()
//        var screenw = 0
//        if (listenable) {
//            List(images, modifier = {
//                setConstraints()
//                setW(LayParams.MatchConstraint).setH(LayParams.MatchConstraint)
//            }) {
//                androView.post {
//                    val w = androView.getW().getPx()
//                    screenw = w
//                    val androViewImg = Image {
//                        asyncLoad(it, Pair(w, 0))
//                        applyRatio(FullRatio(Ratio(16F, 9F), RatioFixer(w.px(), RatioValueType.width)))
//                    }
//                    imageAndroViews.add(androViewImg)
//                }
//            }
//        }
//
//        val enableAnimate = false
//        if (enableAnimate) {
//            runIO {
//                var toLittle = true
//                while (true) {
//                    withMain {
//                        imageAndroViews.forEach {
//                            val w = it.getW().getPx()
//                            if (w == 0) {
//                                toLittle = false
//                            } else if (w == screenw) {
//                                toLittle = true
//                            }
//                            val delta = if (toLittle) -1 else 1
//                            it.applyRatio(FullRatio(Ratio(16F, 9F), RatioFixer((w + delta).px(), RatioValueType.width)))
//                        }
//                    }
//                }
//            }
//        }
//        val glow = GlowFrame({ setCenterLocation(50, 30) ;updateParameters(radius = 70f,size = 10f.dp(), color = Color.WHITE) }) {
//            Button("nbr")
//            this.androView.setSize(LayParams.WrapContent)
//        }
//        GlowCard({setCenterLocation(50,20)}){
//            Txt("YEEY").applyRatio(rt(16f/9f)){ width(10.dp()) }
//        }
//        DepthRoot(5F,modifier = {setCenterLocation(10,90)}) {
//            Button("yey") {  }
//        }
//    }
//}

fun ComponentActivity.testScreen(onThisView: ConstraintLayout?=null){
    val container = onThisView ?: ConstraintLayout(this)
    val theme = Theme()
    var scManager: AndroViewScreenManager? = null
    scManager = container.asScreenManager(theme) {
        this.androView.attachBackButton(this@testScreen, NavigateAnimation.MoveRight)
        var sc1 : AndroViewScreen? = null
        var sc2 : AndroViewScreen? = null
        var sc3 : AndroViewScreen? = null
        Screens {
            sc1 = Screen{
                onShow {
                    var button : AndroViewButton? = null
                    button = Button("1",{setConstraints()}){
                        this@Screen.androView.removeAndroView(button!!)
                    }
                    Txt("yey",{applyRatio(rt(1f)){width(100.dp())};setConstraints(start = {toEnd(button)},end = {null})})
                    val toast = Toast("hey what's up")
                    ToastNative("ToastNative is best!")
                    Button("toast",{setCenterLocation(50,40)}) { toast.showText() }
                    AttentionDialog(title = "Hey", description = "if you can close this app i will pay you a lot of many, but if you can't i will KILL you. Deal?", agreeButtonOnclick = {Toast("Ok, you agreed it.")})
                }
                onRemoved {
                    this.androView.removeAllAndroViews()
                }
            }
            sc2 = Screen{
                Button("2",{setConstraints()}){
                    BrowserScreen(this@testScreen) {
                        browserView.browserView.onShowCustomView= { _,_->
                            scManager?.bottomBar?.animate {
                                alpha(0f)
                                withEnd {
                                    scManager?.bottomBar?.setSize(1.px())
                                }
                                start()
                            }
                        }
                    }
                }
                val shimmer = ShimmerLayout {
                    ShimmerView({setCenterLocation(50,20).setH(150.dp()).setW(200.dp())}, ShimmerAnimation.AlphaAnimation())
                    ShimmerView({setCenterLocation(50,80).setH(20.dp()).setW(LayParams.MatchParent)}, ShimmerAnimation.SlidingGlowAnimation())
                }
                runMain {
                    delay(5*1000)
                    shimmer.hide()
                }
            }
            sc3 = Screen{
                val fullscFrame = Frame({setSize(LayParams.MatchParent).elevation(10f)})
                val button = Button("3",{setConstraints()}){
                    FlexPlayerView(fullScreenFrame = fullscFrame).flexPlayer.setSource(
                        "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4",
                        autoPlay = true
                    )
                }
                Badge(button,3)
                val toast = Toast()
                SwipeableCard(
                    {setCenterLocation(50,10)},
                    {toast.showText("onSwipeRightWorked")},{toast.showText("onSwipeLeftWorked")},
                    animationSpeed = 0.1f,
                    animationDuration = 100L
                ) {
                    Txt("yeyy")
                }
            }
        }
        Bars {
            BottomBar {
                Row {
                    Button("1") {
                        this@asScreenManager.navigateTo(sc1, NavigateAnimation.MoveLeft)
                    }
                    Spacer(8.dp())
                    Button("2") {
                        this@asScreenManager.navigateTo(sc2, NavigateAnimation.MoveLeft)
                    }
                    Spacer(8.dp())
                    Button("3") {
                        this@asScreenManager.navigateTo(sc3, NavigateAnimation.MoveLeft)
                    }
                }
            }
        }
    }
}
