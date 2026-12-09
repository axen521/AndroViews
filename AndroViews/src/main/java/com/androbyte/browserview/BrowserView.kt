package com.androbyte.browserview

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.view.View
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import androidx.activity.ComponentActivity

class BrowserView(
    var webView: WebView,
    val initialUrl: String? = "https://www.google.com",
    val updateUI: (WebView) -> Unit,
) {
    var filePathCallback: ValueCallback<Array<Uri>>? = null

    init { configureWebView()}

    @SuppressLint("SetJavaScriptEnabled")
    fun configureWebView() {
        webView.apply {
            settings.apply {
                // Web sayfası özellikleri
                javaScriptEnabled = true
                domStorageEnabled = true
                databaseEnabled = true

                // Sayfa görünümü
                useWideViewPort = true
                loadWithOverviewMode = true

                // Yakınlaştırma
                setSupportZoom(true)
                builtInZoomControls = true
                displayZoomControls = false

                // Güvenlik
                allowFileAccess = false
                allowContentAccess = false
                javaScriptCanOpenWindowsAutomatically = false
                setSupportMultipleWindows(false)
                mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW

                // Medya
                mediaPlaybackRequiresUserGesture = true

                // Güvenli gezinme
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    safeBrowsingEnabled = true
                }
            }

            // Sayfaları uygulama içindeki WebView'da aç
            webViewClient = object : WebViewClient() {
                override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                    super.onPageStarted(view, url, favicon)
                    onPageStarted?.invoke(url)
                }

                override fun onPageFinished(view: WebView?, url: String?) {
                    super.onPageFinished(view, url)
                    onPageFinished?.invoke(url)
                }

            }

            var isFullScreen = false

            // JavaScript diyalogları ve diğer tarayıcı özellikleri
            webChromeClient = object : WebChromeClient() {
                override fun onProgressChanged(view: WebView?, newProgress: Int) {
                    super.onProgressChanged(view, newProgress)
                    onProgressChanged?.invoke(newProgress)
                }

                override fun onReceivedTitle(view: WebView?, title: String?) {
                    super.onReceivedTitle(view, title)
                    onTitleReceived?.invoke(title)
                }

                override fun onReceivedIcon(view: WebView?, icon: Bitmap?) {
                    super.onReceivedIcon(view, icon)
                    onFaviconReceived?.invoke(icon)
                }

                var customView: View? = null
                override fun onShowCustomView(view: View?, callback: CustomViewCallback?) {
                    super.onShowCustomView(view, callback)
                    onShowCustomView?.invoke(view, callback)
                    val fullscV = fullscView
                    if (fullscV != null) {
                        if (isFullScreen) return
                        isFullScreen = true
                        if (this.customView != null) {
                            onHideCustomView()
                            return
                        }
                        this.customView = view
                        fullscV.addView(
                            this.customView,
                            FrameLayout.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.MATCH_PARENT
                            )
                        )
                    }
                }

                override fun onHideCustomView() {
                    super.onHideCustomView()
                    onHideCustomView?.invoke()
                    val fullscV = fullscView
                    if (fullscV != null) {
                        if (!isFullScreen) return
                        isFullScreen = false
                        fullscV.removeView(this.customView)
                        this.customView = null
                    }
                }

                override fun onShowFileChooser(
                    webView: WebView?,
                    filePathCallback: ValueCallback<Array<Uri>>?,
                    fileChooserParams: FileChooserParams?
                ): Boolean {
                    // Önceki tamamlanmamış callback varsa sıfırla (WebView kilitlenmesini önler)
                    this@BrowserView.filePathCallback?.onReceiveValue(null)
                    this@BrowserView.filePathCallback = filePathCallback

                    val customHandled = onShowFileChooser?.invoke(filePathCallback, fileChooserParams) ?: false
                    if (customHandled) {
                        return true
                    }

                    if (onFileUploadRequested != null) {
                        val intent = fileChooserParams?.createIntent()
                        val isMultiple = fileChooserParams?.mode == FileChooserParams.MODE_OPEN_MULTIPLE
                        val acceptTypes = fileChooserParams?.acceptTypes
                        onFileUploadRequested?.invoke(intent, isMultiple, acceptTypes)
                        return true
                    }

                    return super.onShowFileChooser(webView, filePathCallback, fileChooserParams)
                }
            }
        }

        CookieManager.getInstance().setAcceptCookie(true)

        initialUrl?.let {
            webView.loadUrl(it)
        }
    }



    fun setDesktopMode(enabled: Boolean) {
        if (enabled) {
            val desktopUA = "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
            webView.settings.userAgentString = desktopUA
            webView.settings.useWideViewPort = true
            webView.settings.loadWithOverviewMode = true
        } else {
            webView.settings.userAgentString = null // Varsayılana döner
        }
        reload()
    }

    var tabIndex = 0
    var tabCount = 1

    val oldtabs = arrayListOf<WebView>()
    var viewingOldTabs = false

    var onProgressChanged: ((progress: Int) -> Unit)? = null
    var onPageStarted: ((url: String?) -> Unit)? = null
    var onPageFinished: ((url: String?) -> Unit)? = null
    var onTitleReceived: ((title: String?) -> Unit)? = null
    var onFaviconReceived: ((favicon: Bitmap?) -> Unit)? = null

    var onShowCustomView: ((view: View?, callback: WebChromeClient.CustomViewCallback?) -> Unit)? = null
    var onHideCustomView: (() -> Unit)? = null
    var onShowFileChooser: ((filePathCallback: ValueCallback<Array<Uri>>?, fileChooserParams: WebChromeClient.FileChooserParams?) -> Boolean)? = null
    var onFileUploadRequested: ((intent: Intent?, isMultiple: Boolean, acceptTypes: Array<String>?) -> Unit)? = null

    private var fullscView: FrameLayout? = null

    fun setFullScreenView(frameLayout: FrameLayout?) {
        fullscView = frameLayout
    }
}

fun BrowserView.setOnLongClickListener(onHitTest: (type: Int, urlOrMedia: String?) -> Unit) {
    webView.setOnLongClickListener {
        val result = webView.hitTestResult
        onHitTest(result.type, result.extra)
        true
    }
}

fun ViewGroup.createBrowserView(
    initialUrl: String? = "https://www.google.com"
): BrowserView {
    val browserView = BrowserView(
        webView = WebView(this.context),
        initialUrl = initialUrl,
        updateUI = {
            removeAllViews()
            addView(
                it,
                ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            )
        }
    )
    addView(
        browserView.webView,
        ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )
    )
    return browserView
}

fun ViewGroup.createBrowserView(
    initialUrl: String? = "https://www.google.com",
    activity: ComponentActivity
) : BrowserView {
    val bv = createBrowserView(initialUrl)
    bv.attachToBackButton(activity)
    bv.useSystemDownloadManager()
    bv.bindToLifecycle(activity)
    return bv
}