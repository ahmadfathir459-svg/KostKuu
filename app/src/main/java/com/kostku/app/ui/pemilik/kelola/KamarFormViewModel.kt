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
class KamarFormViewModel @Inject constructor(private val api: KostKuApi) : ViewModel() {

    private val _saveState = MutableLiveData<Resource<Kost>>()
    val saveState: LiveData<Resource<Kost>> = _saveState

    private val _existingKamar = MutableLiveData<Kost?>()
    val existingKamar: LiveData<Kost?> = _existingKamar

    fun loadKamar(id: String) {
        viewModelScope.launch {
            try {
                val r = api.getKostDetail(id)
                if (r.isSuccessful) _existingKamar.value = r.body()?.data?.kost
            } catch (_: Exception) {}
        }
    }

    fun addKamar(data: Map<String, Any>) {
        viewModelScope.launch {
            _saveState.value = Resource.Loading()
            try {
                val r = api.addKamar(data)
                if (r.isSuccessful && r.body()?.success == true)
                    _saveState.value = Resource.Success(r.body()!!.data!!)
                else _saveState.value = Resource.Error(r.body()?.message ?: "Gagal menambah kamar")
            } catch (e: Exception) { _saveState.value = Resource.Error("Tidak ada koneksi") }
        }
    }

    fun updateKamar(id: String, data: Map<String, Any>) {
        viewModelScope.launch {
            _saveState.value = Resource.Loading()
            try {
                val r = api.updateKamar(id, data)
                if (r.isSuccessful && r.body()?.success == true)
                    _saveState.value = Resource.Success(r.body()!!.data!!)
                else _saveState.value = Resource.Error(r.body()?.message ?: "Gagal memperbarui kamar")
            } catch (e: Exception) { _saveState.value = Resource.Error("Tidak ada koneksi") }
        }
    }
}
