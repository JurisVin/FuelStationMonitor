package com.example.fuelstationmonitor.data

import com.example.fuelstationmonitor.model.FuelPrice
import com.example.fuelstationmonitor.model.FuelStation
import com.example.fuelstationmonitor.model.FuelType
import com.example.fuelstationmonitor.model.StationWithPrices

class FuelRepository(
    private val remoteDataSource: FuelRemoteDataSource? = null
) {

    suspend fun getStationsWithPrices(): List<StationWithPrices> {
        return tryLoadRemoteStationsWithPrices() ?: getMockStationsWithPrices()
    }

    private suspend fun tryLoadRemoteStationsWithPrices(): List<StationWithPrices>? {
        val response = remoteDataSource?.loadFuelResponse() ?: return null
        return FuelResponseMapper.map(response)
    }

    private fun getMockStationsWithPrices(): List<StationWithPrices> {
        val now = System.currentTimeMillis()

        val stations = listOf(
            FuelStation(
                id = "1",
                name = "Circle K Reykjavik",
                brand = "Circle K",
                latitude = 64.1466,
                longitude = -21.9426,
                fuelPrice = 0.0,
                lastUpdated = now
            ),
            FuelStation(
                id = "2",
                name = "N1 Kopavogur",
                brand = "N1",
                latitude = 64.1128,
                longitude = -21.9123,
                fuelPrice = 0.0,
                lastUpdated = now
            ),
            FuelStation(
                id = "3",
                name = "Olis Hafnarfjordur",
                brand = "Olis",
                latitude = 64.0671,
                longitude = -21.9377,
                fuelPrice = 0.0,
                lastUpdated = now
            )
        )

        val prices = listOf(
            FuelPrice(
                stationId = "1",
                fuelType = FuelType.PETROL_95.name,
                price = 2.34,
                currency = "EUR",
                lastUpdated = now
            ),
            FuelPrice(
                stationId = "1",
                fuelType = FuelType.PETROL_98.name,
                price = 2.48,
                currency = "EUR",
                lastUpdated = now
            ),
            FuelPrice(
                stationId = "1",
                fuelType = FuelType.DIESEL.name,
                price = 2.21,
                currency = "EUR",
                lastUpdated = now
            ),
            FuelPrice(
                stationId = "2",
                fuelType = FuelType.PETROL_95.name,
                price = 2.31,
                currency = "EUR",
                lastUpdated = now
            ),
            FuelPrice(
                stationId = "2",
                fuelType = FuelType.PETROL_98.name,
                price = 2.45,
                currency = "EUR",
                lastUpdated = now
            ),
            FuelPrice(
                stationId = "2",
                fuelType = FuelType.DIESEL.name,
                price = 2.19,
                currency = "EUR",
                lastUpdated = now
            ),
            FuelPrice(
                stationId = "3",
                fuelType = FuelType.PETROL_95.name,
                price = 2.29,
                currency = "EUR",
                lastUpdated = now
            ),
            FuelPrice(
                stationId = "3",
                fuelType = FuelType.PETROL_98.name,
                price = 2.43,
                currency = "EUR",
                lastUpdated = now
            ),
            FuelPrice(
                stationId = "3",
                fuelType = FuelType.DIESEL.name,
                price = 2.17,
                currency = "EUR",
                lastUpdated = now
            )
        )

        return stations.map { station ->
            StationWithPrices(
                station = station,
                prices = prices.filter { price ->
                    price.stationId == station.id
                }
            )
        }
    }
}