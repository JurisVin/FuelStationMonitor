package com.example.fuelstationmonitor.data

interface FuelApiService {

    suspend fun getFuelResponse(): FuelResponseDto
}