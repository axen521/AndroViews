package com.androbyte.ktfiletools.coroutinefuns

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

fun runIO(block: suspend CoroutineScope.() -> Unit): Job {
    return CoroutineScope(Dispatchers.IO).launch {
        block()
    }
}
fun runMain(block: suspend CoroutineScope.() -> Unit): Job {
    return CoroutineScope(Dispatchers.Main).launch {
        block()
    }
}

fun runDefault(block: suspend CoroutineScope.() -> Unit): Job {
    return CoroutineScope(Dispatchers.Default).launch {
        block()
    }
}

suspend fun withIO(block: suspend CoroutineScope.() -> Unit) {
    withContext(Dispatchers.IO) {
        block()
    }
}
suspend fun withMain(block: suspend CoroutineScope.() -> Unit) {
    withContext(Dispatchers.Main) {
        block()
    }
}

suspend fun withDefault(block: suspend CoroutineScope.() -> Unit) {
    withContext(Dispatchers.Default) {
        block()
    }
}

