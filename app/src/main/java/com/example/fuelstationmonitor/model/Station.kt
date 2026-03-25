package com.example.fuelstationmonitor.model

data class Station(
    val id: String,
    val name: String,
    val address: String,
    val distanceMeters: Double,
    val latitude: Double,
    val longitude: Double,
    val fuelTypes: List<String> = emptyList(),
    val brand: String? = null,
    val priceText: String? = null,
    val isOpenNow: Boolean? = null
)