package com.kostku.app.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.kostku.app.databinding.FragmentResetPasswordBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ResetPasswordFragment : Fragment() {

    private var _binding: FragmentResetPasswordBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AuthViewModel by activityViewModels()

    private var email: String? = null
    private var phone: String? = null

    companion object {
        private const val ARG_EMAIL = "arg_email"
        private const val ARG_PHONE = "arg_phone"

        fun newInstance(email: String? = null, phone: String? = null): ResetPasswordFragment {
            return ResetPasswordFragment().apply {
                arguments = Bundle().apply {
                    email?.let { putString(ARG_EMAIL, it) }
                    phone?.let { putString(ARG_PHONE, it) }
                }
            }
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentResetPasswordBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        email = arguments?.getString(ARG_EMAIL)
        phone = arguments?.getString(ARG_PHONE)
        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        // Toggle password baru
        binding.btnTogglePassword.setOnClickListener {
            togglePasswordVisibility(binding.etPassword, binding.btnTogglePassword)
        }
        // Toggle konfirmasi
        binding.btnToggleConfirm.setOnClickListener {
            togglePasswordVisibility(binding.etConfirmPassword, binding.btnToggleConfirm)
        }

        binding.btnSimpan.setOnClickListener {
            val pw  = binding.etPassword.text.toString()
            val cpw = binding.etConfirmPassword.text.toString()
            when {
                pw.length < 6  -> binding.etPassword.error = "Password minimal 6 karakter"
                pw != cpw      -> binding.etConfirmPassword.error = "Password tidak cocok"
                else           -> {
                    val identifier = email ?: phone ?: ""
                    viewModel.resetPassword(identifier, pw)
                }
            }
        }
    }

    private fun togglePasswordVisibility(
        et: android.widget.EditText,
        btn: android.widget.ImageButton
    ) {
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
        viewModel.resetPasswordState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.btnSimpan.isEnabled = false
                    binding.progressReset.visible()
                }
                is Resource.Success -> {
                    binding.btnSimpan.isEnabled = true
                    binding.progressReset.gone()
                    toast("Password berhasil diubah! Silakan login.")
                    // Clear back stack, go back to AuthActivity (Login tab)
                    val fm = parentFragmentManager
                    repeat(fm.backStackEntryCount) { fm.popBackStack() }
                }
                is Resource.Error -> {
                    binding.btnSimpan.isEnabled = true
                    binding.progressReset.gone()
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
