package com.example.fuelstationmonitor.ui

data class StationUiModel(
    val id: String,
    val name: String,
    val address: String,
    val distanceKm: Double,
    val fuelTypes: List<String>,
    val priceText: String? = null,
    val brand: String? = null,
    val isOpenNow: Boolean? = null
)