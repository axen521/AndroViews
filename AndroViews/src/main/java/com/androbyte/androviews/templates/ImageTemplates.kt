package com.androbyte.androviews.templates

import android.graphics.Canvas
import android.view.View
import android.widget.ImageView
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.AndroViewVectors
import com.androbyte.androviews.androview.Layout.elevation
import com.androbyte.androviews.androview.Layout.setH
import com.androbyte.androviews.androview.Layout.setSize
import com.androbyte.androviews.androview.Layout.setW
import com.androbyte.androviews.dp
import com.androbyte.androviews.types.AndroViewImage
import com.androbyte.androviews.types.AndroViewLogo
import com.androbyte.androviews.types.LayParams

fun AndroViewScope.Image(
    resId: Int? = null,
    modifier: AndroViewImage.() -> Unit = {}
): AndroViewImage {
    val view = ImageView(context).apply {
        id = View.generateViewId()
        resId?.let { setImageResource(it) }
    }
    val temp = AndroViewImage(view)
    temp.setW(LayParams.WrapContent).setH(LayParams.WrapContent)
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}
fun AndroViewScope.AVLogo(
    vectorNum:Int,
    modifier: AndroViewLogo.() -> Unit = {}
): AndroViewLogo {
    val v = object : View(context){
        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            if (vectorNum == 1){
                AndroViewVectors.drawVector1(canvas)
            } else {
                AndroViewVectors.drawVector2(canvas)
            }
        }
    }
    val temp = AndroViewLogo(v).elevation(100000F)
        .setSize(108.dp(),108.dp())
    //--
    val newAndroView = temp
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}

