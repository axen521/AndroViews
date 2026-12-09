package com.androbyte.androviews.types

import android.content.res.ColorStateList
import android.graphics.Color
import android.widget.SeekBar
import com.androbyte.androviews.AndroState
import com.androbyte.androviews.AndroView

class AndroViewSeek(override val view: SeekBar) : AndroViewProgress(view) {
    fun seekListener(onProgressChanged:(progress:Int)->Unit,onStartTouch:()->Unit,onStopTouch:()->Unit): AndroViewSeek {
        view.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener{
            override fun onProgressChanged(
                p0: SeekBar?,
                p1: Int,
                p2: Boolean
            ) { onProgressChanged(p1) }
            override fun onStartTrackingTouch(p0: SeekBar?) { onStartTouch() }
            override fun onStopTrackingTouch(p0: SeekBar?) { onStopTouch() }

        })
        return this
    }
    fun tintFull(color: Int): AndroViewSeek {
        view.thumbTintList = color.colorToList()
        tint(color)
        view.secondaryProgressTintList = color.colorToList()
        return this
    }
//    fun bindSeek(androState: AndroState<Long>){
//        var isUpdating = false
//
//    }
//    sorun şu ki listener bir kere init edilebiliyor, yani eğer bind yapılırsa ya bind çalışmayacak yada seeklistener çalışmayacak
}

internal fun Int.colorToList() = ColorStateList.valueOf(this)