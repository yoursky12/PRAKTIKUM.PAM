package com.example.latihan.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.latihan.Laporan

@Composable
fun LayarKartuLaporan(contoh: List<Laporan>, kembali: () -> Unit) {
    var detail by remember { mutableStateOf<Laporan?>(null) }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .safeContentPadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Kartu laporan", style = MaterialTheme.typography.headlineSmall)
            contoh.getOrNull(0)?.let { KartuLaporan(it) }
            contoh.getOrNull(1)?.let { KartuLaporan(it, ringkas = true) }
            contoh.getOrNull(2)?.let { laporan ->
                Text("Ketuk kartu untuk membuka detail")
                KartuLaporan(laporan, onKlik = { detail = laporan })
            }
            TextButton(onClick = kembali) { Text("Kembali") }
        }
    }

    detail?.let { laporan ->
        AlertDialog(
            onDismissRequest = { detail = null },
            title = { Text(laporan.judul) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    BarisLokasi(laporan.lokasi, laporan.waktu)
                    LabelStatus(laporan.status)
                }
            },
            confirmButton = {
                TextButton(onClick = { detail = null }) { Text("Tutup") }
            }
        )
    }
}
