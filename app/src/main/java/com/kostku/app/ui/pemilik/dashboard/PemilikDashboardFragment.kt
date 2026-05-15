package com.kostku.app.ui.pemilik.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.kostku.app.R
import com.kostku.app.databinding.FragmentDashboardPemilikBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.toRupiahShort
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PemilikDashboardFragment : Fragment() {

    private var _binding: FragmentDashboardPemilikBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DashboardViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDashboardPemilikBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        // Quick action buttons
        binding.cardTambahKamar.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_kelola)
        }
        binding.cardDataPenyewa.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_penyewa)
        }
        binding.cardTagihan.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_pembayaran)
        }
        binding.cardPesan.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_inbox)
        }
        binding.cardUlasan.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_ulasan)
        }
        binding.cardPengaturan.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_pengaturan)
        }

        // Swipe to refresh
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadDashboard()
        }

    }

    private fun observeViewModel() {
        viewModel.dashboardStats.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visible()
                }
                is Resource.Success -> {
                    binding.progressBar.gone()
                    binding.swipeRefresh.isRefreshing = false
                    val stats = resource.data

                    binding.tvTotalKamar.text = stats.totalKamar.toString()
                    binding.tvKamarKosong.text = stats.kamarKosong.toString()
                    binding.tvTotalPenyewa.text = stats.totalPenyewa.toString()
                    binding.tvPendapatan.text = stats.pendapatanBulanIni.toRupiahShort()
                    binding.tvPendingTagihan.text = stats.pendingTagihan.toString()
                    binding.tvPesanBelumDibaca.text = stats.pesanBelumDibaca.toString()
                    binding.tvSurveiHariIni.text = stats.surveiHariIni.toString()
                    binding.tvOccupancyRate.text = "${stats.occupancyRate.toInt()}%"

                    // Update progress bar for occupancy
                    binding.occupancyProgress.progress = stats.occupancyRate.toInt()

                    // Alert badges
                    binding.badgePesan.visibleIf(stats.pesanBelumDibaca > 0)
                    binding.badgeTagihan.visibleIf(stats.pendingTagihan > 0)
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                    binding.swipeRefresh.isRefreshing = false
                    toast(resource.message)
                }
            }
        }

    }

    private fun View.visibleIf(condition: Boolean) {
        visibility = if (condition) View.VISIBLE else View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
