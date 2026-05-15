package com.kostku.app.ui.pemilik.kelola

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.kostku.app.R
import com.kostku.app.databinding.FragmentKelolaKamarBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class KelolaKamarFragment : Fragment() {
    private var _binding: FragmentKelolaKamarBinding? = null
    private val binding get() = _binding!!
    private val viewModel: KelolaKamarViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?) =
        FragmentKelolaKamarBinding.inflate(inflater, container, false).also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = KamarPemilikAdapter(
            onEdit = { kost ->
                val bundle = android.os.Bundle().apply { putString("kamarId", kost.id) }
                findNavController().navigate(R.id.action_kelola_to_form, bundle)
            },
            onToggleStatus = { kost -> viewModel.toggleStatus(kost.id, !kost.isAvailable) },
            onDelete = { kost ->
                androidx.appcompat.app.AlertDialog.Builder(requireContext())
                    .setTitle("Hapus Kamar")
                    .setMessage("Yakin hapus ${kost.title}?")
                    .setPositiveButton("Hapus") { _, _ -> viewModel.deleteKamar(kost.id) }
                    .setNegativeButton("Batal", null).show()
            }
        )
        binding.rvKamar.layoutManager = LinearLayoutManager(context)
        binding.rvKamar.adapter = adapter
        binding.fabTambah.setOnClickListener {
            findNavController().navigate(R.id.action_kelola_to_form)
        }
        binding.swipeRefresh.setOnRefreshListener { viewModel.load() }
        viewModel.kamarList.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    binding.swipeRefresh.isRefreshing = false
                    adapter.submitList(resource.data)
                    binding.tvEmpty.visibility = if (resource.data.isEmpty()) View.VISIBLE else View.GONE
                    binding.tvCount.text = "${resource.data.size} kamar terdaftar"
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                    binding.swipeRefresh.isRefreshing = false
                    toast(resource.message)
                }
            }
        }
        viewModel.actionResult.observe(viewLifecycleOwner) { msg -> if (msg.isNotBlank()) toast(msg) }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
