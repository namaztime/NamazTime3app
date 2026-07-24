package com.faisal.namaztime.repository

import com.faisal.namaztime.data.PrayerResponse
import com.faisal.namaztime.network.RetrofitClient
import retrofit2.Response

class PrayerApiRepository {

    suspend fun getPrayerTimes(

        city: String,

        country: String

    ): Response<PrayerResponse> {

        return RetrofitClient.api.getPrayerTimes(
            city,
            country
        )

    }

}