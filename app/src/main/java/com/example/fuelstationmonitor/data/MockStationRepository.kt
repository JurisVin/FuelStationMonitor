package com.example.fuelstationmonitor.data

import com.example.fuelstationmonitor.model.Station

class MockStationRepository : StationRepository {

    override suspend fun getNearbyStations(
        latitude: Double,
        longitude: Double
    ): List<Station> {

        return listOf(

            Station(
                id = "1",
                name = "Shell",
                address = "123 Main St",
                distanceMeters = 850.0,
                latitude = latitude,
                longitude = longitude,
                fuelTypes = listOf("Regular", "Diesel"),
                brand = "Shell",
                priceText = "$3.45",
                isOpenNow = true
            ),

            Station(
                id = "2",
                name = "Chevron",
                address = "456 Market Ave",
                distanceMeters = 1200.0,
                latitude = latitude,
                longitude = longitude,
                fuelTypes = listOf("Regular", "Premium", "Diesel"),
                brand = "Chevron",
                priceText = "$3.55",
                isOpenNow = true
            ),

            Station(
                id = "3",
                name = "Exxon",
                address = "789 Broadway",
                distanceMeters = 2300.0,
                latitude = latitude,
                longitude = longitude,
                fuelTypes = listOf("Regular", "Diesel"),
                brand = "Exxon",
                priceText = "$3.40",
                isOpenNow = false
            )

        )
    }
}