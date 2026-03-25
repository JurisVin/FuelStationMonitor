package com.example.fuelstationmonitor.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LoadingView() {

    Column(
        modifier = Modifier.Companion
            .fillMaxWidth()
            .wrapContentSize(Alignment.Companion.Center)
            .padding(16.dp),
        horizontalAlignment = Alignment.Companion.CenterHorizontally
    ) {

        CircularProgressIndicator()

        Text(
            text = "Loading...",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.Companion.padding(top = 12.dp)
        )
    }
}