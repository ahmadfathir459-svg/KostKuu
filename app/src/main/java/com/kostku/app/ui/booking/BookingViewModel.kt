package com.kostku.app.ui.booking

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kostku.app.data.model.Booking
import com.kostku.app.data.model.BookingRequest
import com.kostku.app.data.repository.KostKuApi
import com.kostku.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookingViewModel @Inject constructor(
    private val api: KostKuApi
) : ViewModel() {

    private val _bookingState = MutableLiveData<Resource<Booking>>()
    val bookingState: LiveData<Resource<Booking>> = _bookingState

    fun createBooking(kostId: String, date: String, time: String, notes: String) {
        viewModelScope.launch {
            _bookingState.value = Resource.Loading()
            try {
                val response = api.createBooking(
                    BookingRequest(kostId = kostId, scheduleDate = date, scheduleTime = time, notes = notes)
                )
                if (response.isSuccessful && response.body()?.success == true) {
                    _bookingState.value = Resource.Success(response.body()!!.data!!)
                } else {
                    _bookingState.value = Resource.Error(response.body()?.message ?: "Gagal membuat jadwal survei")
                }
            } catch (e: Exception) {
                _bookingState.value = Resource.Error("Tidak ada koneksi internet")
            }
        }
    }
}
