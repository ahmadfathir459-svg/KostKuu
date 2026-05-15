package com.kostku.app.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.kostku.app.databinding.FragmentForgotPasswordBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ForgotPasswordFragment : Fragment() {

    private var _binding: FragmentForgotPasswordBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AuthViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentForgotPasswordBinding.inflate(inflater, container, false)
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

        binding.btnKirimOtp.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            when {
                email.isEmpty() -> binding.etEmail.error = "Email tidak boleh kosong"
                !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                    binding.etEmail.error = "Format email tidak valid"
                else -> {
                    viewModel.forgotPassword(email)
                    viewModel.sendOtpEmail(email)
                }
            }
        }
    }

    private fun observeViewModel() {
        viewModel.otpState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.btnKirimOtp.isEnabled = false
                    binding.progressForgot.visible()
                }
                is Resource.Success -> {
                    binding.btnKirimOtp.isEnabled = true
                    binding.progressForgot.gone()
                    val email = binding.etEmail.text.toString().trim()
                    toast("Kode OTP telah dikirim ke $email")
                    // Navigate to OTP screen
                    val fragment = OtpFragment.newInstance(email = email, mode = OtpFragment.MODE_RESET_PASSWORD)
                    parentFragmentManager.beginTransaction()
                        .replace(android.R.id.content, fragment)
                        .addToBackStack(null)
                        .commit()
                }
                is Resource.Error -> {
                    binding.btnKirimOtp.isEnabled = true
                    binding.progressForgot.gone()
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
