package com.example.fuelstationmonitor.di

import com.example.fuelstationmonitor.data.MockStationRepository
import com.example.fuelstationmonitor.data.RealStationRepository
import com.example.fuelstationmonitor.data.StationRepository

object RepositoryModule {

    fun provideMockStationRepository(): StationRepository {
        return MockStationRepository()
    }

    fun provideRealStationRepository(): StationRepository {
        return RealStationRepository()
    }
}