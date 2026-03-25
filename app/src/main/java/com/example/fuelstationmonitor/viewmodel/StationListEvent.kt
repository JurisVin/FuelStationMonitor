package com.example.fuelstationmonitor.viewmodel

import com.example.fuelstationmonitor.model.FuelType

sealed class StationListEvent {

    data object OnRefreshClicked : StationListEvent()

    data object OnRetryClicked : StationListEvent()

    data class OnFuelTypeSelected(
        val fuelType: FuelType
    ) : StationListEvent()

    data object OnSettingsClicked : StationListEvent()

    data object OnAboutClicked : StationListEvent()
}