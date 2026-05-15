package com.kostku.app.ui.favorite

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
class FavoriteViewModel @Inject constructor(private val api: KostKuApi) : ViewModel() {
    private val _favorites = MutableLiveData<Resource<List<Kost>>>()
    val favorites: LiveData<Resource<List<Kost>>> = _favorites

    init {
        viewModelScope.launch {
            _favorites.value = Resource.Loading()
            try {
                val r = api.getFavorites()
                _favorites.value = if (r.isSuccessful) Resource.Success(r.body()?.data ?: emptyList())
                else Resource.Error("Gagal memuat favorit")
            } catch (e: Exception) { _favorites.value = Resource.Error("Tidak ada koneksi") }
        }
    }
}
