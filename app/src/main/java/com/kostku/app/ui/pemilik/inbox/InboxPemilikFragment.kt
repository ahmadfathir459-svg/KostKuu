package com.kostku.app.ui.pemilik.inbox

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.kostku.app.data.model.ChatRoom
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.databinding.FragmentInboxPemilikBinding
import com.kostku.app.ui.chat.ChatRoomAdapter
import com.kostku.app.util.*
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class InboxPemilikFragment : Fragment() {
    private var _binding: FragmentInboxPemilikBinding? = null
    private val binding get() = _binding!!
    private val viewModel: InboxPemilikViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?) =
        FragmentInboxPemilikBinding.inflate(inflater, container, false).also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = ChatRoomAdapter { room ->
            val action = InboxPemilikFragmentDirections.actionInboxToChat(
                kostId = room.kost?.id ?: "",
                ownerId = room.participant.id,
                roomId = room.id
            )
            findNavController().navigate(action)
        }
        binding.rvInbox.layoutManager = LinearLayoutManager(context)
        binding.rvInbox.adapter = adapter
        binding.swipeRefresh.setOnRefreshListener { viewModel.load() }
        viewModel.rooms.observe(viewLifecycleOwner) { r ->
            when (r) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    binding.swipeRefresh.isRefreshing = false
                    adapter.submitList(r.data)
                    binding.tvEmpty.visibility = if (r.data.isEmpty()) View.VISIBLE else View.GONE
                    val unread = r.data.sumOf { it.unreadCount }
                    binding.tvUnreadCount.text = if (unread > 0) "$unread pesan belum dibaca" else "Semua pesan sudah dibaca"
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                    binding.swipeRefresh.isRefreshing = false
                }
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}

@HiltViewModel
class InboxPemilikViewModel @Inject constructor(private val api: KostKuApi) : ViewModel() {
    private val _rooms = MutableLiveData<Resource<List<ChatRoom>>>()
    val rooms: LiveData<Resource<List<ChatRoom>>> = _rooms

    init { load() }

    fun load() {
        viewModelScope.launch {
            _rooms.value = Resource.Loading()
            try {
                val r = api.getChatRooms()
                _rooms.value = if (r.isSuccessful) Resource.Success(r.body()?.data ?: emptyList())
                else Resource.Error("Gagal memuat inbox")
            } catch (e: Exception) { _rooms.value = Resource.Error("Tidak ada koneksi") }
        }
    }
}
