package com.androbyte.androviews.helpers

import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.recyclerview.widget.RecyclerView
import com.androbyte.androviews.AndroViewScope
import com.androbyte.androviews.Theme
import com.androbyte.androviews.createRoot
import com.androbyte.androviews.toScope

class AndroViewListAdapterScope<T>(
    var items: List<T>,
    private val theme: Theme,
    private val itemContent: AndroViewScope.(item: T) -> Unit
) : RecyclerView.Adapter<AndroViewListAdapterScope.ViewHolder>() {

    class ViewHolder(val frame: FrameLayout, val frameBranch: AndroViewScope) : RecyclerView.ViewHolder(frame)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val frame = FrameLayout(parent.context).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }
        val root = frame.createRoot(theme)
        val branch = root.toScope(theme)

        return ViewHolder(frame,branch)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        (holder.frameBranch.androView.view).removeAllViews()
        val item = items[position]
        holder.frameBranch.itemContent(item)
    }
    fun updateItems(newItems: List<T>) { this.items = newItems ;notifyDataSetChanged()} // Veya notifyItemRangeChanged }
    override fun getItemCount(): Int = items.size
}