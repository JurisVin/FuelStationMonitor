package com.example.fuelstationmonitor.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fuelstationmonitor.data.FuelRepository
import kotlinx.coroutines.launch

class StationListViewModel(
    private val repository: FuelRepository = FuelRepository()
) : ViewModel() {

    var uiState by mutableStateOf(StationListUiState(isLoading = true))
        private set

    init {
        loadStations()
    }

    fun onEvent(event: StationListEvent) {
        uiState = StationListReducer.reduce(uiState, event)

        when (event) {
            StationListEvent.OnRefreshClicked -> {
                loadStations()
            }

            StationListEvent.OnRetryClicked -> {
                loadStations()
            }

            is StationListEvent.OnFuelTypeSelected -> {
                // State already updated by reducer.
            }

            StationListEvent.OnSettingsClicked -> {
                // Navigation event placeholder.
            }

            StationListEvent.OnAboutClicked -> {
                // Navigation event placeholder.
            }
        }
    }

    fun loadStations() {
        uiState = uiState.copy(
            isLoading = true,
            errorMessage = null
        )

        viewModelScope.launch {
            try {
                val stations = repository.getStationsWithPrices()

                uiState = if (stations.isEmpty()) {
                    uiState.copy(
                        isLoading = false,
                        stations = emptyList(),
                        errorMessage = null,
                        isEmpty = true
                    )
                } else {
                    uiState.copy(
                        isLoading = false,
                        stations = stations,
                        errorMessage = null,
                        isEmpty = false
                    )
                }
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    stations = emptyList(),
                    errorMessage = e.message ?: "Unknown error",
                    isEmpty = false
                )
            }
        }
    }
}