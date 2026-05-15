package com.kostku.app.ui.home

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.kostku.app.R
import com.kostku.app.databinding.FragmentHomeBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModels()

    private lateinit var featuredAdapter: KostAdapter
    private lateinit var nearbyAdapter: KostAdapter

    private val locationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true
        if (granted) viewModel.fetchLocation(requireContext())
        else viewModel.loadFeatured()
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapters()
        setupUI()
        observeViewModel()
        checkLocationPermission()
    }

    private fun setupAdapters() {
        featuredAdapter = KostAdapter { kost ->
            val action = HomeFragmentDirections.actionHomeToKostDetail(kost.id)
            findNavController().navigate(action)
        }
        nearbyAdapter = KostAdapter { kost ->
            val action = HomeFragmentDirections.actionHomeToKostDetail(kost.id)
            findNavController().navigate(action)
        }

        binding.rvFeatured.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            adapter = featuredAdapter
        }
        binding.rvNearby.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            adapter = nearbyAdapter
        }
    }

    private fun setupUI() {
        // Search bar click
        binding.searchBar.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_search)
        }

        // Notification icon
        binding.btnNotification.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_notification)
        }

        // Lihat semua featured
        binding.tvLihatSemuaFeatured.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_search)
        }

        // Lihat semua nearby
        binding.tvLihatSemuaNearby.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_search)
        }

        // Swipe refresh
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refresh()
        }

        // Category chips
        setupCategoryChips()
    }

    private fun setupCategoryChips() {
        val chips = listOf(
            binding.chipSemua to "",
            binding.chipMurah to "cheap",
            binding.chipDekat to "nearby",
            binding.chipBaru to "new"
        )
        chips.forEach { (chip, type) ->
            chip.setOnClickListener {
                chips.forEach { (c, _) -> c.isChecked = false }
                chip.isChecked = true
                viewModel.filterByCategory(type)
            }
        }
    }

    private fun observeViewModel() {
        viewModel.featuredKost.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.shimmerFeatured.startShimmer()
                is Resource.Success -> {
                    binding.shimmerFeatured.stopShimmer()
                    binding.shimmerFeatured.gone()
                    binding.rvFeatured.visible()
                    featuredAdapter.submitList(resource.data)
                }
                is Resource.Error -> {
                    binding.shimmerFeatured.stopShimmer()
                    toast(resource.message)
                }
            }
        }

        viewModel.nearbyKost.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.shimmerNearby.startShimmer()
                is Resource.Success -> {
                    binding.shimmerNearby.stopShimmer()
                    binding.shimmerNearby.gone()
                    binding.rvNearby.visible()
                    nearbyAdapter.submitList(resource.data)
                    binding.swipeRefresh.isRefreshing = false
                }
                is Resource.Error -> {
                    binding.shimmerNearby.stopShimmer()
                    binding.swipeRefresh.isRefreshing = false
                }
            }
        }

        viewModel.userName.observe(viewLifecycleOwner) { name ->
            binding.tvGreeting.text = "Halo, $name 👋"
        }

        viewModel.unreadNotifCount.observe(viewLifecycleOwner) { count ->
            binding.badgeNotif.visibilityAndCount(count)
        }
    }

    private fun View.visibilityAndCount(count: Int) {
        visibility = if (count > 0) View.VISIBLE else View.GONE
        if (this is android.widget.TextView) text = if (count > 9) "9+" else count.toString()
    }

    private fun checkLocationPermission() {
        val fineGranted = ContextCompat.checkSelfPermission(
            requireContext(), Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (fineGranted) {
            viewModel.fetchLocation(requireContext())
        } else {
            locationPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
