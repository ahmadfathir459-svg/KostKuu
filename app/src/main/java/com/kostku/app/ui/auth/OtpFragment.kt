package com.kostku.app.ui.auth

import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.kostku.app.databinding.FragmentOtpBinding
import com.kostku.app.util.Resource
import com.kostku.app.util.gone
import com.kostku.app.util.toast
import com.kostku.app.util.visible
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class OtpFragment : Fragment() {

    private var _binding: FragmentOtpBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AuthViewModel by activityViewModels()

    private var countDownTimer: CountDownTimer? = null
    private var timeLeftSec = 120

    private var email: String? = null
    private var phone: String? = null
    private var mode: String = MODE_RESET_PASSWORD

    companion object {
        const val MODE_RESET_PASSWORD = "reset_password"
        const val MODE_VERIFY_PHONE  = "verify_phone"

        private const val ARG_EMAIL = "arg_email"
        private const val ARG_PHONE = "arg_phone"
        private const val ARG_MODE  = "arg_mode"

        fun newInstance(email: String? = null, phone: String? = null, mode: String = MODE_RESET_PASSWORD): OtpFragment {
            return OtpFragment().apply {
                arguments = Bundle().apply {
                    email?.let { putString(ARG_EMAIL, it) }
                    phone?.let { putString(ARG_PHONE, it) }
                    putString(ARG_MODE, mode)
                }
            }
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentOtpBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        email = arguments?.getString(ARG_EMAIL)
        phone = arguments?.getString(ARG_PHONE)
        mode  = arguments?.getString(ARG_MODE) ?: MODE_RESET_PASSWORD

        setupUI()
        startCountdown()
        observeViewModel()
    }

    private fun setupUI() {
        val target = email ?: phone ?: "-"
        binding.tvOtpSubtitle.text = "Kode OTP telah dikirim ke\n$target"

        binding.btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        binding.btnVerifikasi.setOnClickListener {
            val code = binding.etOtp.text.toString().trim()
            when {
                code.isEmpty()   -> binding.etOtp.error = "Masukkan kode OTP"
                code.length != 6 -> binding.etOtp.error = "Kode OTP harus 6 digit"
                else             -> viewModel.verifyOtp(code, phone, email)
            }
        }

        binding.tvResendOtp.setOnClickListener {
            if (timeLeftSec == 0) {
                email?.let { viewModel.sendOtpEmail(it) }
                    ?: phone?.let { viewModel.sendOtp(it) }
                startCountdown()
            }
        }
    }

    private fun startCountdown() {
        timeLeftSec = 120
        binding.tvResendOtp.isEnabled = false
        countDownTimer?.cancel()
        countDownTimer = object : CountDownTimer(120_000, 1_000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftSec = (millisUntilFinished / 1000).toInt()
                val m = timeLeftSec / 60
                val s = timeLeftSec % 60
                binding.tvResendOtp.text = "Kirim ulang OTP dalam ${m}:${"%02d".format(s)}"
            }
            override fun onFinish() {
                timeLeftSec = 0
                binding.tvResendOtp.isEnabled = true
                binding.tvResendOtp.text = "Kirim Ulang OTP"
            }
        }.start()
    }

    private fun observeViewModel() {
        viewModel.otpState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.btnVerifikasi.isEnabled = false
                    binding.progressOtp.visible()
                }
                is Resource.Success -> {
                    binding.btnVerifikasi.isEnabled = true
                    binding.progressOtp.gone()
                    toast("OTP berhasil diverifikasi")
                    when (mode) {
                        MODE_RESET_PASSWORD -> {
                            val fragment = ResetPasswordFragment.newInstance(email = email, phone = phone)
                            parentFragmentManager.beginTransaction()
                                .replace(android.R.id.content, fragment)
                                .addToBackStack(null)
                                .commit()
                        }
                        MODE_VERIFY_PHONE -> {
                            toast("Nomor HP berhasil diverifikasi!")
                            // Pop back to profile
                            repeat(2) { parentFragmentManager.popBackStack() }
                        }
                    }
                }
                is Resource.Error -> {
                    binding.btnVerifikasi.isEnabled = true
                    binding.progressOtp.gone()
                    toast(resource.message)
                    // Shake OTP field to indicate error
                    binding.etOtp.error = "Kode salah atau kadaluarsa"
                }
            }
        }
    }

    override fun onDestroyView() {
        countDownTimer?.cancel()
        super.onDestroyView()
        _binding = null
    }
}
