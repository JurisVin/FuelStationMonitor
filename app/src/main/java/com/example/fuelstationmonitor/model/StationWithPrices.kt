package com.example.fuelstationmonitor.model

data class StationWithPrices(
    val station: FuelStation,
    val prices: List<FuelPrice>
)