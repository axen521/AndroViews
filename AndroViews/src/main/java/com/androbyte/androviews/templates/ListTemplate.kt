package com.androbyte.androviews.templates

import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.helpers.AndroViewListAdapterScope
import com.androbyte.androviews.types.AndroViewList

fun <T> AndroViewScope.List(
    items: List<T>,
    orientation: Orientation = Orientation.Vertical,
    modifier: AndroViewList.() -> Unit = {},
    itemContent: AndroViewScope.(item: T) -> Unit
): AndroViewList {
    val recyclerView = RecyclerView(context).apply {
        id = View.generateViewId()
        layoutManager = LinearLayoutManager(
            context,
            if (orientation == Orientation.Vertical) RecyclerView.VERTICAL else RecyclerView.HORIZONTAL,
            false
        )
    }

    val listAdapter = AndroViewListAdapterScope(items, theme, itemContent)
    recyclerView.adapter = listAdapter

    val newAndroView = AndroViewList(recyclerView)
    androView.addAndroView(newAndroView)
    newAndroView.modifier()
    return newAndroView
}
