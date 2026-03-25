package com.example.fuelstationmonitor.ui

object StationUiMapper {

    fun map(
        id: String,
        name: String,
        address: String,
        distanceMeters: Double,
        fuelTypes: List<String>,
        priceText: String? = null,
        brand: String? = null,
        isOpenNow: Boolean? = null
    ): StationUiModel {
        return StationUiModel(
            id = id,
            name = name,
            address = address,
            distanceKm = distanceMeters / 1000.0,
            fuelTypes = fuelTypes,
            priceText = priceText,
            brand = brand,
            isOpenNow = isOpenNow
        )
    }

    fun mapList(
        stations: List<StationUiModel>
    ): List<StationUiModel> {
        return stations
    }
}