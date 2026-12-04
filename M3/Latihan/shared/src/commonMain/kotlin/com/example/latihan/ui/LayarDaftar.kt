package com.example.latihan.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.latihan.Laporan

private val pengaturanJarak = listOf(
    "spacedBy" to Arrangement.spacedBy(12.dp),
    "SpaceBetween" to Arrangement.SpaceBetween,
    "Center" to Arrangement.Center
)

@Composable
fun LayarDaftar(semua: List<Laporan>, kembali: () -> Unit) {
    var pilihan by remember { mutableIntStateOf(0) }
    var labelDiAtas by remember { mutableStateOf(true) }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.safeContentPadding()) {
            Row {
                pengaturanJarak.forEachIndexed { index, (nama, _) ->
                    TextButton(onClick = { pilihan = index }, enabled = pilihan != index) {
                        Text(nama)
                    }
                }
            }
            Column(
                modifier = Modifier.weight(1f).fillMaxSize().padding(16.dp),
                verticalArrangement = pengaturanJarak[pilihan].second
            ) {
                Text("LaporKampus", fontSize = 28.sp)
                Text("${semua.size} laporan aktif", color = Color.Gray)
                semua.take(3).forEachIndexed { index, laporan ->
                    Column {
                        Text(laporan.judul, style = MaterialTheme.typography.bodyLarge)
                        BarisLokasi(lokasi = laporan.lokasi, waktu = laporan.waktu)
                        if (index == 0) {
                            FotoLaporan(laporan, labelDiAtas)
                        }
                    }
                }
            }
            Row {
                TextButton(onClick = kembali) {
                    Text("Kembali")
                }
                if (semua.isNotEmpty()) {
                    TextButton(onClick = { labelDiAtas = !labelDiAtas }) {
                        Text("Tukar urutan Box")
                    }
                }
            }
        }
    }
}
