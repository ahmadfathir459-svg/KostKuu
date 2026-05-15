package com.kostku.app.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.kostku.app.R
import com.kostku.app.data.model.Kost
import com.kostku.app.databinding.ItemKostCardBinding
import com.kostku.app.util.toDistanceString
import com.kostku.app.util.toRupiahShort

class KostAdapter(
    private val onItemClick: (Kost) -> Unit
) : ListAdapter<Kost, KostAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemKostCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(kost: Kost) {
            binding.apply {
                tvTitle.text = kost.title
                tvPrice.text = "${kost.price.toRupiahShort()}/bulan"
                tvAddress.text = kost.address
                tvRating.text = kost.rating.toString()
                tvReviewCount.text = "(${kost.reviewCount})"
                tvType.text = kost.type.replaceFirstChar { it.uppercase() }

                kost.distance?.let {
                    tvDistance.text = it.toDistanceString()
                }

                tvType.setBackgroundResource(
                    when (kost.type) {
                        "putra" -> R.drawable.bg_badge_blue
                        "putri" -> R.drawable.bg_badge_pink
                        else -> R.drawable.bg_badge_green
                    }
                )

                // Load photo
                if (kost.photos.isNotEmpty()) {
                    Glide.with(ivKost)
                        .load(kost.photos.first())
                        .centerCrop()
                        .placeholder(R.drawable.placeholder_kost)
                        .into(ivKost)
                } else {
                    ivKost.setImageResource(R.drawable.placeholder_kost)
                }

                // Featured badge
                badgeFeatured.visibility = if (kost.isFeatured) android.view.View.VISIBLE else android.view.View.GONE

                // Availability indicator
                tvStatus.text = if (kost.isAvailable) "Tersedia" else "Penuh"
                tvStatus.setTextColor(
                    itemView.context.getColor(
                        if (kost.isAvailable) R.color.green_accent else R.color.red
                    )
                )

                root.setOnClickListener { onItemClick(kost) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemKostCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Kost>() {
        override fun areItemsTheSame(oldItem: Kost, newItem: Kost) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Kost, newItem: Kost) = oldItem == newItem
    }
}
