package com.example.playstore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SectionAdapter(
    private val sections: List<Section>
) : RecyclerView.Adapter<SectionAdapter.SectionViewHolder>() {

    inner class SectionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvSectionTitle)
        val tvSubtitle: TextView = itemView.findViewById(R.id.tvSectionSubtitle)
        val rvApps: RecyclerView = itemView.findViewById(R.id.rvApps)
        val ivMore: ImageView = itemView.findViewById(R.id.ivMore)
        val ivArrow: ImageView = itemView.findViewById(R.id.ivArrow)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SectionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_section, parent, false)
        return SectionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SectionViewHolder, position: Int) {
        val section = sections[position]

        holder.tvTitle.text = section.title

        if (section.subtitle.isNotEmpty()) {
            holder.tvSubtitle.visibility = View.VISIBLE
            holder.tvSubtitle.text = section.subtitle
            holder.ivMore.visibility = View.VISIBLE
        } else {
            holder.tvSubtitle.visibility = View.GONE
            holder.ivMore.visibility = View.GONE
        }

        if (section.isHorizontal) {
            holder.ivArrow.visibility = View.VISIBLE
            holder.rvApps.layoutManager = LinearLayoutManager(
                holder.itemView.context,
                LinearLayoutManager.HORIZONTAL,
                false
            )

            if (section.isGrouped) {
                holder.ivArrow.visibility = View.GONE
                holder.rvApps.adapter = GroupedAppAdapter(section.apps)
            } else {
                holder.rvApps.adapter = HorizontalAppAdapter(section.apps)
            }
        } else {
            holder.ivArrow.visibility = View.GONE
            holder.rvApps.layoutManager = LinearLayoutManager(holder.itemView.context)
            holder.rvApps.adapter = VerticalAppAdapter(section.apps)
        }
    }

    override fun getItemCount(): Int = sections.size
}