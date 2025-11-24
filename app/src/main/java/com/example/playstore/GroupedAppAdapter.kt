package com.example.playstore

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class GroupedAppAdapter(
    private val apps: List<App>
) : RecyclerView.Adapter<GroupedAppAdapter.GroupViewHolder>() {

    private val groupSize = 3
    private val groups = apps.chunked(groupSize)

    inner class GroupViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val container: LinearLayout = itemView.findViewById(R.id.appContainer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GroupViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app_group, parent, false)
        return GroupViewHolder(view)
    }

    override fun onBindViewHolder(holder: GroupViewHolder, position: Int) {
        val group = groups[position]
        holder.container.removeAllViews()

        for (app in group) {
            val appView = LayoutInflater.from(holder.itemView.context)
                .inflate(R.layout.item_app_vertical, holder.container, false)

            // Set data
            val icon: View = appView.findViewById(R.id.appIcon)
            val tvName: TextView = appView.findViewById(R.id.tvAppName)
            val tvCategory: TextView = appView.findViewById(R.id.tvAppCategory)
            val tvRating: TextView = appView.findViewById(R.id.tvAppRating)
            val tvSize: TextView = appView.findViewById(R.id.tvAppSize)

            icon.setBackgroundColor(Color.parseColor(app.iconColor))
            tvName.text = app.name
            tvCategory.text = app.category
            tvRating.text = app.rating
            tvSize.text = app.size

            holder.container.addView(appView)
        }
    }

    override fun getItemCount(): Int = groups.size
}