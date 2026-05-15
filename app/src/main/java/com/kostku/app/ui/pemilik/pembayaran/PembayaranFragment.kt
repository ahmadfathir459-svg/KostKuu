package com.kostku.app.ui.pemilik.pembayaran

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.kostku.app.databinding.FragmentPembayaranBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PembayaranFragment : Fragment() {

    private var _binding: FragmentPembayaranBinding? = null
    private val binding get() = _binding!!
    private val viewModel: PembayaranViewModel by viewModels()
    private lateinit var tagihanAdapter: TagihanAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPembayaranBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapter()
        setupUI()
        observeViewModel()
    }

    private fun setupAdapter() {
        tagihanAdapter = TagihanAdapter(
            onTandaiLunas = { tagihan -> viewModel.tandaiLunas(tagihan.id) },
            onKirimTagihan = { tagihan -> viewModel.kirimTagihan(tagihan.id) }
        )
        binding.rvTagihan.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = tagihanAdapter
        }
    }

    private fun setupUI() {
        // Filter tabs
        binding.tabAll.setOnClickListener { viewModel.loadTagihan("all") }
        binding.tabBelumLunas.setOnClickListener { viewModel.loadTagihan("unpaid") }
        binding.tabLunas.setOnClickListener { viewModel.loadTagihan("paid") }
        binding.tabJatuhTempo.setOnClickListener { viewModel.loadTagihan("overdue") }

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadTagihan()
        }

        // Export button
        binding.btnExport.setOnClickListener {
            toast("Menggenerate laporan PDF...")
            viewModel.exportLaporan()
        }
    }

    private fun observeViewModel() {
        viewModel.tagihan.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    binding.swipeRefresh.isRefreshing = false
                    if (resource.data.isEmpty()) {
                        binding.tvEmpty.visible()
                        binding.rvTagihan.gone()
                    } else {
                        binding.tvEmpty.gone()
                        binding.rvTagihan.visible()
                        tagihanAdapter.submitList(resource.data)
                    }
                    // Summary counts
                    val unpaid = resource.data.count { it.status == "unpaid" || it.status == "overdue" }
                    val paid = resource.data.count { it.status == "paid" }
                    binding.tvSummary.text = "$paid lunas · $unpaid belum dibayar"
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                    binding.swipeRefresh.isRefreshing = false
                    toast(resource.message)
                }
            }
        }

        viewModel.actionResult.observe(viewLifecycleOwner) { message ->
            toast(message)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
