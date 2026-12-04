package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import data.PenyimpananLaporan

@Composable
fun DaftarLaporanScreen() {
    val daftar by PenyimpananLaporan.daftar.collectAsState()

    if (daftar.isEmpty()) {
        Text("Belum ada laporan")
    } else {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(daftar) { laporan ->
                Column {
                    Text(laporan.judul, style = MaterialTheme.typography.titleMedium)
                    Text(laporan.lokasi)
                    Text("Prioritas: ${laporan.prioritas}")
                }
            }
        }
    }
}
