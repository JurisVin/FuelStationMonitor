package com.example.fuelstationmonitor.viewmodel

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fuelstationmonitor.data.SettingsDataStore
import com.example.fuelstationmonitor.model.FuelType
import com.example.fuelstationmonitor.model.UserSettings
import kotlinx.coroutines.launch

class SettingsViewModel(
    applicationContext: Context
) : ViewModel() {

    private val settingsDataStore = SettingsDataStore(applicationContext)

    private val settingsState = mutableStateOf(UserSettings())

    init {
        viewModelScope.launch {
            settingsDataStore.userSettingsFlow.collect { settings ->
                settingsState.value = settings
            }
        }
    }

    fun getSettings(): UserSettings {
        return settingsState.value
    }

    fun setSelectedFuelType(fuelType: FuelType) {
        viewModelScope.launch {
            settingsDataStore.setSelectedFuelType(fuelType)
        }
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsDataStore.setNotificationsEnabled(enabled)
        }
    }

    fun setRefreshIntervalHours(hours: Int) {
        viewModelScope.launch {
            settingsDataStore.setRefreshIntervalHours(hours)
        }
    }
}