package com.faisal.namaztime.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.faisal.namaztime.model.Prayer

/**
 * NamazTime
 * Prayer Row Component
 */

@Composable
fun PrayerRow(
    prayer: Prayer
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(text = prayer.name)

        Text(text = prayer.time)

        Checkbox(
            checked = prayer.completed,
            onCheckedChange = {}
        )

    }

}