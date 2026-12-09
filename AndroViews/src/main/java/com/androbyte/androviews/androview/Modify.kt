package com.androbyte.androviews.androview

import com.androbyte.androviews.AndroState
import com.androbyte.androviews.AndroView
import kotlinx.coroutines.CoroutineScope

fun <M,T : AndroView> T.modifyWithState(androState: AndroState<M>, modify: T.(M) -> Unit ): T {
    androState.use { lifecycleScope { this@modifyWithState.modify(it) } }
    return this
}
fun <M,T : AndroView> T.modifyWithState(androState: AndroState<M>, modify: suspend CoroutineScope.(T,M) -> Unit ): T {
    androState.use { lifecycleScope { modify(this@modifyWithState,it) } }
    return this
}