package com.kostku.app.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.kostku.app.databinding.FragmentLoginBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AuthViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        // Toggle password visibility
        binding.btnTogglePassword.setOnClickListener {
            val isVisible = binding.etPassword.inputType == android.text.InputType.TYPE_CLASS_TEXT
            binding.etPassword.inputType = if (isVisible) {
                android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
            } else {
                android.text.InputType.TYPE_CLASS_TEXT
            }
            binding.etPassword.setSelection(binding.etPassword.text?.length ?: 0)
            binding.btnTogglePassword.setImageResource(
                if (isVisible) com.kostku.app.R.drawable.ic_eye_off
                else com.kostku.app.R.drawable.ic_eye
            )
        }

        // Login button
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()

            when {
                email.isEmpty() -> binding.etEmail.error = "Email tidak boleh kosong"
                !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                    binding.etEmail.error = "Format email tidak valid"
                password.isEmpty() -> binding.etPassword.error = "Password tidak boleh kosong"
                password.length < 6 -> binding.etPassword.error = "Password minimal 6 karakter"
                else -> viewModel.login(email, password)
            }
        }

        // Google Login
        binding.btnGoogleLogin.setOnClickListener {
            toast("Login Google akan segera hadir!")
        }

        // Forgot password
        binding.tvForgotPassword.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            if (email.isEmpty()) {
                toast("Masukkan email terlebih dahulu")
            } else {
                viewModel.forgotPassword(email)
                toast("Link reset password dikirim ke $email")
            }
        }
    }

    private fun observeViewModel() {
        viewModel.authState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.btnLogin.isEnabled = false
                    binding.progressLogin.visible()
                }
                is Resource.Success -> {
                    binding.btnLogin.isEnabled = true
                    binding.progressLogin.gone()
                    (activity as? AuthActivity)?.navigateToMain(resource.data.user.role)
                }
                is Resource.Error -> {
                    binding.btnLogin.isEnabled = true
                    binding.progressLogin.gone()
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
