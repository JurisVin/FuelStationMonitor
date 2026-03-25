package com.example.fuelstationmonitor.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fuelstationmonitor.model.StationWithPrices
import com.example.fuelstationmonitor.ui.components.ErrorView
import com.example.fuelstationmonitor.viewmodel.SettingsViewModel
import com.example.fuelstationmonitor.viewmodel.StationListEvent
import com.example.fuelstationmonitor.viewmodel.StationListViewModel

@Composable
fun StationListScreen(
    onOpenSettings: () -> Unit,
    onOpenAbout: () -> Unit,
    viewModel: StationListViewModel,
    settingsViewModel: SettingsViewModel
) {
    val uiState = viewModel.uiState
    val selectedFuelType = uiState.selectedFuelType
    val settingsFuelType = settingsViewModel.getSettings().selectedFuelType
    var selectedStation by remember { mutableStateOf<StationWithPrices?>(null) }

    LaunchedEffect(settingsFuelType) {
        if (settingsFuelType != selectedFuelType) {
            viewModel.onEvent(
                StationListEvent.OnFuelTypeSelected(settingsFuelType)
            )
        }
    }

    if (selectedStation != null) {
        StationDetailScreen(
            stationWithPrices = selectedStation!!,
            onBack = {
                selectedStation = null
            }
        )
        return
    }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    LoadingView()
                }
            }

            uiState.errorMessage != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    ErrorView(
                        message = uiState.errorMessage,
                        onRetry = {
                            viewModel.onEvent(StationListEvent.OnRetryClicked)
                        }
                    )
                }
            }

            uiState.isEmpty -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No stations found",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Text(
                            text = "Fuel Stations",
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(
                                space = 12.dp,
                                alignment = Alignment.CenterHorizontally
                            )
                        ) {
                            Button(
                                onClick = onOpenSettings
                            ) {
                                Text("Settings")
                            }

                            Button(
                                onClick = onOpenAbout
                            ) {
                                Text("About")
                            }

                            Button(
                                onClick = {
                                    viewModel.onEvent(StationListEvent.OnRefreshClicked)
                                }
                            ) {
                                Text("Refresh")
                            }
                        }
                    }

                    item {
                        FuelTypeSelector(
                            selectedFuelType = selectedFuelType,
                            onFuelTypeSelected = { fuelType ->
                                settingsViewModel.setSelectedFuelType(fuelType)
                                viewModel.onEvent(
                                    StationListEvent.OnFuelTypeSelected(fuelType)
                                )
                            }
                        )
                    }

                    items(uiState.stations) { stationWithPrices ->
                        StationCard(
                            station = stationWithPrices.station,
                            prices = stationWithPrices.prices,
                            selectedFuelType = selectedFuelType,
                            onClick = {
                                selectedStation = stationWithPrices
                            }
                        )
                    }
                }
            }
        }
    }
}