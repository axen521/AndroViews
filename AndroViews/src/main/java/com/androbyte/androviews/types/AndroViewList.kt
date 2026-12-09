package com.androbyte.androviews.types

import androidx.recyclerview.widget.RecyclerView
import com.androbyte.androviews.AndroView
import com.androbyte.androviews.helpers.AndroViewListAdapterScope

class AndroViewList(override val view: RecyclerView) : AndroView(view) {
    fun <T> updateItems(newItems: List<T>) {
        val adapter = view.adapter
        if (adapter is AndroViewListAdapterScope<*>) {
            @Suppress("UNCHECKED_CAST")
            (adapter as AndroViewListAdapterScope<T>).updateItems(newItems)
        }
    }
}
