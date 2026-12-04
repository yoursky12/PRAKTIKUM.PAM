package com.example.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ui.DaftarLaporanScreen
import ui.FormLaporanScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        var diForm by rememberSaveable { mutableStateOf(false) }

        Column(
            modifier = Modifier.fillMaxSize().safeContentPadding().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Button(onClick = { diForm = !diForm }) {
                Text(if (diForm) "Lihat daftar laporan" else "Buat laporan")
            }

            if (diForm) {
                FormLaporanScreen()
            } else {
                DaftarLaporanScreen()
            }
        }
    }
}
