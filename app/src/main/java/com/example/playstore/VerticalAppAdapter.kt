package com.example.playstore

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VerticalAppAdapter(
    private val apps: List<App>
) : RecyclerView.Adapter<VerticalAppAdapter.AppViewHolder>() {

    inner class AppViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon: View = itemView.findViewById(R.id.appIcon)
        val tvName: TextView = itemView.findViewById(R.id.tvAppName)
        val tvCategory: TextView = itemView.findViewById(R.id.tvAppCategory)
        val tvRating: TextView = itemView.findViewById(R.id.tvAppRating)
        val tvSize: TextView = itemView.findViewById(R.id.tvAppSize)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app_vertical, parent, false)
        return AppViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        val app = apps[position]

        holder.icon.setBackgroundColor(Color.parseColor(app.iconColor))
        holder.tvName.text = app.name
        holder.tvCategory.text = app.category
        holder.tvRating.text = app.rating
        holder.tvSize.text = app.size
    }

    override fun getItemCount(): Int = apps.size
}
