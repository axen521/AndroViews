package com.androbyte.browserview

import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Environment
import android.webkit.CookieManager
import android.webkit.URLUtil
import android.widget.Toast

// İndirme ve Masaüstü Modu
fun BrowserView.enableDownloads(onDownloadRequested: (url: String, userAgent: String, contentDisposition: String, mimeType: String) -> Unit) {
    webView.setDownloadListener { url, userAgent, contentDisposition, mimeType, _ ->
        onDownloadRequested(url, userAgent, contentDisposition, mimeType)
    }
}

fun BrowserView.useSystemDownloadManager() {
    enableDownloads { url, userAgent, contentDisposition, mimeType ->
        val context = webView.context
        val fileName = URLUtil.guessFileName(url, contentDisposition, mimeType)
        val request = DownloadManager.Request(Uri.parse(url)).apply {
            setMimeType(mimeType)
            addRequestHeader("User-Agent", userAgent)
            addRequestHeader("Cookie", CookieManager.getInstance().getCookie(url))
            setTitle(fileName)
            setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileName)
        }
        val dm = context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
        dm.enqueue(request)
        Toast.makeText(context, "$fileName indiriliyor...", Toast.LENGTH_SHORT).show()
    }
}