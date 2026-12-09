package com.androbyte.browserview

import android.content.Context
import android.webkit.WebView

fun BrowserView.createTab() : Int?{ //Return NowTabIndex but if old return null
    val context = webView.context
    if (!viewingOldTabs){
        val nowWebview = webView
        webView = WebView(context)
        configureWebView()
        updateUI(webView)
        val index = oldtabs.size
        oldtabs.add(nowWebview)
        return index
    } else { viewingOldTabs = false
        webView = WebView(context)
        configureWebView()
        updateUI(webView)
        return null
    }
}

fun BrowserView.loadOldTab(tabIndex:Int) : Int?{ //Return NowTabIndex but if old return null
    if (!viewingOldTabs){ viewingOldTabs = true
        val nowWebView = webView
        val index = oldtabs.size
        oldtabs.add(nowWebView)
        webView = oldtabs[tabIndex]
        updateUI(webView)
        return index
    } else {
        webView = oldtabs[tabIndex]
        updateUI(webView)
        return null
    }

}

fun BrowserView.closeTab(index: Int) {
    if (index in oldtabs.indices) {
        val webViewToDestroy = oldtabs.removeAt(index)
        webViewToDestroy.destroy()
    }
}

fun BrowserView.nextTabButton(){
    if (tabIndex != 0) {
        tabIndex--
        loadOldTab(tabIndex)
    }
}
fun BrowserView.previousTabButton(){
    if (tabCount-1 != tabIndex){
        tabIndex++
        loadOldTab(tabIndex)
    }
}
fun BrowserView.newTabButton(){
    createTab()
    tabCount++
    tabIndex = tabCount-1
}
fun BrowserView.closeTabButton(){
    if (tabCount != 1){
        closeTab(tabIndex)
        tabCount--
        if (tabIndex==tabCount) tabIndex--
        loadOldTab(tabIndex)
    }
}