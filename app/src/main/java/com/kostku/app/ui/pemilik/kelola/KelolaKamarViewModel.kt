package com.kostku.app.ui.pemilik.kelola

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kostku.app.data.model.Kost
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class KelolaKamarViewModel @Inject constructor(private val api: KostKuApi) : ViewModel() {

    private val _kamarList = MutableLiveData<Resource<List<Kost>>>()
    val kamarList: LiveData<Resource<List<Kost>>> = _kamarList

    private val _actionResult = MutableLiveData<String>()
    val actionResult: LiveData<String> = _actionResult

    init { load() }

    fun load() {
        viewModelScope.launch {
            _kamarList.value = Resource.Loading()
            try {
                val r = api.getMyKamar()
                _kamarList.value = if (r.isSuccessful && r.body()?.success == true)
                    Resource.Success(r.body()!!.data ?: emptyList())
                else Resource.Error("Gagal memuat data kamar")
            } catch (e: Exception) { _kamarList.value = Resource.Error("Tidak ada koneksi") }
        }
    }

    fun toggleStatus(id: String, isAvailable: Boolean) {
        viewModelScope.launch {
            try {
                api.toggleKamarStatus(id, mapOf("is_available" to isAvailable))
                _actionResult.value = if (isAvailable) "✅ Kamar ditandai tersedia" else "🔒 Kamar ditandai penuh"
                load()
            } catch (_: Exception) { _actionResult.value = "Gagal mengubah status" }
        }
    }

    fun deleteKamar(id: String) {
        viewModelScope.launch {
            try {
                val r = api.deleteKamar(id)
                if (r.isSuccessful) { _actionResult.value = "🗑️ Kamar berhasil dihapus"; load() }
                else _actionResult.value = "Gagal menghapus kamar"
            } catch (_: Exception) { _actionResult.value = "Gagal menghapus" }
        }
    }
}
