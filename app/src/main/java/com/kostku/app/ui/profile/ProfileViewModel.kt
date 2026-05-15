package com.kostku.app.ui.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kostku.app.data.model.User
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.util.Resource
import com.kostku.app.util.SessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val api: KostKuApi,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _profile = MutableLiveData<Resource<User>>()
    val profile: LiveData<Resource<User>> = _profile

    private val _logoutEvent = MutableLiveData<Boolean>(false)
    val logoutEvent: LiveData<Boolean> = _logoutEvent

    fun loadProfile() {
        viewModelScope.launch {
            _profile.value = Resource.Loading()
            try {
                val r = api.getProfile()
                if (r.isSuccessful && r.body()?.success == true) {
                    _profile.value = Resource.Success(r.body()!!.data!!)
                } else {
                    _profile.value = Resource.Error("Gagal memuat profil")
                }
            } catch (e: Exception) {
                _profile.value = Resource.Error("Tidak ada koneksi")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            try { api.logout() } catch (_: Exception) {}
            sessionManager.clearSession()
            _logoutEvent.value = true
        }
    }
}
