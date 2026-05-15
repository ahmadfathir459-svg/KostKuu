package com.kostku.app.ui.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kostku.app.data.model.KostDetail
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class KostDetailViewModel @Inject constructor(
    private val api: KostKuApi
) : ViewModel() {

    private val _detail = MutableLiveData<Resource<KostDetail>>()
    val detail: LiveData<Resource<KostDetail>> = _detail

    private val _isFavorite = MutableLiveData<Boolean>(false)
    val isFavorite: LiveData<Boolean> = _isFavorite

    private var kostId = ""

    fun loadDetail(id: String) {
        kostId = id
        viewModelScope.launch {
            _detail.value = Resource.Loading()
            try {
                val response = api.getKostDetail(id)
                if (response.isSuccessful && response.body()?.success == true) {
                    _detail.value = Resource.Success(response.body()!!.data!!)
                } else {
                    _detail.value = Resource.Error("Gagal memuat detail kost")
                }
            } catch (e: Exception) {
                _detail.value = Resource.Error("Tidak ada koneksi internet")
            }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            try {
                val response = api.toggleFavorite(kostId)
                if (response.isSuccessful) {
                    _isFavorite.value = !(_isFavorite.value ?: false)
                }
            } catch (_: Exception) {}
        }
    }
}
