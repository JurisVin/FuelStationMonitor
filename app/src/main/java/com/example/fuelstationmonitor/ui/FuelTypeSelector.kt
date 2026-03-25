package com.example.fuelstationmonitor.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fuelstationmonitor.model.FuelType

@Composable
fun FuelTypeSelector(
    selectedFuelType: FuelType,
    onFuelTypeSelected: (FuelType) -> Unit
) {
    Row(
        modifier = Modifier
            .horizontalScroll(rememberScrollState())
            .padding(8.dp)
    ) {
        FuelType.values().forEach { fuelType ->
            FilterChip(
                modifier = Modifier
                    .padding(end = 8.dp)
                    .wrapContentWidth(),
                selected = fuelType == selectedFuelType,
                onClick = {
                    onFuelTypeSelected(fuelType)
                },
                label = {
                    Text(text = fuelType.name)
                },
                colors = FilterChipDefaults.filterChipColors()
            )
        }
    }
}