package com.androbyte.browserview

import java.net.URLEncoder
import java.nio.charset.StandardCharsets

fun BrowserView.search(urlOrText:String,engine: SearchEngine = SearchEngine.Google){
    if (urlOrText.isEmpty()) return
    if (urlOrText.startsWith("http")){
        loadUrl(urlOrText)
    } else {
        val urlParam = URLEncoder.encode(urlOrText, StandardCharsets.UTF_8.toString())
        val engineUrl = engine.getEngineUrl()
        val url = engineUrl.replace("%s", urlParam)
        loadUrl(url)
    }
}

fun SearchEngine.getEngineUrl() : String{
    val searchEngines = mapOf(
        SearchEngine.Google         to  "https://www.google.com/search?q=%s",
        SearchEngine.Bing           to  "https://www.bing.com/search?q=%s",
        SearchEngine.DuckDuckGo     to  "https://duckduckgo.com/?q=%s",
        SearchEngine.Brave_Search   to  "https://search.brave.com/search?q=%s",
        SearchEngine.Ecosia         to  "https://www.ecosia.org/search?q=%s",
        SearchEngine.Yahoo          to  "https://search.yahoo.com/search?p=%s",
        SearchEngine.Startpage      to  "https://www.startpage.com/sp/search?query=%s",
        SearchEngine.Qwant          to  "https://www.qwant.com/?q=%s",
        SearchEngine.Yandex         to  "https://yandex.com/search/?text=%s",
        SearchEngine.Baidu          to  "https://www.baidu.com/s?wd=%s",
        SearchEngine.YouTube        to  "https://www.youtube.com/results?search_query=%s",
        SearchEngine.Wikipedia      to  "https://en.wikipedia.org/wiki/Special:Search?search=%s",
        SearchEngine.GitHub         to  "https://github.com/search?q=%s",
        SearchEngine.Reddit         to  "https://www.reddit.com/search/?q=%s",
        SearchEngine.Google_Scholar to  "https://scholar.google.com/scholar?q=%s",
        SearchEngine.WolframAlpha   to  "https://www.wolframalpha.com/input?i=%s"
    )
    var engineUrl = searchEngines[this]
    if (engineUrl == null) { engineUrl = "https://www.google.com/search?q=%s" }
    return engineUrl
}

enum class SearchEngine {
    Google,
    Bing,
    DuckDuckGo,
    Yandex,
    Yahoo,
    Brave_Search,
    YouTube,
    Wikipedia,
    Reddit,
    GitHub,
    Google_Scholar,
    Ecosia,
    Startpage,
    Qwant,
    Baidu,
    WolframAlpha
}