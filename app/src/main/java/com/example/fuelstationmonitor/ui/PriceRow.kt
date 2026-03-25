package com.example.fuelstationmonitor.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fuelstationmonitor.model.FuelPrice

@Composable
fun PriceRow(
    fuelPrice: FuelPrice
) {
    Row(
        modifier = Modifier.Companion
            .fillMaxWidth()
            .padding(vertical = 6.dp, horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = fuelPrice.fuelType,
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = "${fuelPrice.price} ${fuelPrice.currency}",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}