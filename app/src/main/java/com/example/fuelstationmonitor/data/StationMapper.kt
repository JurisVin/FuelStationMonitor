package com.example.fuelstationmonitor.data

import com.example.fuelstationmonitor.model.FuelStation

object StationMapper {

    fun map(dto: StationDto): FuelStation {
        return FuelStation(
            id = dto.id,
            name = dto.name,
            brand = dto.brand,
            latitude = dto.latitude,
            longitude = dto.longitude,
            fuelPrice = 0.0,
            lastUpdated = 0L
        )
    }
}