package com.kostku.app.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.kostku.app.databinding.FragmentKostDetailBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.toRupiah
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class KostDetailFragment : Fragment() {

    private var _binding: FragmentKostDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: KostDetailViewModel by viewModels()
    private val args: KostDetailFragmentArgs by navArgs()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentKostDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        observeViewModel()
        viewModel.loadDetail(args.kostId)
    }

    private fun setupUI() {
        binding.btnBack.setOnClickListener { findNavController().popBackStack() }

        binding.btnFavorite.setOnClickListener { viewModel.toggleFavorite() }

        binding.btnShare.setOnClickListener {
            val intent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(android.content.Intent.EXTRA_TEXT, "Lihat kost ini di KostKu!")
            }
            startActivity(android.content.Intent.createChooser(intent, "Bagikan via"))
        }

        binding.btnHubungiPemilik.setOnClickListener {
            viewModel.detail.value?.let { resource ->
                if (resource is Resource.Success) {
                    val ownerId = resource.data.kost.owner?.id ?: return@let
                    val kostId = resource.data.kost.id
                    val action = KostDetailFragmentDirections.actionDetailToChat(
                        kostId = kostId,
                        ownerId = ownerId,
                        roomId = ""
                    )
                    findNavController().navigate(action)
                }
            }
        }

        binding.btnJadwalSurvei.setOnClickListener {
            val action = KostDetailFragmentDirections.actionDetailToBooking(args.kostId)
            findNavController().navigate(action)
        }
    }

    private fun observeViewModel() {
        viewModel.detail.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visible()
                    binding.contentGroup.gone()
                }
                is Resource.Success -> {
                    binding.progressBar.gone()
                    binding.contentGroup.visible()
                    val detail = resource.data
                    val kost = detail.kost

                    binding.tvTitle.text = kost.title
                    binding.tvAddress.text = kost.address
                    binding.tvPrice.text = "${kost.price.toRupiah()}/bulan"
                    binding.tvRating.text = kost.rating.toString()
                    binding.tvReviewCount.text = "(${kost.reviewCount} ulasan)"
                    binding.tvDescription.text = kost.description
                    binding.tvType.text = kost.type.replaceFirstChar { it.uppercase() }
                    binding.tvSize.text = "${kost.size} m²"

                    // Facilities chips
                    binding.chipGroupFacilities.removeAllViews()
                    kost.facilities.forEach { facility ->
                        val chip = com.google.android.material.chip.Chip(requireContext()).apply {
                            text = facility
                            isCheckable = false
                        }
                        binding.chipGroupFacilities.addView(chip)
                    }

                    // Photos ViewPager
                    if (kost.photos.isNotEmpty()) {
                        val photoAdapter = PhotoPagerAdapter(kost.photos)
                        binding.viewPagerPhotos.adapter = photoAdapter
                        binding.dotsIndicator.attachTo(binding.viewPagerPhotos)
                    }

                    // Owner info
                    kost.owner?.let { owner ->
                        binding.tvOwnerName.text = owner.name
                        binding.tvOwnerResponseTime.text = "Respon: ${owner.responseTime}"
                        binding.tvOwnerOnline.visibility =
                            if (owner.isOnline) View.VISIBLE else View.GONE
                        Glide.with(binding.ivOwnerAvatar)
                            .load(owner.avatar)
                            .circleCrop()
                            .into(binding.ivOwnerAvatar)
                    }

                    // Video tour button
                    if (kost.videoUrl != null) {
                        binding.btnVideoTour.visible()
                        binding.btnVideoTour.setOnClickListener {
                            // Open video player
                            toast("Membuka video tur...")
                        }
                    } else {
                        binding.btnVideoTour.gone()
                    }

                    // Nearby places
                    if (detail.nearbyPlaces.isNotEmpty()) {
                        binding.rvNearby.adapter = NearbyPlaceAdapter(detail.nearbyPlaces)
                    }

                    // Similar kost
                    val similarAdapter = com.kostku.app.ui.home.KostAdapter { k ->
                        val action = KostDetailFragmentDirections.actionDetailToDetail(k.id)
                        findNavController().navigate(action)
                    }
                    binding.rvSimilar.adapter = similarAdapter
                    similarAdapter.submitList(detail.similarKost)
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                    toast(resource.message)
                }
            }
        }

        viewModel.isFavorite.observe(viewLifecycleOwner) { isFav ->
            binding.btnFavorite.setImageResource(
                if (isFav) com.kostku.app.R.drawable.ic_heart_filled
                else com.kostku.app.R.drawable.ic_heart_outline
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
