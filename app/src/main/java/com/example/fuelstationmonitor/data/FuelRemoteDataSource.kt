package com.example.fuelstationmonitor.data

class FuelRemoteDataSource(
    private val apiService: FuelApiService
) {

    suspend fun loadFuelResponse(): FuelResponseDto {
        return apiService.getFuelResponse()
    }
}