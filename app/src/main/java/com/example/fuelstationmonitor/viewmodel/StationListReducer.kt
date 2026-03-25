package com.example.fuelstationmonitor.viewmodel

object StationListReducer {

    fun reduce(
        currentState: StationListUiState,
        event: StationListEvent
    ): StationListUiState {

        return when (event) {

            StationListEvent.OnRefreshClicked -> {
                currentState.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }

            StationListEvent.OnRetryClicked -> {
                currentState.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }

            is StationListEvent.OnFuelTypeSelected -> {
                currentState.copy(
                    selectedFuelType = event.fuelType
                )
            }

            StationListEvent.OnSettingsClicked -> {
                currentState
            }

            StationListEvent.OnAboutClicked -> {
                currentState
            }
        }
    }
}