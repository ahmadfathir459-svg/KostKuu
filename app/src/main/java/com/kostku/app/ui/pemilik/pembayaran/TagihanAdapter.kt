package com.kostku.app.ui.pemilik.pembayaran

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.kostku.app.R
import com.kostku.app.data.model.Tagihan
import com.kostku.app.databinding.ItemTagihanBinding
import com.kostku.app.util.toRupiah

class TagihanAdapter(
    private val onTandaiLunas: (Tagihan) -> Unit,
    private val onKirimTagihan: (Tagihan) -> Unit
) : ListAdapter<Tagihan, TagihanAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemTagihanBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(tagihan: Tagihan) {
            binding.tvPenyewaName.text = tagihan.penyewa.user.name
            binding.tvRoomNumber.text = "Kamar ${tagihan.penyewa.roomNumber}"
            binding.tvAmount.text = tagihan.amount.toRupiah()
            binding.tvMonth.text = "${tagihan.month} ${tagihan.year}"
            binding.tvDueDate.text = "Jatuh Tempo: ${tagihan.dueDate}"

            val (statusText, statusColor) = when (tagihan.status) {
                "paid" -> "✅ Lunas" to R.color.green_accent
                "overdue" -> "🔴 Jatuh Tempo" to R.color.red
                else -> "⏳ Belum Lunas" to R.color.orange
            }
            binding.tvStatus.text = statusText
            binding.tvStatus.setTextColor(ContextCompat.getColor(itemView.context, statusColor))

            // Show/hide action buttons
            if (tagihan.status != "paid") {
                binding.btnTandaiLunas.visibility = android.view.View.VISIBLE
                binding.btnKirimTagihan.visibility = android.view.View.VISIBLE
                binding.btnTandaiLunas.setOnClickListener { onTandaiLunas(tagihan) }
                binding.btnKirimTagihan.setOnClickListener { onKirimTagihan(tagihan) }
            } else {
                binding.btnTandaiLunas.visibility = android.view.View.GONE
                binding.btnKirimTagihan.visibility = android.view.View.GONE
            }

            // Payment proof badge
            binding.tvPaymentProof.visibility = if (tagihan.paymentProof != null)
                android.view.View.VISIBLE else android.view.View.GONE
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTagihanBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(getItem(position))

    class DiffCallback : DiffUtil.ItemCallback<Tagihan>() {
        override fun areItemsTheSame(oldItem: Tagihan, newItem: Tagihan) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Tagihan, newItem: Tagihan) = oldItem == newItem
    }
}
