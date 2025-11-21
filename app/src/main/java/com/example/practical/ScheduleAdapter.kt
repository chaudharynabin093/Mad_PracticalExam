package com.example.practical

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class ScheduleAdapter(private val allItems: List<ScheduleItem>) :
    RecyclerView.Adapter<ScheduleAdapter.ScheduleViewHolder>() {

    private var filteredItems = allItems.toMutableList()
    private val expandedPositions = mutableSetOf<Int>()

    class ScheduleViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val timeText: TextView = view.findViewById(R.id.timeText)
        val titleText: TextView = view.findViewById(R.id.titleText)
        val categoryText: TextView = view.findViewById(R.id.categoryText)
        val detailsText: TextView = view.findViewById(R.id.detailsText)
        val expandIcon: ImageView = view.findViewById(R.id.expandIcon)
        val cardView: CardView = view.findViewById(R.id.scheduleCard)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScheduleViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_schedule, parent, false)
        return ScheduleViewHolder(view)
    }

    override fun onBindViewHolder(holder: ScheduleViewHolder, position: Int) {
        val item = filteredItems[position]

        holder.timeText.text = item.time
        holder.titleText.text = item.title
        holder.categoryText.text = item.category

        val isExpanded = expandedPositions.contains(position)

        if (item.details.isNotEmpty()) {
            holder.expandIcon.visibility = View.VISIBLE
            holder.detailsText.text = item.details

            if (isExpanded) {
                holder.detailsText.visibility = View.VISIBLE
                holder.expandIcon.rotation = 180f
            } else {
                holder.detailsText.visibility = View.GONE
                holder.expandIcon.rotation = 0f
            }

            holder.cardView.setOnClickListener {
                if (expandedPositions.contains(position)) {
                    expandedPositions.remove(position)
                } else {
                    expandedPositions.add(position)
                }
                notifyItemChanged(position)
            }
        } else {
            holder.expandIcon.visibility = View.GONE
            holder.detailsText.visibility = View.GONE
        }

        // Animate item appearance
        val animation = AnimationUtils.loadAnimation(holder.itemView.context, R.anim.item_fade_in)
        holder.itemView.startAnimation(animation)
    }

    override fun getItemCount() = filteredItems.size

    fun filter(category: String) {
        expandedPositions.clear()
        filteredItems.clear()

        if (category == "ALL") {
            filteredItems.addAll(allItems)
        } else {
            filteredItems.addAll(allItems.filter { it.category == category })
        }

        notifyDataSetChanged()
    }
}