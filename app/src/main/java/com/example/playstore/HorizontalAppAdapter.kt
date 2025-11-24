package com.example.playstore

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HorizontalAppAdapter(
    private val apps: List<App>
) : RecyclerView.Adapter<HorizontalAppAdapter.AppViewHolder>() {

    inner class AppViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon: View = itemView.findViewById(R.id.appIconHorizontal)
        val tvName: TextView = itemView.findViewById(R.id.tvAppNameHorizontal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app_horizontal, parent, false)
        return AppViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        val app = apps[position]

        holder.icon.setBackgroundColor(Color.parseColor(app.iconColor))
        holder.tvName.text = app.name
    }

    override fun getItemCount(): Int = apps.size
}