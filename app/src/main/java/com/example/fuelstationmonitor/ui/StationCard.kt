package com.example.fuelstationmonitor.ui

import androidx.compose.foundation.clickable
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
import com.example.fuelstationmonitor.model.FuelPrice
import com.example.fuelstationmonitor.model.FuelStation
import com.example.fuelstationmonitor.model.FuelType

@Composable
fun StationCard(
    station: FuelStation,
    onClick: () -> Unit,
    prices: List<FuelPrice> = emptyList(),
    selectedFuelType: FuelType? = null
) {
    val filteredPrices = if (selectedFuelType != null) {
        prices.filter { it.fuelType == selectedFuelType.name }
    } else {
        prices
    }

    Card(
        modifier = Modifier.Companion
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors()
    ) {
        Column(
            modifier = Modifier.Companion.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = station.name,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "Brand: ${station.brand}",
                style = MaterialTheme.typography.bodyMedium
            )

            if (filteredPrices.isNotEmpty()) {
                filteredPrices.forEach { price ->
                    PriceRow(fuelPrice = price)
                }
            } else if (prices.isNotEmpty() && selectedFuelType != null) {
                Text(
                    text = "No ${selectedFuelType.displayName} price available",
                    style = MaterialTheme.typography.bodySmall
                )
            } else {
                Text(
                    text = "Lat: ${station.latitude}, Lng: ${station.longitude}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}