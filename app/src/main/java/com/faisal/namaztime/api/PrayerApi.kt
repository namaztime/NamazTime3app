package com.faisal.namaztime.api

import com.faisal.namaztime.data.PrayerResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface PrayerApi {

    @GET("v1/timingsByCity")
    suspend fun getPrayerTimes(

        @Query("city") city: String,

        @Query("country") country: String,

        @Query("method") method: Int = 1

    ): Response<PrayerResponse>

}