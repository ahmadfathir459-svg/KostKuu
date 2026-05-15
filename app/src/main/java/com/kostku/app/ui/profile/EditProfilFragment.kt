package com.kostku.app.ui.profile

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.bumptech.glide.Glide
import com.kostku.app.R
import com.kostku.app.databinding.FragmentEditProfilBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

@AndroidEntryPoint
class EditProfilFragment : Fragment() {

    private var _binding: FragmentEditProfilBinding? = null
    private val binding get() = _binding!!
    private val viewModel: EditProfilViewModel by viewModels()

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val uri: Uri? = result.data?.data
            uri?.let {
                Glide.with(binding.ivAvatar).load(it).circleCrop()
                    .placeholder(R.drawable.ic_person).into(binding.ivAvatar)
                uploadAvatar(it)
            }
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentEditProfilBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        observeViewModel()
        viewModel.loadProfile()
    }

    private fun setupUI() {
        binding.btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        binding.ivAvatar.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            pickImageLauncher.launch(intent)
        }
        binding.btnGantiAvatar.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            pickImageLauncher.launch(intent)
        }

        binding.btnSimpan.setOnClickListener {
            val name  = binding.etName.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()
            val bio   = binding.etBio.text.toString().trim()

            when {
                name.length < 3  -> binding.etName.error = "Nama minimal 3 karakter"
                phone.length < 10 -> binding.etPhone.error = "Nomor HP tidak valid"
                else -> viewModel.updateProfile(name, phone, bio)
            }
        }
    }

    private fun uploadAvatar(uri: Uri) {
        val contentResolver = requireContext().contentResolver
        val mimeType = contentResolver.getType(uri) ?: "image/jpeg"
        val inputStream = contentResolver.openInputStream(uri) ?: return
        val tempFile = File(requireContext().cacheDir, "avatar_temp.jpg")
        tempFile.outputStream().use { output -> inputStream.copyTo(output) }

        val requestBody = tempFile.asRequestBody(mimeType.toMediaTypeOrNull())
        val part = MultipartBody.Part.createFormData("file", tempFile.name, requestBody)
        viewModel.uploadAvatar(part)
    }

    private fun observeViewModel() {
        viewModel.profile.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressEdit.visible()
                is Resource.Success -> {
                    binding.progressEdit.gone()
                    val user = resource.data
                    binding.etName.setText(user.name)
                    binding.etPhone.setText(user.phone)
                    binding.etEmail.setText(user.email)  // read-only
                    if (!user.avatar.isNullOrBlank()) {
                        Glide.with(binding.ivAvatar).load(user.avatar).circleCrop()
                            .placeholder(R.drawable.ic_person).into(binding.ivAvatar)
                    }
                }
                is Resource.Error -> {
                    binding.progressEdit.gone()
                    toast(resource.message)
                }
            }
        }

        viewModel.updateState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.btnSimpan.isEnabled = false
                    binding.progressEdit.visible()
                }
                is Resource.Success -> {
                    binding.btnSimpan.isEnabled = true
                    binding.progressEdit.gone()
                    toast("Profil berhasil diperbarui!")
                    parentFragmentManager.popBackStack()
                }
                is Resource.Error -> {
                    binding.btnSimpan.isEnabled = true
                    binding.progressEdit.gone()
                    toast(resource.message)
                }
            }
        }

        viewModel.avatarState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressEdit.visible()
                is Resource.Success -> {
                    binding.progressEdit.gone()
                    toast("Foto profil berhasil diperbarui")
                }
                is Resource.Error -> {
                    binding.progressEdit.gone()
                    toast("Gagal upload foto: ${resource.message}")
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
