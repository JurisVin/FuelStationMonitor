package com.example.fuelstationmonitor.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.fuelstationmonitor.model.FuelType
import com.example.fuelstationmonitor.model.UserSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.settingsDataStore by preferencesDataStore(name = "user_settings")

class SettingsDataStore(
    private val context: Context
) {

    private object Keys {
        val SELECTED_FUEL_TYPE: Preferences.Key<String> =
            stringPreferencesKey("selected_fuel_type")

        val NOTIFICATIONS_ENABLED: Preferences.Key<Boolean> =
            booleanPreferencesKey("notifications_enabled")

        val REFRESH_INTERVAL_HOURS: Preferences.Key<Int> =
            intPreferencesKey("refresh_interval_hours")
    }

    val userSettingsFlow: Flow<UserSettings> = context.settingsDataStore.data.map { preferences ->
        UserSettings(
            selectedFuelType = preferences[Keys.SELECTED_FUEL_TYPE]
                ?.toFuelTypeOrDefault()
                ?: FuelType.DIESEL,
            notificationsEnabled = preferences[Keys.NOTIFICATIONS_ENABLED] ?: true,
            refreshIntervalHours = preferences[Keys.REFRESH_INTERVAL_HOURS] ?: 6
        )
    }

    suspend fun setSelectedFuelType(fuelType: FuelType) {
        context.settingsDataStore.edit { preferences ->
            preferences[Keys.SELECTED_FUEL_TYPE] = fuelType.name
        }
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.settingsDataStore.edit { preferences ->
            preferences[Keys.NOTIFICATIONS_ENABLED] = enabled
        }
    }

    suspend fun setRefreshIntervalHours(hours: Int) {
        context.settingsDataStore.edit { preferences ->
            preferences[Keys.REFRESH_INTERVAL_HOURS] = hours
        }
    }

    private fun String.toFuelTypeOrDefault(): FuelType {
        return try {
            FuelType.valueOf(this)
        } catch (_: IllegalArgumentException) {
            FuelType.DIESEL
        }
    }
}