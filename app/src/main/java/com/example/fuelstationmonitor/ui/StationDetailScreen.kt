package com.example.fuelstationmonitor.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fuelstationmonitor.model.StationWithPrices
import com.example.fuelstationmonitor.viewmodel.StationDetailViewModel

@Composable
fun StationDetailScreen(
    stationWithPrices: StationWithPrices,
    onBack: () -> Unit,
    viewModel: StationDetailViewModel = StationDetailViewModel()
) {
    val stationDetails = viewModel.getStationDetails(stationWithPrices)

    Scaffold(
        modifier = Modifier.Companion.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier.Companion
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = stationDetails.station.name,
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = "Brand: ${stationDetails.station.brand}"
            )

            Card(
                modifier = Modifier.Companion.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.Companion.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Fuel Prices",
                        style = MaterialTheme.typography.titleMedium
                    )

                    stationDetails.prices.forEach { price ->
                        Text(
                            text = "${price.fuelType}: ${price.price} ${price.currency}"
                        )
                    }
                }
            }

            Button(
                onClick = onBack
            ) {
                Text("Back")
            }
        }
    }
}