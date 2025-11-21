package com.example.practical

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ReviewsAdapter(private val reviews: List<Review>) :
    RecyclerView.Adapter<ReviewsAdapter.ReviewViewHolder>() {

    class ReviewViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val avatarImage: ImageView = view.findViewById(R.id.reviewAvatar)
        val nameText: TextView = view.findViewById(R.id.reviewName)
        val commentText: TextView = view.findViewById(R.id.reviewComment)
        val starsLayout: LinearLayout = view.findViewById(R.id.starsLayout)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_review, parent, false)
        return ReviewViewHolder(view)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        val review = reviews[position]
        holder.nameText.text = review.name
        holder.commentText.text = review.comment

        // Clear previous stars
        holder.starsLayout.removeAllViews()

        // Add stars
        for (i in 1..5) {
            val starImage = ImageView(holder.itemView.context)
            val layoutParams = LinearLayout.LayoutParams(40, 40)
            layoutParams.setMargins(4, 0, 4, 0)
            starImage.layoutParams = layoutParams

            if (i <= review.rating) {
                starImage.setImageResource(R.drawable.ic_star_filled)
            } else {
                starImage.setImageResource(R.drawable.ic_star_empty)
            }

            holder.starsLayout.addView(starImage)
        }
    }

    override fun getItemCount() = reviews.size
}