package com.faisal.namaztime.model

data class PrayerUiState(

    val isLoading: Boolean = false,

    val city: String = "",

    val country: String = "",

    val prayers: List<PrayerTime> = emptyList(),

    val error: String? = null

)