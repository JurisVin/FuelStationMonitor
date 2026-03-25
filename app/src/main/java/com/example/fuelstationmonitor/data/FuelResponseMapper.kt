package com.example.fuelstationmonitor.data

import com.example.fuelstationmonitor.model.StationWithPrices

object FuelResponseMapper {

    fun map(dto: FuelResponseDto): List<StationWithPrices> {
        val pricesByStationId = dto.prices
            .map { priceDto -> PriceMapper.map(priceDto) }
            .groupBy { price -> price.stationId }

        return dto.stations.map { stationDto ->
            val station = StationMapper.map(stationDto)
            val prices = pricesByStationId[station.id].orEmpty()

            StationWithPrices(
                station = station,
                prices = prices
            )
        }
    }
}