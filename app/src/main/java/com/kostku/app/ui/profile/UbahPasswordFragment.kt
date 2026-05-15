package com.kostku.app.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.kostku.app.databinding.FragmentUbahPasswordBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class UbahPasswordFragment : Fragment() {

    private var _binding: FragmentUbahPasswordBinding? = null
    private val binding get() = _binding!!
    private val viewModel: UbahPasswordViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentUbahPasswordBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        binding.btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        // Toggle visibility untuk setiap field
        binding.btnToggleOldPw.setOnClickListener {
            toggleVisibility(binding.etPasswordLama, binding.btnToggleOldPw)
        }
        binding.btnToggleNewPw.setOnClickListener {
            toggleVisibility(binding.etPasswordBaru, binding.btnToggleNewPw)
        }
        binding.btnToggleConfirmPw.setOnClickListener {
            toggleVisibility(binding.etKonfirmasiPassword, binding.btnToggleConfirmPw)
        }

        binding.btnSimpan.setOnClickListener {
            val oldPw     = binding.etPasswordLama.text.toString()
            val newPw     = binding.etPasswordBaru.text.toString()
            val confirmPw = binding.etKonfirmasiPassword.text.toString()

            when {
                oldPw.isEmpty()     -> binding.etPasswordLama.error = "Masukkan password lama"
                newPw.length < 6    -> binding.etPasswordBaru.error = "Password baru minimal 6 karakter"
                newPw == oldPw      -> binding.etPasswordBaru.error = "Password baru harus berbeda"
                newPw != confirmPw  -> binding.etKonfirmasiPassword.error = "Konfirmasi password tidak cocok"
                else -> viewModel.changePassword(oldPw, newPw)
            }
        }
    }

    private fun toggleVisibility(et: android.widget.EditText, btn: android.widget.ImageButton) {
        val isVisible = et.inputType == android.text.InputType.TYPE_CLASS_TEXT
        et.inputType = if (isVisible)
            android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
        else
            android.text.InputType.TYPE_CLASS_TEXT
        et.setSelection(et.text?.length ?: 0)
        btn.setImageResource(
            if (isVisible) com.kostku.app.R.drawable.ic_eye_off
            else com.kostku.app.R.drawable.ic_eye
        )
    }

    private fun observeViewModel() {
        viewModel.changePasswordState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.btnSimpan.isEnabled = false
                    binding.progressUbahPw.visible()
                }
                is Resource.Success -> {
                    binding.btnSimpan.isEnabled = true
                    binding.progressUbahPw.gone()
                    toast("Password berhasil diubah!")
                    parentFragmentManager.popBackStack()
                }
                is Resource.Error -> {
                    binding.btnSimpan.isEnabled = true
                    binding.progressUbahPw.gone()
                    toast(resource.message)
                    // Kemungkinan password lama salah
                    if (resource.message.contains("lama", ignoreCase = true) ||
                        resource.message.contains("salah", ignoreCase = true) ||
                        resource.message.contains("incorrect", ignoreCase = true)) {
                        binding.etPasswordLama.error = "Password lama tidak sesuai"
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
