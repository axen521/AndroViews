package com.androbyte.flexplayer.extensions

import android.net.Uri
import android.widget.Button
import android.widget.SeekBar
import androidx.annotation.OptIn
import androidx.core.net.toUri
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.ui.PlayerView
import com.androbyte.flexplayer.FlexPlayer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.io.File
import kotlin.time.Duration
import kotlin.time.DurationUnit

fun FlexPlayer.setSource(
    uri: String,
    autoPlay: Boolean = false
) {
    setMediaItem(MediaItem.fromUri(uri))
    prepare()
    playWhenReady = autoPlay
}
fun FlexPlayer.setSource(
    uri: Uri,
    autoPlay: Boolean = false
) {
    setSource(uri.toString(),autoPlay)
}
fun FlexPlayer.setSource(
    file: File,
    autoPlay: Boolean = false
) {
    setSource(file.toUri(),autoPlay)
}

fun PlayerView.attach(player: FlexPlayer){ this.player = player }
fun FlexPlayer.attachSeekBar(seekBar: SeekBar,onProgressChanged:(()-> Unit)?=null,onProgressListener:((Long)->Unit)?=null){
    setProgressListener { it,buffered->
        if (seekBar.max < it && it > 0) {
            seekBar.max = duration.toInt()
        }
        seekBar.progress = it.toInt()
        seekBar.secondaryProgress = buffered.toInt()
    }
    var seeking = false
    seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener{
        override fun onProgressChanged(
            p0: SeekBar?,
            p1: Int,
            p2: Boolean
        ) { if (seeking){ seekTo(p1.toLong()) } ; onProgressListener?.invoke(p1.toLong()) }

        override fun onStartTrackingTouch(p0: SeekBar?) { seeking = true ; pause() }
        override fun onStopTrackingTouch(p0: SeekBar?) { seeking = false ; play() ; onProgressChanged?.invoke() }

    })
}

fun FlexPlayer.togglePlayPause(isPlayingNow:(playing: Boolean)->Unit = {}){
    if (isPlaying){
        pause()
        isPlayingNow(false)
    } else {
        play()
        isPlayingNow(true)
    }
}
fun FlexPlayer.seekForward(second: Float) = seekForward((second*1000).toLong())
fun FlexPlayer.seekForward(ms: Long){ seekTo(currentPosition+ms) }
fun FlexPlayer.seekBackward(second: Float) = seekBackward((second*1000).toLong())
fun FlexPlayer.seekBackward(ms: Long){ seekTo(currentPosition-ms) }

fun FlexPlayer.restart() { seekTo(0L) }
fun FlexPlayer.setSpeed(value: Float) {setPlaybackSpeed(value)}

fun FlexPlayer.toggleMute(isMutedNow:(Boolean)->Unit = {}){
    if (volume == 0F){//muted
        unmute()
        isMutedNow(false)
    } else {
        mute()
        isMutedNow(true)
    }
}
fun FlexPlayer.setVolume(volume:Int) {this.volume = volume.toFloat()/100}
fun FlexPlayer.setVolume(volume:Float) {this.volume = volume}

fun FlexPlayer.getVideoInformation(whenInfoGetted:(VideoInformation)->Unit){
    addListener(object : Player.Listener {
        @OptIn(UnstableApi::class)
        override fun onPlaybackStateChanged(playbackState: Int) {
            if (playbackState == Player.STATE_READY) {
                val videoFormat = videoFormat
                if (videoFormat != null) {
                    // Çözünürlük
                    val width = videoFormat.width
                    val height = videoFormat.height

                    // FPS (Kare Hızı)
                    val fps = videoFormat.frameRate // Float döner (Örn: 30.0f veya 60.0f)

                    // Bitrate (Bit Hızı - bps cinsinden)
                    val bitrate = videoFormat.bitrate // Int döner (Örn: 4500000 = 4.5 Mbps)

                    whenInfoGetted(VideoInformation(Resolution(width,height),fps,bitrate))
                }
            }
        }
    })
}
data class Resolution(val widthPx:Int,val heightPx:Int){
    fun getResolutionText() = "${widthPx}x${heightPx}"
    fun getResolutionTextShort() = "${widthPx}p"
}
data class VideoInformation(val resolution: Resolution, val fps: Float, val videoBitrate: Int)