package com.kostku.app.ui.favorite

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.kostku.app.databinding.FragmentFavoriteBinding
import com.kostku.app.ui.home.KostAdapter
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FavoriteFragment : Fragment() {
    private var _binding: FragmentFavoriteBinding? = null
    private val binding get() = _binding!!
    private val viewModel: FavoriteViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?) =
        FragmentFavoriteBinding.inflate(inflater, container, false).also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = KostAdapter { kost ->
            findNavController().navigate(
                com.kostku.app.R.id.kostDetailFragment,
                android.os.Bundle().apply { putString("kostId", kost.id) }
            )
        }
        binding.rvFavorites.layoutManager = LinearLayoutManager(context)
        binding.rvFavorites.adapter = adapter
        viewModel.favorites.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    adapter.submitList(resource.data)
                    binding.tvEmpty.visibility = if (resource.data.isEmpty()) View.VISIBLE else View.GONE
                }
                is Resource.Error -> { binding.progressBar.gone(); toast(resource.message) }
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
