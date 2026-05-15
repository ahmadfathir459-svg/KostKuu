package com.kostku.app.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kostku.app.data.model.*
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.util.Resource
import com.kostku.app.util.SessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val api: KostKuApi,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _authState = MutableLiveData<Resource<AuthData>>()
    val authState: LiveData<Resource<AuthData>> = _authState

    private val _otpState = MutableLiveData<Resource<String>>()
    val otpState: LiveData<Resource<String>> = _otpState

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = Resource.Loading()
            try {
                val response = api.login(LoginRequest(email, password))
                if (response.isSuccessful && response.body()?.success == true) {
                    val data = response.body()!!.data!!
                    sessionManager.saveSession(
                        token = data.token,
                        refreshToken = data.refreshToken,
                        userId = data.user.id,
                        userName = data.user.name,
                        userEmail = data.user.email,
                        userRole = data.user.role,
                        userAvatar = data.user.avatar
                    )
                    _authState.value = Resource.Success(data)
                } else {
                    _authState.value = Resource.Error(
                        response.body()?.message ?: "Login gagal. Periksa email dan password."
                    )
                }
            } catch (e: Exception) {
                _authState.value = Resource.Error("Tidak bisa terhubung ke server. Cek koneksi internet.")
            }
        }
    }

    fun register(name: String, email: String, phone: String, password: String, role: String) {
        viewModelScope.launch {
            _authState.value = Resource.Loading()
            try {
                val response = api.register(RegisterRequest(name, email, phone, password, role))
                if (response.isSuccessful && response.body()?.success == true) {
                    val data = response.body()!!.data!!
                    sessionManager.saveSession(
                        token = data.token,
                        refreshToken = data.refreshToken,
                        userId = data.user.id,
                        userName = data.user.name,
                        userEmail = data.user.email,
                        userRole = data.user.role
                    )
                    _authState.value = Resource.Success(data)
                } else {
                    _authState.value = Resource.Error(
                        response.body()?.message ?: "Pendaftaran gagal. Coba lagi."
                    )
                }
            } catch (e: Exception) {
                _authState.value = Resource.Error("Tidak bisa terhubung ke server.")
            }
        }
    }

    fun sendOtp(phone: String) {
        viewModelScope.launch {
            _otpState.value = Resource.Loading()
            try {
                val response = api.sendOtp(OtpRequest(phone = phone))
                if (response.isSuccessful && response.body()?.success == true) {
                    _otpState.value = Resource.Success("OTP dikirim ke $phone")
                } else {
                    _otpState.value = Resource.Error(response.body()?.message ?: "Gagal kirim OTP")
                }
            } catch (e: Exception) {
                _otpState.value = Resource.Error("Gagal mengirim OTP")
            }
        }
    }

    fun verifyOtp(code: String, phone: String? = null, email: String? = null) {
        viewModelScope.launch {
            _otpState.value = Resource.Loading()
            try {
                val response = api.verifyOtp(OtpVerifyRequest(code, phone, email))
                if (response.isSuccessful && response.body()?.success == true) {
                    _otpState.value = Resource.Success("OTP berhasil diverifikasi")
                } else {
                    _otpState.value = Resource.Error("Kode OTP salah atau kadaluarsa")
                }
            } catch (e: Exception) {
                _otpState.value = Resource.Error("Gagal memverifikasi OTP")
            }
        }
    }

    fun forgotPassword(email: String) {
        viewModelScope.launch {
            try {
                api.forgotPassword(mapOf("email" to email))
            } catch (_: Exception) {}
        }
    }

    fun sendOtpEmail(email: String) {
        viewModelScope.launch {
            _otpState.value = Resource.Loading()
            try {
                val response = api.sendOtp(OtpRequest(email = email))
                if (response.isSuccessful && response.body()?.success == true) {
                    _otpState.value = Resource.Success("OTP dikirim ke $email")
                } else {
                    _otpState.value = Resource.Error(response.body()?.message ?: "Gagal kirim OTP")
                }
            } catch (e: Exception) {
                _otpState.value = Resource.Error("Gagal mengirim OTP")
            }
        }
    }

    private val _resetPasswordState = MutableLiveData<Resource<String>>()
    val resetPasswordState: LiveData<Resource<String>> = _resetPasswordState

    fun resetPassword(identifier: String, newPassword: String) {
        viewModelScope.launch {
            _resetPasswordState.value = Resource.Loading()
            try {
                val body = mapOf("email" to identifier, "newPassword" to newPassword)
                val response = api.changePassword(body)
                if (response.isSuccessful && response.body()?.success == true) {
                    _resetPasswordState.value = Resource.Success("Password berhasil diubah")
                } else {
                    _resetPasswordState.value = Resource.Error(
                        response.body()?.message ?: "Gagal mengubah password"
                    )
                }
            } catch (e: Exception) {
                _resetPasswordState.value = Resource.Error("Tidak bisa terhubung ke server")
            }
        }
    }
}
