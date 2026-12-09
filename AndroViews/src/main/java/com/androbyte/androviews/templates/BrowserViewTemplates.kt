package com.androbyte.androviews.templates

import android.animation.ValueAnimator
import android.graphics.Color
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.activity.ComponentActivity
import com.androbyte.androviews.AndroState
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.R
import com.androbyte.androviews.androStateOf
import com.androbyte.androviews.androview.setCenterLocation
import com.androbyte.androviews.androview.setConstraints
import com.androbyte.androviews.types.*
import com.androbyte.androviews.androview.*
import com.androbyte.androviews.androview.Layout.elevation
import com.androbyte.androviews.androview.Layout.gone
import com.androbyte.androviews.androview.Layout.setH
import com.androbyte.androviews.androview.Layout.setMargins
import com.androbyte.androviews.androview.Layout.setSize
import com.androbyte.androviews.androview.Layout.setW
import com.androbyte.androviews.androview.Layout.visible
import com.androbyte.androviews.dp
import com.androbyte.androviews.px
import com.androbyte.androviews.toScope
import com.androbyte.androviews.types.browserview.AndroViewBrowserScreen
import com.androbyte.androviews.types.browserview.AndroViewBrowserView
import com.androbyte.androviews.types.layout.AndroViewRoot
import com.androbyte.androviews.types.ConstraintsHorizontal.Start
import com.androbyte.androviews.types.ConstraintsVertical
import com.androbyte.androviews.types.LayParams
import com.androbyte.androviews.types.layout.AndroViewCard
import com.androbyte.androviews.types.layout.AndroViewFrame
import com.androbyte.browserview.SearchEngine
import com.androbyte.browserview.closeTabButton
import com.androbyte.browserview.createBrowserView
import com.androbyte.browserview.goBack
import com.androbyte.browserview.goForward
import com.androbyte.browserview.loadOldTab
import com.androbyte.browserview.loadUrl
import com.androbyte.browserview.newTabButton
import com.androbyte.browserview.nextTabButton
import com.androbyte.browserview.previousTabButton
import com.androbyte.browserview.reload
import com.androbyte.browserview.search
import com.androbyte.browserview.stopLoading

fun AndroViewScope.BrowserView(
    activity: ComponentActivity? = null,
    modifier: AndroViewBrowserView.() -> Unit = {}
): AndroViewBrowserView{
    val container = FrameLayout(context)
    val browserView = if (activity!=null) container.createBrowserView(activity = activity) else container.createBrowserView()
    //--
    val newAndroView = AndroViewBrowserView(container,browserView)
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}


fun AndroViewScope.BrowserScreen(
    activity: ComponentActivity? = null,
    modifier: AndroViewBrowserScreen.() -> Unit = {}
): AndroViewBrowserScreen {
    val root = Root()
    var bv: AndroViewBrowserView? = null
    var topBar: AndroViewRoot? = null
    var fllsc: AndroViewFrame? = null
    root.toScope(theme) {
        bv = BrowserView(activity)
        topBar = Root(applyLogo = false)
        fllsc = Frame({setConstraints().setSize(LayParams.MatchConstraint)}) {  }
    }
    val bw = bv!!.browserView
    topBar!!.setW(LayParams.MatchParent).setH(100.dp()).setConstraints(bottomOn = false)
    bv.setConstraints().setSize(LayParams.MatchConstraint).setMargins(top = 100.dp())
    bw.setFullScreenView(fllsc?.view)

    // EngineChooser & progressCard & hider
    var progressCard : AndroViewCard? = null
    var engineChooserOverlay: AndroViewDialogOverlay? = null
    var searchEngine = SearchEngine.Google
    root.toScope(theme){
        progressCard = Card({
            setConstraints(top = topBar, topTo = ConstraintsVertical.Bottom, bottomOn = false, startOn = false)
            setSize(50.dp()).setMargins(8.dp()).radius(32f).setDoubleClick({bw.stopLoading()})
        }){
            Progress { setSize(LayParams.MatchParent) }
        }


        val engineChooser = Dialog({overlay,card,root-> engineChooserOverlay = overlay;card.setH(400.dp())}) { engineChooserOverlay!!
            val values = SearchEngine.entries.toTypedArray().toList()
            List(values, modifier = {setW(LayParams.MatchParent)}) {
                Card({setW(LayParams.MatchParent).setH(LayParams.WrapContent)}) {
                    Txt(it.name.replace("_"," ")).animatedOnClick{
                        searchEngine = it
                        engineChooserOverlay.hide()
                    }.setW(LayParams.MatchParent).textAlignment(TextAlignments.Center)
                }
            }
        }
        engineChooserOverlay?.gone()
        engineChooserOverlay?.elevation(10f)

        val istopBarEnabled = androStateOf(true)
        val hider = Card({animatedOnClick { istopBarEnabled.value = istopBarEnabled.value.not();animate { rotation(Rotation(z = 0.5f), RotationType.Until0and1, Logic.Add).setDuration(300).start() } }
            setConstraints(top = topBar, topTo = ConstraintsVertical.Bottom, bottomOn = false, endOn = false)
            rotation(z=180f,logic = Logic.Add)
        }) {
            Image(com.google.android.material.R.drawable.m3_split_button_chevron_avd) { tint(Color.WHITE) }
        }
        bv.animateV{this}
        fun <T : AndroView> T.modify(androState: AndroState<Boolean>){
            modifyWithState(androState){ av,it->
                if (it){
                    av.animate(animator = {translation(y = 0f.dp()).setDuration(300).start()})
                } else {
                    av.animate(animator = {translation(y = (-100f).dp()).setDuration(300).start()})
                }
            }
        }
        val views = arrayOf(topBar,hider,progressCard)
        views.forEach { it.modify(istopBarEnabled) }
        val animatorFun : AndroView.(Int,Int)->Unit = { start,end->
            val animator = ValueAnimator.ofInt(start,end)
            animator.setDuration(300)
            animator.addUpdateListener {
                val animatedHeight = it.animatedValue as Int
                setMargins(top = animatedHeight.dp())
            }
            animator.start()
        }
        istopBarEnabled.use {
            if (it){
                bv.animatorFun(0,100)
            } else {
                bv.animatorFun(100,0)
            }
        }

    }


    topBar.toScope(theme){
        //search, img and title
        val search = Input("Search or enter URL"){ onEnterKey { bw.search(text(),searchEngine) } ; setCenterLocation(50,0) }
        bw.onPageFinished = {if (it != null) search.text(it)}
        val img = Image { setConstraints(bottomOn = false, end = search, endTo = Start).setH(80.dp()).setW(LayParams.MatchConstraint) }
        val title = Txt("Google") {
            setConstraints(top = img, topTo = ConstraintsVertical.Bottom, end = search, endTo = Start)
            .setH(20.dp()).setW(LayParams.MatchConstraint)
            .textAlignment(TextAlignments.Center)
            .setMargins(8.dp(),0.dp())
        }
        var googleLoaded = false
        val googleLogo = Image()
        bw.onFaviconReceived = { if (it != null) {img.imageBitmap(it);if (!googleLoaded){googleLogo.imageBitmap(it);googleLoaded = true} }}
        bw.onTitleReceived = { if (it != null) title.text(it) }
        val card = Card({setConstraints(end = search, endTo = Start) //onlyView
            .setBackground(Color.TRANSPARENT)
            .setSize(LayParams.MatchConstraint
            )
        })


        //progress
        img.animatedOnClick { bw.reload() }

        val progressHorizontal = ProgressHorizontal {
            setConstraints(start = card, end = card, top = img, topTo = ConstraintsVertical.Bottom, bottom = title, bottomTo = ConstraintsVertical.Top)
            gone()
            setW(LayParams.MatchConstraint)
        }
        bw.onProgressChanged = { progressVal ->
            if (progressVal < 100) {
                progressCard?.visible()
                progressHorizontal.visible()
                progressHorizontal.setValue(progressVal)
            } else {
                progressCard?.gone()
                progressHorizontal.gone()
            }
        }

        //bottom
        val cardBottom = Card({
            setConstraints(start = search, end = search, topTo = ConstraintsVertical.Bottom, top = search)
            setSize(LayParams.MatchConstraint)
        })
        val engineChooserButton = Image(R.drawable.search_gear_24px) { animatedOnClick { engineChooserOverlay?.show() }
            setConstraints(startOn = false, top = cardBottom, bottom = cardBottom, end = cardBottom)
            setH(LayParams.MatchConstraint).setW(30.dp()).tint(Color.WHITE).setMargins(right = 8.dp())
        }
        var image = 0
        val desktopModeButton = Image(R.drawable.desktop_windows_24px) {
            animatedOnClick {
                if (image == 0) {
                    bw.setDesktopMode(true); image++; this.imageResource(R.drawable.desktop_access_disabled_24px)
                } else {
                    bw.setDesktopMode(false); image--; this.imageResource(R.drawable.desktop_windows_24px)
                }
            }
            setConstraints(startOn = false, top = cardBottom, bottom = cardBottom, end = engineChooserButton, endTo = Start)
            setH(LayParams.MatchConstraint).setW(30.dp()).tint(Color.WHITE).setMargins(right = 8.dp())
        }

        val navCard = Card({setConstraints(endOn = false, top = cardBottom, bottom = cardBottom, start = cardBottom).setMargins(8.dp(),0.dp())}) {
            Row {
                val backButton = Image(R.drawable.arrow_left_24px) { animatedOnClick { bw.goBack() }
                    tint(Color.WHITE).scaleType(ImageView.ScaleType.CENTER_CROP).setW(35.dp())}
                val forwardButton = Image(R.drawable.arrow_right_24px) { animatedOnClick { bw.goForward() }
                    tint(Color.WHITE).scaleType(ImageView.ScaleType.CENTER_CROP).setW(35.dp())
                }
            }
        }
        



        //right
        val cardRight = Card({
            setConstraints(start = search, startTo = ConstraintsHorizontal.End)
            setSize(LayParams.MatchConstraint)
        })
        val lineHorizontal = Spacer(h = 3.px()){setConstraints(start = cardRight, end = cardRight).setW(LayParams.MatchConstraint).setBackground(Color.WHITE)}
        val lineVertical = Spacer(3.px()){setConstraints(top = cardRight, bottom = cardRight,start = cardRight, end = cardRight).setH(LayParams.MatchConstraint).setBackground(Color.WHITE)}
        googleLogo.setConstraints(start = cardRight, top = cardRight, end = lineVertical, bottom = lineHorizontal).elevation(1F).animatedOnClick { bw.loadUrl(bw.initialUrl?:"") }
        Image(R.drawable.arrow_left_24px)  {
            setConstraints(start = cardRight, bottom = cardRight, end = lineVertical, top = lineHorizontal).tint(Color.WHITE)
            setSize(LayParams.MatchConstraint).setMargins(4.dp())
            elevation(1F).animatedOnClick {
                bw.previousTabButton()
            }.onLongClick {
                val success = bw.tabCount != 1
                if (success){
                    bw.loadOldTab(0)
                }
                return@onLongClick success
            }
        }
        Image(R.drawable.arrow_right_24px) {
            setConstraints(end = cardRight, bottom = cardRight, start = lineVertical, top = lineHorizontal).tint(Color.WHITE)
            setSize(LayParams.MatchConstraint).setMargins(4.dp())
            elevation(1F).animatedOnClick {
                bw.nextTabButton()
            }.onLongClick {
                val success = bw.tabCount != 1
                if (success){
                    bw.loadOldTab(bw.tabCount-1)
                }
                return@onLongClick success
            }
        }
        Image(R.drawable.new_window_24px)  {
            setConstraints(end = cardRight, top = cardRight, start = lineVertical, bottom = lineHorizontal).tint(Color.WHITE)
            setSize(LayParams.MatchConstraint).setMargins(8.dp())
            elevation(1F).animatedOnClick {
                bw.newTabButton()
            }.onLongClick {
                val success = bw.tabCount != 1
                bw.closeTabButton()
                return@onLongClick success
            }
        }
    }

    //--
    val newAndroView = AndroViewBrowserScreen(root.view,bv)
    newAndroView.modifier()
    return newAndroView
}