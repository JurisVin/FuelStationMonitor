package com.example.fuelstationmonitor.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fuelstationmonitor.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    viewModel: SettingsViewModel
) {
    val settings = viewModel.getSettings()

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Settings",
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = "Fuel type: ${settings.selectedFuelType.displayName}"
            )

            Text(
                text = "Notifications: ${settings.notificationsEnabled}"
            )

            Text(
                text = "Refresh interval: ${settings.refreshIntervalHours} hours"
            )

            Button(
                onClick = onBack
            ) {
                Text("Back")
            }
        }
    }
}