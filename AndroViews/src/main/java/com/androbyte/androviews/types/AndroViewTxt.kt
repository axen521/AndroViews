package com.androbyte.androviews.types

import android.content.ClipData
import android.content.ClipDescription
import android.content.ClipboardManager
import android.content.Context
import android.graphics.Paint
import android.graphics.Typeface
import android.os.Build
import android.os.PersistableBundle
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.res.ResourcesCompat
import com.androbyte.androviews.SpToPx
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.FloatValue
import com.androbyte.androviews.sp

class AndroViewTxt(override val view: TextView) : AndroView(view) {
    fun text(str: String): AndroViewTxt {
        view.text = str
        return this
    }

    fun text(): String = view.text.toString()

    fun textColor(color: Int): AndroViewTxt {
        view.setTextColor(color)
        return this
    }

    fun gravity(gravity: Int): AndroViewTxt {
        view.gravity = gravity
        return this
    }


    fun textSize(sp: FloatValue): AndroViewTxt { view.textSize = sp.Get(context).getPx();return this }

    fun textFont(resId: Int): AndroViewTxt {
        val font = ResourcesCompat.getFont(view.context, resId)
        view.typeface = font
        return this
    }

    fun maxLines(lines: Int): AndroViewTxt {
        view.maxLines = lines
        return this
    }

    fun copyToClip(label: String = "") {
        val clip = ClipData.newPlainText(label, text())
        val extras = PersistableBundle().apply {
            if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.TIRAMISU) {
                putBoolean("android.content.extra.IS_SENSITIVE", true)
            } else {
                putBoolean(ClipDescription.EXTRA_IS_SENSITIVE, true)
            }
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            clip.description.extras = extras
        }
        val clipboard = view.context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(clip)
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.S_V2) {
            Toast.makeText(view.context, "Metin kopyalandı!", Toast.LENGTH_SHORT).show()
        }
    }

    fun bold(): AndroViewTxt {
        view.setTypeface(view.typeface, Typeface.BOLD)
        return this
    }

    fun italic(): AndroViewTxt {
        view.setTypeface(view.typeface, Typeface.ITALIC)
        return this
    }

    fun strikeThrough(): AndroViewTxt {
        view.paintFlags = view.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        return this
    }

}

object Typography {
    var titleLarge: FloatValue = 22f.sp()
    var titleMedium: FloatValue = 16f.sp()
    var bodyLarge: FloatValue = 14f.sp()
    var bodySmall: FloatValue = 12f.sp()
}