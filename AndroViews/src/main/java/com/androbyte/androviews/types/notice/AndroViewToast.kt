package com.androbyte.androviews.types.notice

import android.view.View
import android.widget.TextView
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.androview.Layout.gone
import com.androbyte.androviews.androview.Layout.visible
import com.androbyte.androviews.androview.animate
import com.androbyte.androviews.androview.fade
import com.androbyte.androviews.androview.lifecycleScope
import com.androbyte.androviews.types.FadeTo
import com.androbyte.androviews.types.layout.AndroViewCard
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class AndroViewToast(override val view: TextView,val card: AndroViewCard): AndroView(view) {
    private var showJob: Job? = null
    var animateTime = 300L
    var showingTime = 3*1000L
    fun showText(txt: String? = null){
        showJob?.cancel()
        // animasyon sırasında değerlerin değiştirilmesi garip bir görünümü neden olur, bu yüzden snapshot alınır
        val animateTime = animateTime
        val showingTime = showingTime
        showJob = card.lifecycleScope()?.launch {
            txt?.let { view.text = txt }
            card.fade(FadeTo.Show,animateTime)
            delay(animateTime+showingTime)
            card.fade(FadeTo.Hide,animateTime) { showJob = null }
        }

    }
    fun textColor(color:Int){
        view.setTextColor(color)
    }
}