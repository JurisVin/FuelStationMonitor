package com.example.fuelstationmonitor.model

data class FuelPrice(
    val stationId: String,
    val fuelType: String,
    val price: Double,
    val currency: String,
    val lastUpdated: Long
)