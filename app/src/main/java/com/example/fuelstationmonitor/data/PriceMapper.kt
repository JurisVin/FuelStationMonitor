package com.example.fuelstationmonitor.data

import com.example.fuelstationmonitor.model.FuelPrice

object PriceMapper {

    fun map(dto: PriceDto): FuelPrice {
        return FuelPrice(
            stationId = dto.stationId,
            fuelType = dto.fuelType,
            price = dto.price,
            currency = dto.currency,
            lastUpdated = dto.lastUpdated
        )
    }
}