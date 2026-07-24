package com.faisal.namaztime.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * NamazTime
 * Today's Progress Card
 */

@Composable
fun ProgressRing(

    completed: Int,

    total: Int,

    streak: Int

) {

    val progress = completed.toFloat() / total.toFloat()

    Card(

        modifier = Modifier.fillMaxWidth(),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Text(
                text = "Today's Goal",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            LinearProgressIndicator(

                progress = { progress },

                modifier = Modifier.fillMaxWidth()

            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(

                text = "$completed / $total",

                style = MaterialTheme.typography.headlineMedium

            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(

                text = "🔥 $streak Day Streak",

                style = MaterialTheme.typography.bodyLarge

            )

        }

    }

}