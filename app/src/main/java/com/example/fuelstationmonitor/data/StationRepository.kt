package com.example.fuelstationmonitor.data

import com.example.fuelstationmonitor.model.Station

interface StationRepository {

    suspend fun getNearbyStations(
        latitude: Double,
        longitude: Double
    ): List<Station>

}