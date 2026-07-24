package com.faisal.namaztime.data

data class PrayerResponse(

    val data: PrayerData

)

data class PrayerData(

    val timings: Timings

)

data class Timings(

    val Fajr: String,

    val Dhuhr: String,

    val Asr: String,

    val Maghrib: String,

    val Isha: String

)