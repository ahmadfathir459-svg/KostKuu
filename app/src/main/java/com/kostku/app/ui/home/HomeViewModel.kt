package com.kostku.app.ui.home

import android.annotation.SuppressLint
import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.LocationServices
import com.kostku.app.data.model.Kost
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.util.Resource
import com.kostku.app.util.SessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val api: KostKuApi,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _featuredKost = MutableLiveData<Resource<List<Kost>>>()
    val featuredKost: LiveData<Resource<List<Kost>>> = _featuredKost

    private val _nearbyKost = MutableLiveData<Resource<List<Kost>>>()
    val nearbyKost: LiveData<Resource<List<Kost>>> = _nearbyKost

    private val _userName = MutableLiveData<String>()
    val userName: LiveData<String> = _userName

    private val _unreadNotifCount = MutableLiveData<Int>(0)
    val unreadNotifCount: LiveData<Int> = _unreadNotifCount

    init {
        _userName.value = sessionManager.getUserName() ?: "Pengguna"
        loadFeatured()
    }

    fun loadFeatured() {
        viewModelScope.launch {
            _featuredKost.value = Resource.Loading()
            try {
                val response = api.getFeaturedKost()
                if (response.isSuccessful && response.body()?.success == true) {
                    _featuredKost.value = Resource.Success(response.body()!!.data ?: emptyList())
                } else {
                    _featuredKost.value = Resource.Error("Gagal memuat kost unggulan")
                }
            } catch (e: Exception) {
                _featuredKost.value = Resource.Error("Tidak ada koneksi internet")
            }
        }
    }

    @SuppressLint("MissingPermission")
    fun fetchLocation(context: Context) {
        val fusedClient = LocationServices.getFusedLocationProviderClient(context)
        fusedClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                loadNearbyKost(location.latitude, location.longitude)
            } else {
                loadFeatured() // fallback
            }
        }.addOnFailureListener {
            loadFeatured()
        }
    }

    private fun loadNearbyKost(lat: Double, lng: Double) {
        viewModelScope.launch {
            _nearbyKost.value = Resource.Loading()
            try {
                val response = api.getNearbyKost(lat, lng)
                if (response.isSuccessful && response.body()?.success == true) {
                    _nearbyKost.value = Resource.Success(response.body()!!.data ?: emptyList())
                } else {
                    _nearbyKost.value = Resource.Error("Gagal memuat kost terdekat")
                }
            } catch (e: Exception) {
                _nearbyKost.value = Resource.Error("Gagal mendapatkan kost terdekat")
            }
        }
    }

    fun filterByCategory(type: String) {
        viewModelScope.launch {
            _featuredKost.value = Resource.Loading()
            try {
                val params = mutableMapOf<String, String>()
                when (type) {
                    "cheap" -> { params["sort_by"] = "cheapest"; params["limit"] = "10" }
                    "nearby" -> { params["sort_by"] = "nearest"; params["limit"] = "10" }
                    "new" -> { params["sort_by"] = "newest"; params["limit"] = "10" }
                    else -> { params["sort_by"] = "rating"; params["limit"] = "10" }
                }
                val response = api.searchKost(params)
                if (response.isSuccessful) {
                    _featuredKost.value = Resource.Success(response.body()?.data ?: emptyList())
                } else {
                    _featuredKost.value = Resource.Error("Gagal memuat data")
                }
            } catch (e: Exception) {
                _featuredKost.value = Resource.Error("Gagal memuat data")
            }
        }
    }

    fun refresh() {
        loadFeatured()
    }
}
