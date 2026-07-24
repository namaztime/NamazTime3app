package com.faisal.namaztime.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.faisal.namaztime.model.Prayer
import com.faisal.namaztime.repository.PrayerRepository

class HomeViewModel : ViewModel() {

    // Prayer List
    val prayers: List<Prayer> = PrayerRepository.getPrayers()

    // Location
    var locationName by mutableStateOf("Detecting location...")
        private set

    var latitude by mutableStateOf(0.0)
        private set

    var longitude by mutableStateOf(0.0)
        private set

    fun updateLocation(
        city: String,
        lat: Double,
        lon: Double
    ) {
        locationName = city
        latitude = lat
        longitude = lon
    }
}