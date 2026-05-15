package com.kostku.app.ui.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UbahPasswordViewModel @Inject constructor(
    private val api: KostKuApi
) : ViewModel() {

    private val _changePasswordState = MutableLiveData<Resource<Unit>>()
    val changePasswordState: LiveData<Resource<Unit>> = _changePasswordState

    fun changePassword(oldPassword: String, newPassword: String) {
        viewModelScope.launch {
            _changePasswordState.value = Resource.Loading()
            try {
                val body = mapOf(
                    "old_password" to oldPassword,
                    "new_password" to newPassword
                )
                val r = api.changePassword(body)
                if (r.isSuccessful && r.body()?.success == true) {
                    _changePasswordState.value = Resource.Success(Unit)
                } else {
                    _changePasswordState.value = Resource.Error(
                        r.body()?.message ?: "Password lama tidak sesuai"
                    )
                }
            } catch (e: Exception) {
                _changePasswordState.value = Resource.Error("Tidak ada koneksi")
            }
        }
    }
}
