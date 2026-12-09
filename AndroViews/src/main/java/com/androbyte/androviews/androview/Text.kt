package com.androbyte.androviews.androview

import android.view.View
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.types.TextAlignments

// --- Text Alignment ---
fun <T : AndroView> T.textAlignment(alignment: TextAlignments): AndroView {
    val alignmentInt = when (alignment) {
        TextAlignments.Center -> View.TEXT_ALIGNMENT_CENTER
        TextAlignments.Gravity -> View.TEXT_ALIGNMENT_GRAVITY
        TextAlignments.Inherit -> View.TEXT_ALIGNMENT_INHERIT
        TextAlignments.TextStart -> View.TEXT_ALIGNMENT_TEXT_START
        TextAlignments.TextEnd -> View.TEXT_ALIGNMENT_TEXT_END
        TextAlignments.ViewStart -> View.TEXT_ALIGNMENT_VIEW_START
        TextAlignments.ViewEnd -> View.TEXT_ALIGNMENT_VIEW_END
    }
    view.textAlignment = alignmentInt
    return this
}