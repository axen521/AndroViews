package com.androbyte.browserview

import android.os.Build
import android.webkit.WebSettings
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.addCallback

fun BrowserView.loadUrl(url: String) {webView.loadUrl(url)}
fun BrowserView.reload() { webView.reload() }
fun BrowserView.goBack() {
    if (webView.canGoBack()) {
        webView.goBack()
    }
}
fun BrowserView.canGoBack(): Boolean = webView.canGoBack()
fun BrowserView.goForward() {
    if (webView.canGoForward()) {
        webView.goForward()
    }
}
fun BrowserView.canGoForward(): Boolean = webView.canGoForward()
fun BrowserView.stopLoading() { webView.stopLoading() }

fun BrowserView.attachToBackButton(activity: ComponentActivity) {
    activity.onBackPressedDispatcher.addCallback(activity, object :
        OnBackPressedCallback(true) {
        override fun handleOnBackPressed() {
            if (canGoBack()) {
                goBack()
            } else {
                isEnabled = false
                activity.onBackPressedDispatcher.onBackPressed()
            }
        }
    })
}

fun BrowserView.setDarkMode(enabled: Boolean) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        webView.settings.forceDark = if (enabled) {
            WebSettings.FORCE_DARK_ON
        } else {
            WebSettings.FORCE_DARK_OFF
        }
    }
}

fun BrowserView.evalJs(script: String, onResult: ((String?) -> Unit)? = null) {
    webView.evaluateJavascript(script) { result ->
        onResult?.invoke(result)
    }
}
