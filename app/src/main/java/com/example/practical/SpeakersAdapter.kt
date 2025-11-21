package com.example.practical

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SpeakersAdapter(private val speakers: List<Speaker>) :
    RecyclerView.Adapter<SpeakersAdapter.SpeakerViewHolder>() {

    class SpeakerViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val avatarImage: ImageView = view.findViewById(R.id.avatarImage)
        val nameText: TextView = view.findViewById(R.id.nameText)
        val titleText: TextView = view.findViewById(R.id.titleText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SpeakerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_speaker, parent, false)
        return SpeakerViewHolder(view)
    }

    override fun onBindViewHolder(holder: SpeakerViewHolder, position: Int) {
        val speaker = speakers[position]
        holder.nameText.text = speaker.name
        holder.titleText.text = speaker.title
        holder.avatarImage.setImageResource(speaker.imageRes)
    }

    override fun getItemCount() = speakers.size
}