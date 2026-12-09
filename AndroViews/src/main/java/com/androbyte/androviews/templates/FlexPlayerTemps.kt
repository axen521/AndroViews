package com.androbyte.androviews.templates

import android.graphics.Color
import android.view.View
import android.widget.Toast
import com.androbyte.androviews.R
import androidx.lifecycle.findViewTreeLifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.media3.ui.PlayerView
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.IntegerValue
import com.androbyte.androviews.androview.Layout.elevation
import com.androbyte.androviews.androview.Layout.getH
import com.androbyte.androviews.androview.Layout.getW
import com.androbyte.androviews.androview.Layout.gone
import com.androbyte.androviews.androview.Layout.setH
import com.androbyte.androviews.androview.Layout.setMargins
import com.androbyte.androviews.androview.Layout.setPadding
import com.androbyte.androviews.androview.Layout.setSize
import com.androbyte.androviews.androview.Layout.setW
import com.androbyte.androviews.androview.animatedOnClick
import com.androbyte.androviews.androview.fade
import com.androbyte.androviews.androview.lifecycleScope
import com.androbyte.androviews.androview.onClick
import com.androbyte.androviews.androview.rotation
import com.androbyte.androviews.androview.setBackground
import com.androbyte.androviews.androview.setCenterLocation
import com.androbyte.androviews.androview.setConstraints
import com.androbyte.androviews.dp
import com.androbyte.androviews.px
import com.androbyte.androviews.toScope
import com.androbyte.androviews.types.AndroViewSeek
import com.androbyte.androviews.types.AndroViewTxt
import com.androbyte.androviews.types.FadeTo
import com.androbyte.androviews.types.LayParams
import com.androbyte.androviews.types.flexplayer.AndroViewFlexPlayerView
import com.androbyte.androviews.types.layout.AndroViewFrame
import com.androbyte.androviews.types.layout.AndroViewRoot
import com.androbyte.flexplayer.FlexPlayer
import com.androbyte.flexplayer.extensions.attach
import com.androbyte.flexplayer.extensions.attachSeekBar
import com.androbyte.flexplayer.extensions.seekBackward
import com.androbyte.flexplayer.extensions.seekForward
import com.androbyte.flexplayer.extensions.setVolume
import com.androbyte.flexplayer.extensions.toggleMute
import com.androbyte.flexplayer.extensions.togglePlayPause
import com.androbyte.flexplayer.runMain
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

fun AndroViewScope.FlexPlayerView(
    modifier: AndroViewFlexPlayerView.()->Unit={},
    flexPlayer: FlexPlayer = FlexPlayer(context),
    fullScreenFrame: AndroViewFrame?=null,
    onFullScreen:(()->Unit)? = null,
    onExitFullScreen:(()->Unit)? = null,
    useController:Boolean=true,
    onShowController: (AndroViewScope.()->Unit)? = null,
    onPlayerView: (AndroViewScope.()-> Unit)? = null
): AndroViewFlexPlayerView {
    val playerView = PlayerView(context)
    playerView.attach(flexPlayer)
    playerView.useController = false
    val newAndroView = AndroViewFlexPlayerView(playerView,flexPlayer)
    newAndroView.toScope(theme){
        if (useController){
            val color = theme.flexPlayerView.commonTintColor
            val root = Root({setSize(LayParams.MatchParent).elevation(2f).setPadding(16.dp()).setBackground(Color.argb(0.5f,0f,0f,0f))},applyLogo = false, content = {
                val playPauseToggleButton = Image(R.drawable.pause_24px) { tint(color).setSize(45.dp()).setConstraints().animatedOnClick {
                    flexPlayer.togglePlayPause { this.imageResource(if (it) {R.drawable.pause_24px} else { R.drawable.play_arrow_24px } ) }
                } }
                val replay5   = Image(R.drawable.replay_5_24px)   { tint(color).setSize(25.dp()).animatedOnClick { flexPlayer.seekBackward(5f)  }.setMargins(right = 8.dp()).setConstraints(end = {toStart(playPauseToggleButton)},start={null}) }
                val replay10  = Image(R.drawable.replay_10_24px)  { tint(color).setSize(35.dp()).animatedOnClick { flexPlayer.seekBackward(10f) }.setMargins(right = 16.dp()).setConstraints(end = {toStart(replay5)},start={null}) }
                val forward5  = Image(R.drawable.forward_5_24px)  { tint(color).setSize(25.dp()).animatedOnClick { flexPlayer.seekForward(5f)   }.setMargins(left = 8.dp()).setConstraints(start = {toEnd(playPauseToggleButton)},end={null}) }
                val forward10 = Image(R.drawable.forward_10_24px) { tint(color).setSize(35.dp()).animatedOnClick { flexPlayer.seekForward(10f)  }.setMargins(left = 16.dp()).setConstraints(start = {toEnd(forward5)},end={null}) }

                var maxTimeText: AndroViewTxt? = null
                var nowTimeText: AndroViewTxt? = null
                val seekBar = Seek {
                    setConstraints(top = {null}).setW(LayParams.MatchConstraint).tintFull(color).setPadding(8.dp(),0.dp()) }
                flexPlayer.attachSeekBar(seekBar.view,{playPauseToggleButton.imageResource(R.drawable.pause_24px)}){
                    nowTimeText?.text(it.MsToStr())
                    maxTimeText?.text(flexPlayer.duration.MsToStr())
                }

                var volumeSeek: AndroViewSeek? = null
                val MuteToggle = Image(R.drawable.volume_up_24px) {setSize(30.dp()).setConstraints(bottom = {toTop(seekBar)},start={toStart(this@Root.androView)},onlyInitThese=true).tint(color).animatedOnClick { flexPlayer.toggleMute { this.imageResource(if (it) R.drawable.volume_off_24px else R.drawable.volume_up_24px);if (it) volumeSeek?.fade() else volumeSeek?.fade(FadeTo.Show) } }}
                volumeSeek = Seek { tintFull(color).setConstraints(bottom = {toTop(MuteToggle)},start={toStart(this@Root.androView)},onlyInitThese=true).rotation(z = -90f).setMargins(left = (-34).dp(), bottom = 30.dp()).setW(100.dp()) }
                volumeSeek.seekListener({flexPlayer.setVolume(it)},{},{}).max(100).progress(100)

                maxTimeText = Txt("",{setConstraints(bottom = {toTop(seekBar)},end={toEnd(this@Root.androView)},onlyInitThese=true).textColor(color)})
                val separator = Txt(" - ",{setConstraints(bottom = {toTop(seekBar)},end={toStart(maxTimeText)},onlyInitThese=true).textColor(color)})
                nowTimeText = Txt("",{setConstraints(bottom = {toTop(seekBar)},end={toStart(separator)},onlyInitThese=true).textColor(color)})

                var fullSc = false
                var h = 0
                var w = 0
                if (fullScreenFrame!=null) Image(R.drawable.fullscreen_24px) { tint(color).setCenterLocation(100,0).animatedOnClick {
                    if (!fullSc){
                        this@FlexPlayerView.androView.removeAndroView(newAndroView)
                        fullScreenFrame.addAndroView(newAndroView)
                        h = getH().getPx()
                        w = getW().getPx()
                        newAndroView.setSize(LayParams.MatchParent)
                        this.imageResource(R.drawable.fullscreen_exit_24px)
                        onFullScreen?.invoke()
                        fullSc = true
                    } else {
                        fullScreenFrame.removeAndroView(newAndroView)
                        this@FlexPlayerView.androView.addAndroView(newAndroView)
                        if (h==73 && w==73){
                            newAndroView.setSize(LayParams.WrapContent)
                        } else newAndroView.setSize(h.px(),w.px())
                        this.imageResource(R.drawable.fullscreen_24px)
                        onExitFullScreen?.invoke()
                        fullSc = false
                    }
                } }

                if (onShowController!=null){Root({setSize(LayParams.MatchParent).elevation(2f)},applyLogo = false, content = onShowController)}
            })
            root.gone()
            val flexPlayerController = FlexPlayerController(root)
            Frame({setSize(LayParams.MatchParent).elevation(1f).onClick { flexPlayerController.onClick() }})
        } else if (onShowController!=null){
            val root = Root({setSize(LayParams.MatchParent).elevation(2f).setBackground(Color.argb(0.5f,0f,0f,0f))},applyLogo = false, content = {
                onShowController()
            })
            root.gone()
            val flexPlayerController = FlexPlayerController(root)
            Frame({setSize(LayParams.MatchParent).elevation(1f).onClick { flexPlayerController.onClick() }})
        }
        if (onPlayerView!=null) Frame({elevation(10F)}){ onPlayerView() }
    }
    //--
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}

internal class FlexPlayerController(val root: AndroViewRoot){
    var hideJob: Job? = null
    var onChanging = false
    fun onClick(){
        hideJob?.cancel()
        val visibility = root.view.visibility
        if (visibility==View.GONE){
            root.fade(FadeTo.Show) {
                hideJob = root.lifecycleScope()?.launch {
                    delay(5*1000)
                    onChanging = true
                    root.fade{hideJob=null ; onChanging = false }
                }
            }
        } else {
            if (onChanging){
                root.fade(FadeTo.Show) {
                    hideJob = root.lifecycleScope()?.launch {
                        delay(5*1000)
                        onChanging = true
                        root.fade{hideJob=null ; onChanging = false }
                    }
                }
            } else hideJob = root.lifecycleScope()?.launch { root.fade {hideJob=null ; onChanging = false } }
        }
    }
}

fun Long.MsToStr(space : String = ":"): String{
    val sec = this/1000
    val minutie = sec/60
    val hour = minutie/60
    val onlysec = sec - (minutie * 60)
    val onlymin = minutie - (hour*60)
    val onlysecStr = if (onlysec/10 == 0L){ "0$onlysec" } else { "$onlysec" }
    val onlyminStr = if (onlymin/10 == 0L){ "0$onlymin" } else { "$onlymin" }
    if (hour == 0L){
        return "${minutie}$space$onlysecStr"
    }
    return "$hour$space$onlyminStr$space$onlysecStr"
}