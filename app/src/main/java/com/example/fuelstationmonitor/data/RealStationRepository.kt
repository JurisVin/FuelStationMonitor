package com.example.fuelstationmonitor.data

import com.example.fuelstationmonitor.model.Station

class RealStationRepository : StationRepository {

    override suspend fun getNearbyStations(
        latitude: Double,
        longitude: Double
    ): List<Station> {

        // TODO: later this will call real API

        return emptyList()
    }
}