package com.kostku.app.ui.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.kostku.app.databinding.FragmentSearchBinding
import com.kostku.app.databinding.BottomSheetFilterBinding
import com.kostku.app.ui.home.KostAdapter
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SearchViewModel by viewModels()

    private lateinit var kostAdapter: KostAdapter
    private var viewMode = "list" // list / grid / map

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapter()
        setupUI()
        observeViewModel()
    }

    private fun setupAdapter() {
        kostAdapter = KostAdapter { kost ->
            val action = SearchFragmentDirections.actionSearchToKostDetail(kost.id)
            findNavController().navigate(action)
        }
        binding.rvResults.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = kostAdapter
        }
    }

    private fun setupUI() {
        // Back button
        binding.btnBack.setOnClickListener { findNavController().popBackStack() }

        // Search input
        binding.etSearch.doAfterTextChanged { text ->
            viewModel.updateQuery(text.toString())
        }

        // Filter button
        binding.btnFilter.setOnClickListener { showFilterBottomSheet() }

        // Sort button
        binding.btnSort.setOnClickListener { showSortDialog() }

        // View mode toggle
        binding.btnViewList.setOnClickListener { setViewMode("list") }
        binding.btnViewGrid.setOnClickListener { setViewMode("grid") }
        binding.btnViewMap.setOnClickListener { setViewMode("map") }

        // Auto-focus search
        binding.etSearch.requestFocus()
    }

    private fun setViewMode(mode: String) {
        viewMode = mode
        binding.btnViewList.isSelected = mode == "list"
        binding.btnViewGrid.isSelected = mode == "grid"
        binding.btnViewMap.isSelected = mode == "map"

        if (mode == "map") {
            binding.rvResults.gone()
            binding.mapContainer.visible()
        } else {
            binding.rvResults.visible()
            binding.mapContainer.gone()
            val cols = if (mode == "grid") 2 else 1
            binding.rvResults.layoutManager =
                androidx.recyclerview.widget.GridLayoutManager(context, cols)
        }
    }

    private fun showFilterBottomSheet() {
        val dialog = BottomSheetDialog(requireContext())
        val bsBinding = BottomSheetFilterBinding.inflate(layoutInflater)
        dialog.setContentView(bsBinding.root)

        // Setup filter UI
        bsBinding.btnApplyFilter.setOnClickListener {
            val minPrice = bsBinding.etMinPrice.text.toString().toLongOrNull() ?: 0L
            val maxPrice = bsBinding.etMaxPrice.text.toString().toLongOrNull() ?: 5_000_000L
            val type = when {
                bsBinding.rbPutra.isChecked -> "putra"
                bsBinding.rbPutri.isChecked -> "putri"
                bsBinding.rbCampur.isChecked -> "campur"
                else -> "all"
            }
            val facilities = mutableListOf<String>().apply {
                if (bsBinding.cbAC.isChecked) add("AC")
                if (bsBinding.cbWifi.isChecked) add("WiFi")
                if (bsBinding.cbKmDalam.isChecked) add("KM Dalam")
                if (bsBinding.cbParkir.isChecked) add("Parkir")
                if (bsBinding.cbDapur.isChecked) add("Dapur")
            }
            viewModel.applyFilter(minPrice, maxPrice, type, facilities)
            dialog.dismiss()
        }

        bsBinding.btnResetFilter.setOnClickListener {
            viewModel.resetFilter()
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun showSortDialog() {
        val options = arrayOf("Terdekat", "Termurah", "Terbaru", "Rating Tertinggi")
        val keys = arrayOf("nearest", "cheapest", "newest", "rating")

        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("Urutkan berdasarkan")
            .setItems(options) { _, which ->
                viewModel.updateSort(keys[which])
            }
            .show()
    }

    private fun observeViewModel() {
        viewModel.searchResults.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visible()
                    binding.tvNoResult.gone()
                }
                is Resource.Success -> {
                    binding.progressBar.gone()
                    if (resource.data.isEmpty()) {
                        binding.tvNoResult.visible()
                        binding.rvResults.gone()
                    } else {
                        binding.tvNoResult.gone()
                        binding.rvResults.visible()
                        kostAdapter.submitList(resource.data)
                    }
                    binding.tvResultCount.text = "${resource.data.size} kost ditemukan"
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                    toast(resource.message)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
