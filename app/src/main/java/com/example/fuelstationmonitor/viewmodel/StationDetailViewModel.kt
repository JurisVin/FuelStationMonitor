package com.example.fuelstationmonitor.viewmodel

import androidx.lifecycle.ViewModel
import com.example.fuelstationmonitor.model.StationWithPrices

class StationDetailViewModel : ViewModel() {

    fun getStationDetails(
        stationWithPrices: StationWithPrices
    ): StationWithPrices {
        return stationWithPrices
    }
}