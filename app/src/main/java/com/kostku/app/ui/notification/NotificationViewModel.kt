package com.kostku.app.ui.notification

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.kostku.app.data.model.Notification
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.databinding.ItemNotificationBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.toTimeAgo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotificationViewModel @Inject constructor(private val api: KostKuApi) : ViewModel() {
    private val _notifications = MutableLiveData<Resource<List<Notification>>>()
    val notifications: LiveData<Resource<List<Notification>>> = _notifications

    init { load() }

    private fun load() {
        viewModelScope.launch {
            _notifications.value = Resource.Loading()
            try {
                val r = api.getNotifications()
                _notifications.value = if (r.isSuccessful) Resource.Success(r.body()?.data ?: emptyList())
                else Resource.Error("Gagal memuat notifikasi")
            } catch (e: Exception) { _notifications.value = Resource.Error("Tidak ada koneksi") }
        }
    }

    fun markAllRead() {
        viewModelScope.launch {
            try { api.markAllRead(); load() } catch (_: Exception) {}
        }
    }
}

class NotificationAdapter : ListAdapter<Notification, NotificationAdapter.VH>(
    object : DiffUtil.ItemCallback<Notification>() {
        override fun areItemsTheSame(o: Notification, n: Notification) = o.id == n.id
        override fun areContentsTheSame(o: Notification, n: Notification) = o == n
    }
) {
    inner class VH(val binding: ItemNotificationBinding) : RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemNotificationBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    override fun onBindViewHolder(holder: VH, position: Int) {
        val n = getItem(position)
        holder.binding.tvTitle.text = n.title
        holder.binding.tvBody.text = n.body
        holder.binding.tvTime.text = n.createdAt.toTimeAgo()
        val emoji = when (n.type) {
            "chat" -> "💬"; "booking" -> "📅"; "payment" -> "💰"; "promo" -> "🎉"; else -> "🔔"
        }
        holder.binding.tvEmoji.text = emoji
        holder.binding.root.alpha = if (n.isRead) 0.6f else 1.0f
    }
}
