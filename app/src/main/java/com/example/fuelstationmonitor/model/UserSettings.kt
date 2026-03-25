package com.example.fuelstationmonitor.model

data class UserSettings(
    val selectedFuelType: FuelType = FuelType.DIESEL,
    val notificationsEnabled: Boolean = true,
    val refreshIntervalHours: Int = 6
)