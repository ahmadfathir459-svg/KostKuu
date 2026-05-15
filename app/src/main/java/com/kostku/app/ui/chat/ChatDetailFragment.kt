package com.kostku.app.ui.chat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.kostku.app.databinding.FragmentChatBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ChatDetailFragment : Fragment() {

    private var _binding: FragmentChatBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ChatViewModel by viewModels()
    private val args: ChatDetailFragmentArgs by navArgs()

    private lateinit var messageAdapter: MessageAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapter()
        setupUI()
        observeViewModel()
        viewModel.initChat(
            kostId = args.kostId,
            ownerId = args.ownerId,
            existingRoomId = args.roomId
        )
    }

    private fun setupAdapter() {
        messageAdapter = MessageAdapter(viewModel.myUserId)
        binding.rvMessages.apply {
            layoutManager = LinearLayoutManager(context).also { it.stackFromEnd = true }
            adapter = messageAdapter
        }
    }

    private fun setupUI() {
        binding.btnBack.setOnClickListener { findNavController().popBackStack() }

        binding.btnSend.setOnClickListener {
            val text = binding.etMessage.text.toString().trim()
            if (text.isNotEmpty()) {
                viewModel.sendMessage(text)
                binding.etMessage.text?.clear()
            }
        }

        // Share location
        binding.btnAttach.setOnClickListener {
            // Offer to share location or image
            showAttachmentOptions()
        }

        // Quick reply templates
        binding.chipHargaKamar.setOnClickListener { binding.etMessage.setText("Berapa harga kamarnya per bulan?") }
        binding.chipSurvei.setOnClickListener { binding.etMessage.setText("Saya mau jadwal survei, kapan bisa?") }
        binding.chipFasilitas.setOnClickListener { binding.etMessage.setText("Apa saja fasilitas yang tersedia?") }
    }

    private fun showAttachmentOptions() {
        val options = arrayOf("📍 Kirim Lokasi Saya", "🖼️ Kirim Foto")
        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("Lampiran")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> viewModel.sendLocation()
                    1 -> pickImage()
                }
            }.show()
    }

    private fun pickImage() {
        toast("Pilih foto dari galeri")
    }

    private fun observeViewModel() {
        viewModel.messages.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    messageAdapter.submitList(resource.data)
                    if (resource.data.isNotEmpty()) {
                        binding.rvMessages.smoothScrollToPosition(resource.data.size - 1)
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                    toast(resource.message)
                }
            }
        }

        viewModel.chatRoom.observe(viewLifecycleOwner) { room ->
            room?.let {
                binding.tvChatTitle.text = it.participant.name
                binding.tvChatSubtitle.text = it.participant.email
            }
        }

        viewModel.isTyping.observe(viewLifecycleOwner) { isTyping ->
            binding.tvTyping.visibility = if (isTyping) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        viewModel.disconnect()
        _binding = null
    }
}
