package com.androbyte.androviews.templates

import android.graphics.Canvas
import android.view.View
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.AndroViewVectors
import com.androbyte.androviews.androview.Layout.elevation
import com.androbyte.androviews.androview.Layout.setSize
import com.androbyte.androviews.androview.fade
import com.androbyte.androviews.androview.lifecycleScope
import com.androbyte.androviews.androview.setConstraints
import com.androbyte.androviews.types.AndroViewSplash
import com.androbyte.androviews.types.LayParams
import kotlinx.coroutines.delay

fun AndroViewScope.Splash(
    splashSecond:Int = 2,
    modifier: AndroViewSplash.() -> Unit = {}
): AndroViewSplash {
    val v = object : View(context){
        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            AndroViewVectors.drawVector1(canvas)
        }
    }
    val temp = AndroViewSplash(v).elevation(1000000F)
        .setSize(LayParams.MatchParent)
    temp.setConstraints()
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    newAndroView.lifecycleScope {
        delay(splashSecond * 1000L)
        newAndroView.fade(duration = 1 * 1000L)
    }
    return newAndroView
}