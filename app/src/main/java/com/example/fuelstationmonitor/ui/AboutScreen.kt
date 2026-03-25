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

@Composable
fun AboutScreen(
    onBack: () -> Unit
) {
    Scaffold(
        modifier = Modifier.Companion.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier.Companion
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Fuel Station Monitor",
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = "Version: 1.0"
            )

            Text(
                text = "This application helps drivers monitor fuel prices at nearby stations."
            )

            Text(
                text = "Built with Kotlin and Jetpack Compose."
            )

            Text(
                text = "© 2026"
            )

            Button(
                onClick = onBack
            ) {
                Text("Back")
            }
        }
    }
}