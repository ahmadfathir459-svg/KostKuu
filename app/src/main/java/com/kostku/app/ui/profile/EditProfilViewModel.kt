package com.kostku.app.ui.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kostku.app.data.model.User
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import javax.inject.Inject

@HiltViewModel
class EditProfilViewModel @Inject constructor(
    private val api: KostKuApi
) : ViewModel() {

    private val _profile = MutableLiveData<Resource<User>>()
    val profile: LiveData<Resource<User>> = _profile

    private val _updateState = MutableLiveData<Resource<User>>()
    val updateState: LiveData<Resource<User>> = _updateState

    private val _avatarState = MutableLiveData<Resource<User>>()
    val avatarState: LiveData<Resource<User>> = _avatarState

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

    fun updateProfile(name: String, phone: String, bio: String) {
        viewModelScope.launch {
            _updateState.value = Resource.Loading()
            try {
                val body = mapOf("name" to name, "phone" to phone, "bio" to bio)
                val r = api.updateProfile(body)
                if (r.isSuccessful && r.body()?.success == true) {
                    _updateState.value = Resource.Success(r.body()!!.data!!)
                } else {
                    _updateState.value = Resource.Error(r.body()?.message ?: "Gagal update profil")
                }
            } catch (e: Exception) {
                _updateState.value = Resource.Error("Tidak ada koneksi")
            }
        }
    }

    fun uploadAvatar(part: MultipartBody.Part) {
        viewModelScope.launch {
            _avatarState.value = Resource.Loading()
            try {
                val r = api.uploadAvatar(part)
                if (r.isSuccessful && r.body()?.success == true) {
                    _avatarState.value = Resource.Success(r.body()!!.data!!)
                } else {
                    _avatarState.value = Resource.Error("Gagal upload foto")
                }
            } catch (e: Exception) {
                _avatarState.value = Resource.Error("Tidak ada koneksi")
            }
        }
    }
}
