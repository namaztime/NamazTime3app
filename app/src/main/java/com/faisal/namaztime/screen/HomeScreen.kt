package com.faisal.namaztime.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.statusBarsPadding
import com.faisal.namaztime.components.NextPrayerCard
import com.faisal.namaztime.components.PrayerRow
import com.faisal.namaztime.components.ProgressRing
import com.faisal.namaztime.viewmodel.HomeViewModel

@Composable
fun HomeScreen() {

    val homeViewModel = HomeViewModel()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
    ) {

        item {

            Text(
                text = "🕌 Assalamu Alaikum",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "📍 ${homeViewModel.locationName}",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(20.dp))

            NextPrayerCard(
                prayerName = "Asar",
                prayerTime = "05:15 PM",
                remainingTime = "01:42:15"
            )

            Spacer(modifier = Modifier.height(20.dp))

            ProgressRing(
                completed = 0,
                total = 5,
                streak = 0
            )

            Spacer(modifier = Modifier.height(20.dp))
        }

        items(homeViewModel.prayers) { prayer ->

            PrayerRow(prayer)

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}