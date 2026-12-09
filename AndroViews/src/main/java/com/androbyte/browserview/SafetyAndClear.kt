package com.androbyte.browserview

import android.webkit.CookieManager

fun BrowserView.clearCache() { webView.clearCache(true) }
fun BrowserView.clearHistory() { webView.clearHistory() }
fun BrowserView.clearCookies() { CookieManager.getInstance().removeAllCookies(null) }