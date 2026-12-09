package com.androbyte.androviews.androview

import android.view.ViewPropertyAnimator
import androidx.lifecycle.findViewTreeLifecycleOwner
import androidx.lifecycle.lifecycleScope
import com.androbyte.androviews.AndroView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

// --- Lifecycle ---
fun <T : AndroView> T.post(func: () -> Unit): AndroView {
    view.post { func() }
    return this
}

fun <T : AndroView> T.lifecycleScope(block: suspend CoroutineScope.() -> Unit): AndroView {
    lifecycleScope()?.launch(block = block)
    return this
}

fun <T : AndroView> T.lifecycleScope() = view.findViewTreeLifecycleOwner()?.lifecycleScope
