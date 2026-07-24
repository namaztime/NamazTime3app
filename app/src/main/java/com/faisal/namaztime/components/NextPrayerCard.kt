package com.faisal.namaztime.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * NamazTime
 * Next Prayer Card
 */

@Composable
fun NextPrayerCard(

    prayerName: String,

    prayerTime: String,

    remainingTime: String

) {

    Card(

        modifier = Modifier.fillMaxWidth(),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )

    ) {

        Column(

            modifier = Modifier.padding(20.dp),

            verticalArrangement = Arrangement.spacedBy(8.dp)

        ) {

            Text(
                text = "🕌 Next Prayer",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = prayerName,
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = prayerTime,
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = "⏳ $remainingTime Left",
                style = MaterialTheme.typography.bodyLarge
            )

        }

    }

}