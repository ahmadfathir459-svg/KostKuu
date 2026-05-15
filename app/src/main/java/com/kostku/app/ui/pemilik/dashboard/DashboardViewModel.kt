package com.kostku.app.ui.pemilik.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kostku.app.data.model.DashboardStats
import com.kostku.app.data.model.PendapatanData
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val api: KostKuApi
) : ViewModel() {

    private val _dashboardStats = MutableLiveData<Resource<DashboardStats>>()
    val dashboardStats: LiveData<Resource<DashboardStats>> = _dashboardStats

    private val _pendapatanData = MutableLiveData<List<PendapatanData>>()
    val pendapatanData: LiveData<List<PendapatanData>> = _pendapatanData

    init {
        loadDashboard()
    }

    fun loadDashboard() {
        viewModelScope.launch {
            _dashboardStats.value = Resource.Loading()
            try {
                val response = api.getPemilikDashboard()
                if (response.isSuccessful && response.body()?.success == true) {
                    _dashboardStats.value = Resource.Success(response.body()!!.data!!)
                } else {
                    _dashboardStats.value = Resource.Error("Gagal memuat dashboard")
                }
            } catch (e: Exception) {
                _dashboardStats.value = Resource.Error("Tidak ada koneksi internet")
            }

            // Load pendapatan chart data
            try {
                val year = Calendar.getInstance().get(Calendar.YEAR)
                val response = api.getPendapatan(year)
                if (response.isSuccessful) {
                    _pendapatanData.value = response.body()?.data ?: emptyList()
                }
            } catch (_: Exception) {}
        }
    }
}
