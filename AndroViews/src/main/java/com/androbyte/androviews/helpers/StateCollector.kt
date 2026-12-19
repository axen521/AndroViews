package com.androbyte.androviews.helpers

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.androbyte.androviews.AndroState
import com.androbyte.androviews.androStateOf
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class StateCollector : ViewModel() {
    private val statesMap = mutableMapOf<Int, State<Any>>()
    private val activeJobs = mutableMapOf<Int, Job>()

    @Suppress("UNCHECKED_CAST")
    fun <T> createState(id: Int, initialValue: T, recipe: suspend () -> T): AndroState<T> {
        val existing = statesMap[id]
        if (existing != null) {
            return existing.androState as AndroState<T>
        }

        val androState = androStateOf(initialValue)
        statesMap[id] = State(
            androState = androState as AndroState<Any>,
            recipe = { recipe() as Any }
        )

        val job = this.viewModelScope.launch {
            val initialValue = recipe()
            androState.value = initialValue as Any
        }
        activeJobs[id] = job
        return androState
    }

    fun refresh(id: Int) {
        val entry = statesMap[id] ?: return

        activeJobs[id]?.cancel()

        activeJobs[id] = this.viewModelScope.launch {
            val newValue = entry.recipe()
            entry.androState.value = newValue
        }
    }
}

internal data class State<T>(
    val androState: AndroState<T>,
    val recipe: suspend () -> T
)