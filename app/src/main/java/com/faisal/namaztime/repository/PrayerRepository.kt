package com.faisal.namaztime.repository

import com.faisal.namaztime.model.Prayer

/**
 * NamazTime
 * Prayer Repository
 */

object PrayerRepository {

    fun getPrayers(): List<Prayer> {

        return listOf(

            Prayer(
                id = 1,
                name = "Fajr",
                time = "05:10 AM",
                farz = 2
            ),

            Prayer(
                id = 2,
                name = "Zohar",
                time = "01:15 PM",
                farz = 4
            ),

            Prayer(
                id = 3,
                name = "Asar",
                time = "05:15 PM",
                farz = 4
            ),

            Prayer(
                id = 4,
                name = "Maghrib",
                time = "07:20 PM",
                farz = 3
            ),

            Prayer(
                id = 5,
                name = "Isha",
                time = "08:45 PM",
                farz = 4
            )

        )
    }
}