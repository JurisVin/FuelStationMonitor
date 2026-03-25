package com.example.fuelstationmonitor.ui

import com.example.fuelstationmonitor.model.FuelType
import com.example.fuelstationmonitor.viewmodel.StationListEvent

fun handleStationListEvent(
    event: StationListEvent,
    onRefresh: () -> Unit,
    onRetry: () -> Unit,
    onFuelTypeSelected: (FuelType) -> Unit,
    onOpenSettings: () -> Unit,
    onOpenAbout: () -> Unit
) {
    when (event) {
        StationListEvent.OnRefreshClicked -> onRefresh()
        StationListEvent.OnRetryClicked -> onRetry()
        is StationListEvent.OnFuelTypeSelected -> onFuelTypeSelected(event.fuelType)
        StationListEvent.OnSettingsClicked -> onOpenSettings()
        StationListEvent.OnAboutClicked -> onOpenAbout()
    }
}