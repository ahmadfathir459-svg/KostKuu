package com.kostku.app.ui.search

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kostku.app.data.model.Kost
import com.kostku.app.data.model.SearchFilter
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val api: KostKuApi
) : ViewModel() {

    private val _searchResults = MutableLiveData<Resource<List<Kost>>>()
    val searchResults: LiveData<Resource<List<Kost>>> = _searchResults

    private var filter = SearchFilter()
    private var searchJob: Job? = null

    init {
        search()
    }

    fun updateQuery(query: String) {
        filter = filter.copy(query = query, page = 1)
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(400) // Debounce
            search()
        }
    }

    fun updateSort(sortBy: String) {
        filter = filter.copy(sortBy = sortBy, page = 1)
        search()
    }

    fun applyFilter(
        minPrice: Long,
        maxPrice: Long,
        type: String,
        facilities: List<String>
    ) {
        filter = filter.copy(
            minPrice = minPrice,
            maxPrice = maxPrice,
            type = type,
            facilities = facilities,
            page = 1
        )
        search()
    }

    fun resetFilter() {
        filter = SearchFilter(query = filter.query)
        search()
    }

    private fun search() {
        viewModelScope.launch {
            _searchResults.value = Resource.Loading()
            try {
                val params = buildMap<String, String> {
                    if (filter.query.isNotBlank()) put("q", filter.query)
                    if (filter.city.isNotBlank()) put("city", filter.city)
                    if (filter.minPrice > 0) put("min_price", filter.minPrice.toString())
                    if (filter.maxPrice < 5_000_000) put("max_price", filter.maxPrice.toString())
                    if (filter.type != "all") put("type", filter.type)
                    if (filter.minRating > 0) put("min_rating", filter.minRating.toString())
                    if (filter.facilities.isNotEmpty()) put("facilities", filter.facilities.joinToString(","))
                    put("sort_by", filter.sortBy)
                    put("page", filter.page.toString())
                    put("limit", filter.limit.toString())
                }
                val response = api.searchKost(params)
                if (response.isSuccessful) {
                    _searchResults.value = Resource.Success(response.body()?.data ?: emptyList())
                } else {
                    _searchResults.value = Resource.Error("Gagal mencari kost")
                }
            } catch (e: Exception) {
                _searchResults.value = Resource.Error("Tidak ada koneksi internet")
            }
        }
    }
}
