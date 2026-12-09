package com.androbyte.flexplayer

import android.app.Activity
import android.app.Application
import android.content.Context
import android.net.Uri
import androidx.core.net.toUri
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.androbyte.flexplayer.extensions.setSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

class FlexPlayer private constructor(
    private val player: ExoPlayer
) : ExoPlayer by player {

    private var context : Context? = null
    constructor(context: Context) : this(
        ExoPlayer.Builder(context.applicationContext).build()
    ) {
        this.context = context.applicationContext
    }


    fun bindToLifeCycle(lifecycleOwner: LifecycleOwner){
        lifecycleOwner.lifecycle.addObserver(object : DefaultLifecycleObserver {
            override fun onPause(owner: LifecycleOwner)   { pause() }
            override fun onResume(owner: LifecycleOwner)  { play() }
            override fun onDestroy(owner: LifecycleOwner) { release() }
        })
    }
    private var listenerValue : ((ms:Long,bufferedMs:Long)->Unit)? = null
    private var listeningFpsValue = 30
    fun setProgressListener(listeningFps:Int = 30,listener:(ms:Long,bufferedMs:Long)->Unit){
        fun updateValues(){
            listenerValue = listener
            listeningFpsValue = listeningFps
        }
        fun startCoroutine(){
            runMain {
                suspend fun startLoop(){
                    while (isPlaying){
                        listenerValue!!(player.currentPosition,player.bufferedPosition)
                        delay(delayFps(listeningFpsValue))
                    }
                }
                while (true){
                    startLoop()
                    delay(delayFps(5))
                }
            }
        }
        if (listenerValue == null){
            updateValues()
            startCoroutine()
        } else {
            updateValues()
        }
    }
    fun setSourceAsset(
        assetName: String,
        autoPlay: Boolean = false
    ){ setSource("asset:///$assetName",autoPlay) }
}
