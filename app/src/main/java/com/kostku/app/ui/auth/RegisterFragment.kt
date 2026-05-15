package com.kostku.app.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.kostku.app.databinding.FragmentRegisterBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AuthViewModel by activityViewModels()

    private var selectedRole = "pencari"

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRoleSelector()
        setupUI()
        observeViewModel()
    }

    private fun setupRoleSelector() {
        // Role selection: Pencari vs Pemilik
        binding.cardRolePencari.setOnClickListener { selectRole("pencari") }
        binding.cardRolePemilik.setOnClickListener { selectRole("pemilik") }
        selectRole("pencari") // default
    }

    private fun selectRole(role: String) {
        selectedRole = role
        val isP = role == "pencari"
        binding.cardRolePencari.strokeWidth = if (isP) 3 else 1
        binding.cardRolePemilik.strokeWidth = if (!isP) 3 else 1
        binding.tvRolePencariCheck.visibility = if (isP) View.VISIBLE else View.GONE
        binding.tvRolePemilikCheck.visibility = if (!isP) View.VISIBLE else View.GONE
    }

    private fun setupUI() {
        binding.btnRegister.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()
            val password = binding.etPassword.text.toString()
            val confirmPw = binding.etConfirmPassword.text.toString()

            when {
                name.length < 3 -> binding.etName.error = "Nama minimal 3 karakter"
                email.isEmpty() -> binding.etEmail.error = "Email tidak boleh kosong"
                !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                    binding.etEmail.error = "Format email tidak valid"
                phone.length < 10 -> binding.etPhone.error = "Nomor HP tidak valid"
                password.length < 6 -> binding.etPassword.error = "Password minimal 6 karakter"
                password != confirmPw -> binding.etConfirmPassword.error = "Password tidak cocok"
                !binding.cbTerms.isChecked -> toast("Setujui Syarat & Ketentuan terlebih dahulu")
                else -> viewModel.register(name, email, phone, password, selectedRole)
            }
        }

        binding.tvTerms.setOnClickListener {
            // Open Terms & Conditions
            toast("Syarat & Ketentuan KostKu")
        }
    }

    private fun observeViewModel() {
        viewModel.authState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.btnRegister.isEnabled = false
                    binding.progressRegister.visible()
                }
                is Resource.Success -> {
                    binding.btnRegister.isEnabled = true
                    binding.progressRegister.gone()
                    (activity as? AuthActivity)?.navigateToMain(resource.data.user.role)
                }
                is Resource.Error -> {
                    binding.btnRegister.isEnabled = true
                    binding.progressRegister.gone()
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
