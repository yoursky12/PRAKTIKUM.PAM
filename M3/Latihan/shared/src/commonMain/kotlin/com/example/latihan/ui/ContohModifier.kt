package com.example.latihan.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ContohModifier() {
    val warna = MaterialTheme.colorScheme
    Box(
        modifier = Modifier
            .background(warna.surfaceVariant)
            .padding(16.dp)
            .background(warna.primaryContainer)
            .padding(8.dp)
    ) {
        Text("Contoh Modifier", color = warna.onPrimaryContainer)
    }
}
