package com.example.fuelstationmonitor.ui

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun RefreshButton(
    onRefresh: () -> Unit
) {
    Button(
        onClick = { onRefresh() }
    ) {
        Text(text = "Refresh prices")
    }
}