package com.kostku.app.ui.chat

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.kostku.app.R
import com.kostku.app.data.model.ChatRoom
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.databinding.FragmentChatListBinding
import com.kostku.app.databinding.ItemChatRoomBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toTimeAgo
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ChatListFragment : Fragment() {
    private var _binding: FragmentChatListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ChatListViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?) =
        FragmentChatListBinding.inflate(inflater, container, false).also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = ChatRoomAdapter { room ->
            val action = ChatListFragmentDirections.actionChatListToChatDetail(
                kostId = room.kost?.id ?: "",
                ownerId = room.participant.id,
                roomId = room.id
            )
            findNavController().navigate(action)
        }
        binding.rvChatRooms.layoutManager = LinearLayoutManager(context)
        binding.rvChatRooms.adapter = adapter
        viewModel.chatRooms.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    adapter.submitList(resource.data)
                    binding.tvEmpty.visibility = if (resource.data.isEmpty()) View.VISIBLE else View.GONE
                }
                is Resource.Error -> binding.progressBar.gone()
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}

// ── ADAPTER ──────────────────────────────────────────────────────────────────

class ChatRoomAdapter(private val onClick: (ChatRoom) -> Unit) :
    androidx.recyclerview.widget.ListAdapter<ChatRoom, ChatRoomAdapter.ViewHolder>(
        object : androidx.recyclerview.widget.DiffUtil.ItemCallback<ChatRoom>() {
            override fun areItemsTheSame(o: ChatRoom, n: ChatRoom) = o.id == n.id
            override fun areContentsTheSame(o: ChatRoom, n: ChatRoom) = o == n
        }
    ) {
    inner class ViewHolder(val binding: ItemChatRoomBinding) : androidx.recyclerview.widget.RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemChatRoomBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val room = getItem(position)
        holder.binding.apply {
            tvName.text = room.participant.name
            tvLastMessage.text = room.lastMessage?.content ?: "Mulai percakapan..."
            tvTime.text = room.updatedAt.toTimeAgo()
            if (room.unreadCount > 0) {
                tvUnread.visible(); tvUnread.text = room.unreadCount.toString()
            } else tvUnread.gone()
            if (room.kost != null) tvKostName.text = room.kost.title else tvKostName.gone()
            Glide.with(ivAvatar).load(room.participant.avatar).circleCrop()
                .placeholder(R.drawable.ic_person).into(ivAvatar)
            root.setOnClickListener { onClick(room) }
        }
    }
}

// ── VIEW MODEL ────────────────────────────────────────────────────────────────

@dagger.hilt.android.lifecycle.HiltViewModel
class ChatListViewModel @javax.inject.Inject constructor(
    private val api: KostKuApi
) : ViewModel() {
    private val _chatRooms = MutableLiveData<Resource<List<ChatRoom>>>()
    val chatRooms: LiveData<Resource<List<ChatRoom>>> = _chatRooms

    init {
        viewModelScope.launch {
            _chatRooms.value = Resource.Loading()
            try {
                val r = api.getChatRooms()
                _chatRooms.value = if (r.isSuccessful) Resource.Success(r.body()?.data ?: emptyList())
                else Resource.Error("Gagal memuat pesan")
            } catch (e: Exception) { _chatRooms.value = Resource.Error("Tidak ada koneksi") }
        }
    }
}
