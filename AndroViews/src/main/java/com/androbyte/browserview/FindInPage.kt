package com.androbyte.browserview

fun BrowserView.findInPage(query: String) { webView.findAllAsync(query) }
fun BrowserView.findNext(forward: Boolean = true) { webView.findNext(forward) }
fun BrowserView.clearFindMatches() { webView.clearMatches() }