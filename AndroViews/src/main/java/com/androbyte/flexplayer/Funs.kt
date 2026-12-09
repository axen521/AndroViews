package com.androbyte.flexplayer

import androidx.activity.ComponentActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

fun ComponentActivity.createFlexPlayer(): FlexPlayer {
    val flexPlayer = FlexPlayer(this)
    flexPlayer.bindToLifeCycle(this)
    return flexPlayer
}

fun delayFps(int: Int):Long{
    val fps= 1F/int
    return (fps*1000).toLong()
}

internal fun runIO(block: suspend CoroutineScope.() -> Unit): Job {
    return CoroutineScope(Dispatchers.IO).launch {
        block()
    }
}
internal fun runMain(block: suspend CoroutineScope.() -> Unit): Job {
    return CoroutineScope(Dispatchers.Main).launch {
        block()
    }
}
internal suspend fun withIO(block: suspend CoroutineScope.() -> Unit) {
    withContext(Dispatchers.IO) {
        block()
    }
}
internal suspend fun withMain(block: suspend CoroutineScope.() -> Unit) {
    withContext(Dispatchers.Main) {
        block()
    }
}