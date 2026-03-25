package com.example.fuelstationmonitor.model

data class FuelStation(
    val id: String,
    val name: String,
    val brand: String,
    val latitude: Double,
    val longitude: Double,
    val fuelPrice: Double,
    val lastUpdated: Long
)