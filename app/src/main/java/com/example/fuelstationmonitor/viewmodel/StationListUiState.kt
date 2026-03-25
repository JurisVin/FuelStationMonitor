package com.example.fuelstationmonitor.viewmodel

import com.example.fuelstationmonitor.model.FuelType
import com.example.fuelstationmonitor.model.StationWithPrices

data class StationListUiState(
    val isLoading: Boolean = false,
    val stations: List<StationWithPrices> = emptyList(),
    val errorMessage: String? = null,
    val isEmpty: Boolean = false,
    val selectedFuelType: FuelType = FuelType.DIESEL
)