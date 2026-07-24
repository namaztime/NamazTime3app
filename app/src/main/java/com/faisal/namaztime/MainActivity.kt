package com.faisal.namaztime

import android.Manifest
import android.content.pm.PackageManager
import android.location.Geocoder
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.faisal.namaztime.location.LocationHelper
import com.faisal.namaztime.navigation.AppNavigation
import com.faisal.namaztime.ui.theme.NamazTimeTheme
import java.util.Locale

class MainActivity : ComponentActivity() {

    private lateinit var locationHelper: LocationHelper

    private val requestPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->

            if (isGranted) {
                getLocation()
            }

        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        locationHelper = LocationHelper(this)

        if (
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            getLocation()
        } else {
            requestPermissionLauncher.launch(
                Manifest.permission.ACCESS_FINE_LOCATION
            )
        }

        setContent {
            NamazTimeTheme {
                AppNavigation()
            }
        }
    }

    private fun getLocation() {

        locationHelper.getCurrentLocation { location ->

            if (location != null) {

                val latitude = location.latitude
                val longitude = location.longitude

                println("Latitude : $latitude")
                println("Longitude : $longitude")

                try {

                    val geocoder = Geocoder(this, Locale.getDefault())

                    val addresses =
                        geocoder.getFromLocation(latitude, longitude, 1)

                    if (!addresses.isNullOrEmpty()) {

                        val city =
                            addresses[0].locality ?: "Unknown"

                        val country =
                            addresses[0].countryName ?: "India"

                        println("City : $city")
                        println("Country : $country")

                    }

                } catch (e: Exception) {

                    e.printStackTrace()

                }

            }

        }

    }
}