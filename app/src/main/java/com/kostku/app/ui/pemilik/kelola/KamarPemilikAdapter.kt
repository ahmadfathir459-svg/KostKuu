package com.kostku.app.ui.pemilik.kelola

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.kostku.app.R
import com.kostku.app.data.model.Kost
import com.kostku.app.databinding.ItemKamarPemilikBinding
import com.kostku.app.util.toRupiahShort

class KamarPemilikAdapter(
    private val onEdit: (Kost) -> Unit,
    private val onToggleStatus: (Kost) -> Unit,
    private val onDelete: (Kost) -> Unit
) : ListAdapter<Kost, KamarPemilikAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemKamarPemilikBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(kost: Kost) {
            binding.tvTitle.text = kost.title
            binding.tvPrice.text = "${kost.price.toRupiahShort()}/bulan"
            binding.tvType.text = kost.type.replaceFirstChar { it.uppercase() }
            binding.tvSize.text = "${kost.size} m²"
            binding.tvRating.text = "⭐ ${kost.rating}"
            binding.tvReviews.text = "(${kost.reviewCount})"

            val isAvailable = kost.isAvailable
            binding.switchStatus.isChecked = isAvailable
            binding.tvStatusLabel.text = if (isAvailable) "Tersedia" else "Penuh"
            binding.tvStatusLabel.setTextColor(
                itemView.context.getColor(if (isAvailable) R.color.green_accent else R.color.red)
            )

            if (kost.photos.isNotEmpty()) {
                Glide.with(binding.ivPhoto).load(kost.photos.first())
                    .centerCrop().placeholder(R.drawable.placeholder_kost).into(binding.ivPhoto)
            }

            binding.switchStatus.setOnCheckedChangeListener { _, _ -> onToggleStatus(kost) }
            binding.btnEdit.setOnClickListener { onEdit(kost) }
            binding.btnDelete.setOnClickListener { onDelete(kost) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemKamarPemilikBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(getItem(position))

    class DiffCallback : DiffUtil.ItemCallback<Kost>() {
        override fun areItemsTheSame(o: Kost, n: Kost) = o.id == n.id
        override fun areContentsTheSame(o: Kost, n: Kost) = o == n
    }
}
