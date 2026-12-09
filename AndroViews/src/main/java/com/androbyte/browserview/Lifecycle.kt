package com.androbyte.browserview

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner

fun BrowserView.onPause() = webView.onPause()
fun BrowserView.onResume() = webView.onResume()
fun BrowserView.destroy() {
    webView.stopLoading()
    webView.destroy()
}

fun BrowserView.bindToLifecycle(lifecycleOwner: LifecycleOwner) {
    lifecycleOwner.lifecycle.addObserver(object : DefaultLifecycleObserver {
        override fun onPause(owner: LifecycleOwner) { onPause() }
        override fun onResume(owner: LifecycleOwner) { onResume() }
        override fun onDestroy(owner: LifecycleOwner) { destroy() }
    })
}