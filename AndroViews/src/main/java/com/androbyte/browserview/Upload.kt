package com.androbyte.browserview

import android.content.Intent
import android.net.Uri
import android.webkit.WebChromeClient


// Dosya Yükleme Metodları (UI'dan Bağımsız)
fun BrowserView.receiveFileUris(uris: Array<Uri>?) {
    filePathCallback?.onReceiveValue(uris)
    filePathCallback = null
}

fun BrowserView.cancelFileUpload() {
    filePathCallback?.onReceiveValue(null)
    filePathCallback = null
}

fun BrowserView.enableFileUpload(onPickFiles: (intent: Intent, onResult: (Array<Uri>?) -> Unit) -> Unit) {
    onShowFileChooser = { _, params ->
        val intent = params?.createIntent() ?: Intent(Intent.ACTION_GET_CONTENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "*/*"
        }
        if (params?.mode == WebChromeClient.FileChooserParams.MODE_OPEN_MULTIPLE) {
            intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true)
        }
        onPickFiles(intent) { uris ->
            receiveFileUris(uris)
        }
        true
    }
}
