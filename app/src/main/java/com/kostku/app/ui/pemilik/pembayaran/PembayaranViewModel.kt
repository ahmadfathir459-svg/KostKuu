package com.kostku.app.ui.pemilik.pembayaran

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kostku.app.data.model.Tagihan
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PembayaranViewModel @Inject constructor(
    private val api: KostKuApi
) : ViewModel() {

    private val _tagihan = MutableLiveData<Resource<List<Tagihan>>>()
    val tagihan: LiveData<Resource<List<Tagihan>>> = _tagihan

    private val _actionResult = MutableLiveData<String>()
    val actionResult: LiveData<String> = _actionResult

    private var currentStatus = "all"

    init { loadTagihan() }

    fun loadTagihan(status: String = currentStatus) {
        currentStatus = status
        viewModelScope.launch {
            _tagihan.value = Resource.Loading()
            try {
                val response = api.getTagihan(status)
                if (response.isSuccessful && response.body()?.success == true) {
                    _tagihan.value = Resource.Success(response.body()!!.data ?: emptyList())
                } else {
                    _tagihan.value = Resource.Error("Gagal memuat tagihan")
                }
            } catch (e: Exception) {
                _tagihan.value = Resource.Error("Tidak ada koneksi")
            }
        }
    }

    fun tandaiLunas(tagihanId: String) {
        viewModelScope.launch {
            try {
                val response = api.tandaiLunas(tagihanId)
                if (response.isSuccessful) {
                    _actionResult.value = "✅ Tagihan ditandai lunas"
                    loadTagihan()
                } else {
                    _actionResult.value = "Gagal memperbarui status tagihan"
                }
            } catch (_: Exception) {
                _actionResult.value = "Gagal memperbarui status"
            }
        }
    }

    fun kirimTagihan(tagihanId: String) {
        viewModelScope.launch {
            try {
                val response = api.kirimTagihan(tagihanId)
                if (response.isSuccessful) {
                    _actionResult.value = "📤 Tagihan berhasil dikirim ke penyewa"
                } else {
                    _actionResult.value = "Gagal mengirim tagihan"
                }
            } catch (_: Exception) {
                _actionResult.value = "Gagal mengirim tagihan"
            }
        }
    }

    fun exportLaporan() {
        // Trigger PDF generation - in production: open URL from server
        _actionResult.value = "📄 Laporan sedang digenerate..."
    }
}
