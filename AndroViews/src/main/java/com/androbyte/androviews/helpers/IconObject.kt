package com.androbyte.androviews.helpers

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.core.graphics.drawable.toBitmap
import android.graphics.drawable.Drawable as Drwbl
import java.io.File

sealed interface IconObject {
    data class Resource(val resId: Int) : IconObject
    data class Drawable(val drawable: Drwbl) : IconObject
    data class FileSource(val file: File) : IconObject
    data class Asset(val name: String) : IconObject
    data class ByteArray(val bytes: kotlin.ByteArray, val offset: Int, val length: Int) : IconObject

    // İhtiyaç duyulduğunda Bitmap'e çeviren fonksiyon
    fun loadBitmap(context: Context): Bitmap {
        return when (this) {
            is Resource -> BitmapFactory.decodeResource(context.resources, resId)
            is Drawable -> drawable.toBitmap()
            is FileSource -> BitmapFactory.decodeFile(file.path)
            is Asset -> BitmapFactory.decodeStream(context.assets.open(name))
            is ByteArray -> BitmapFactory.decodeByteArray(bytes,offset,length)
        }
    }
}