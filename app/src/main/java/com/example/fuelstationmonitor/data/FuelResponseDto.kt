package com.example.fuelstationmonitor.data

data class FuelResponseDto(
    val stations: List<StationDto>,
    val prices: List<PriceDto>
)

data class StationDto(
    val id: String,
    val name: String,
    val brand: String,
    val latitude: Double,
    val longitude: Double
)

data class PriceDto(
    val stationId: String,
    val fuelType: String,
    val price: Double,
    val currency: String,
    val lastUpdated: Long
)