package com.androbyte.androviews.helpers

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.androbyte.androviews.types.AndroViewImage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

val bitmapCachesMap = mutableMapOf<String, Bitmap>()

object ImagePostManager {
    val list = arrayListOf<Pair<Pair<Int, Int>, Pair<AndroViewImage, String>>>()

    var loopWorking = false
    fun startLoop() {
        if (loopWorking) return
        loopWorking = true
        runIO {
            while (list.isNotEmpty()) {
                val pair = list.removeAt(0)
                val key = pair.second.second
                var bitmap = bitmapCachesMap[key]

                if (bitmap == null) {
                    bitmap = decodeForView(key, pair.first.first, pair.first.second)
                    if (bitmap != null) {
                        bitmapCachesMap[key] = bitmap
                    }
                }

                bitmap?.let { b ->
                    withMain {
                        pair.second.first.imageBitmap(b)
                    }
                }
            }
            loopWorking = false
        }
    }

    private fun runIO(block: suspend CoroutineScope.() -> Unit): Job {
        return CoroutineScope(Dispatchers.IO).launch {
            block()
        }
    }

    private suspend fun withMain(block: suspend CoroutineScope.() -> Unit) {
        withContext(Dispatchers.Main) {
            block()
        }
    }

    fun decodeForView(
        path: String,
        targetWidth: Int,
        targetHeight: Int
    ): Bitmap? {

        val bounds = BitmapFactory.Options().apply {
            inJustDecodeBounds = true
        }

        BitmapFactory.decodeFile(path, bounds)

        var sample = 1

        while (
            bounds.outWidth / (sample * 2) >= targetWidth &&
            bounds.outHeight / (sample * 2) >= targetHeight
        ) {
            sample *= 2
        }

        val options = BitmapFactory.Options().apply {
            inSampleSize = sample
            inPreferredConfig = Bitmap.Config.RGB_565
        }

        return BitmapFactory.decodeFile(path, options)
    }
}
