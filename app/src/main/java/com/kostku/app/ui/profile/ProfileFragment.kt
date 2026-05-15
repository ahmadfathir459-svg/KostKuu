package com.kostku.app.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.bumptech.glide.Glide
import com.kostku.app.R
import com.kostku.app.databinding.FragmentProfileBinding
import com.kostku.app.ui.auth.AuthActivity
import com.kostku.app.util.Resource
import com.kostku.app.util.toast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ProfileViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?) =
        FragmentProfileBinding.inflate(inflater, container, false).also { _binding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        observeViewModel()
        viewModel.loadProfile()
    }

    private fun setupUI() {
        binding.ivAvatar.setOnClickListener {
            openEditProfil()
        }

        binding.menuEditProfil.setOnClickListener { openEditProfil() }
        binding.menuUbahPassword.setOnClickListener { openUbahPassword() }
        binding.menuRiwayatSurvei.setOnClickListener { toast("Riwayat Survei") }
        binding.menuFavorit.setOnClickListener { toast("Kost Favorit") }
        binding.menuNotifikasi.setOnClickListener { toast("Pengaturan Notifikasi") }
        binding.menuBantuan.setOnClickListener { toast("Pusat Bantuan") }
        binding.menuTentang.setOnClickListener { toast("Tentang KostKu v2.0") }

        binding.btnLogout.setOnClickListener {
            androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle("Keluar")
                .setMessage("Apakah kamu yakin ingin keluar dari akun ini?")
                .setPositiveButton("Ya, Keluar") { _, _ ->
                    viewModel.logout()
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }

    private fun openEditProfil() {
        parentFragmentManager.beginTransaction()
            .replace(android.R.id.content, EditProfilFragment())
            .addToBackStack(null)
            .commit()
    }

    private fun openUbahPassword() {
        parentFragmentManager.beginTransaction()
            .replace(android.R.id.content, UbahPasswordFragment())
            .addToBackStack(null)
            .commit()
    }

    private fun observeViewModel() {
        viewModel.profile.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Success -> {
                    val user = resource.data
                    binding.tvName.text = user.name
                    binding.tvEmail.text = user.email
                    binding.tvPhone.text = user.phone
                    binding.tvRole.text = if (user.role == "pemilik") "🏠 Pemilik Kost" else "🔍 Pencari Kost"
                    if (!user.avatar.isNullOrBlank()) {
                        Glide.with(binding.ivAvatar).load(user.avatar).circleCrop()
                            .placeholder(R.drawable.ic_person).into(binding.ivAvatar)
                    }
                    binding.tvVerified.visibility =
                        if (user.isVerified) View.VISIBLE else View.GONE
                }
                is Resource.Error -> toast(resource.message)
                else -> {}
            }
        }

        viewModel.logoutEvent.observe(viewLifecycleOwner) { loggedOut ->
            if (loggedOut) {
                startActivity(Intent(requireContext(), AuthActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                })
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
