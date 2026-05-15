package com.kostku.app.ui.chat

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.kostku.app.data.model.ChatMessage
import com.kostku.app.databinding.ItemMessageIncomingBinding
import com.kostku.app.databinding.ItemMessageOutgoingBinding
import com.kostku.app.util.toTimeAgo

class MessageAdapter(private val myUserId: String) :
    ListAdapter<ChatMessage, RecyclerView.ViewHolder>(DiffCallback()) {

    companion object {
        const val TYPE_OUTGOING = 1
        const val TYPE_INCOMING = 2
    }

    override fun getItemViewType(position: Int): Int {
        return if (getItem(position).sender.id == myUserId) TYPE_OUTGOING else TYPE_INCOMING
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_OUTGOING) {
            val binding = ItemMessageOutgoingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            OutgoingViewHolder(binding)
        } else {
            val binding = ItemMessageIncomingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            IncomingViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val msg = getItem(position)
        when (holder) {
            is OutgoingViewHolder -> holder.bind(msg)
            is IncomingViewHolder -> holder.bind(msg)
        }
    }

    inner class OutgoingViewHolder(private val binding: ItemMessageOutgoingBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(msg: ChatMessage) {
            binding.tvMessage.text = msg.content
            binding.tvTime.text = msg.createdAt.toTimeAgo()
            binding.ivRead.setImageResource(
                if (msg.isRead) com.kostku.app.R.drawable.ic_read
                else com.kostku.app.R.drawable.ic_sent
            )
        }
    }

    inner class IncomingViewHolder(private val binding: ItemMessageIncomingBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(msg: ChatMessage) {
            binding.tvMessage.text = msg.content
            binding.tvTime.text = msg.createdAt.toTimeAgo()
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ChatMessage>() {
        override fun areItemsTheSame(oldItem: ChatMessage, newItem: ChatMessage) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: ChatMessage, newItem: ChatMessage) = oldItem == newItem
    }
}
