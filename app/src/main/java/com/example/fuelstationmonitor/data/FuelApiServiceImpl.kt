package com.example.fuelstationmonitor.data

class FuelApiServiceImpl(
    private val requestExecutor: suspend () -> FuelResponseDto
) : FuelApiService {

    override suspend fun getFuelResponse(): FuelResponseDto {
        return requestExecutor()
    }
}