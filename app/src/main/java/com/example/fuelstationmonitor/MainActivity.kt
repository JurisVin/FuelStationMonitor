package com.example.fuelstationmonitor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.fuelstationmonitor.ui.AboutScreen
import com.example.fuelstationmonitor.ui.Navigation
import com.example.fuelstationmonitor.ui.SettingsScreen
import com.example.fuelstationmonitor.ui.StationListScreen
import com.example.fuelstationmonitor.ui.theme.FuelStationMonitorTheme
import com.example.fuelstationmonitor.viewmodel.SettingsViewModel
import com.example.fuelstationmonitor.viewmodel.StationListViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val settingsViewModel = SettingsViewModel(applicationContext)
        val stationListViewModel = StationListViewModel()

        setContent {
            FuelStationMonitorTheme {

                val currentScreen = remember {
                    mutableStateOf(Navigation.STATION_LIST)
                }

                when (currentScreen.value) {

                    Navigation.STATION_LIST -> {
                        StationListScreen(
                            onOpenSettings = {
                                currentScreen.value = Navigation.SETTINGS
                            },
                            onOpenAbout = {
                                currentScreen.value = Navigation.ABOUT
                            },
                            viewModel = stationListViewModel,
                            settingsViewModel = settingsViewModel
                        )
                    }

                    Navigation.SETTINGS -> {
                        SettingsScreen(
                            onBack = {
                                currentScreen.value = Navigation.STATION_LIST
                            },
                            viewModel = settingsViewModel
                        )
                    }

                    Navigation.ABOUT -> {
                        AboutScreen(
                            onBack = {
                                currentScreen.value = Navigation.STATION_LIST
                            }
                        )
                    }
                }
            }
        }
    }
}