package ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import data.PenyimpananLaporan

@Composable
fun DaftarLaporanScreen(
    bukaDetail: (Int) -> Unit = {},
    bukaForm: () -> Unit = {},
) {
    val daftar by PenyimpananLaporan.daftar.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeContentPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Daftar Laporan",
            style = MaterialTheme.typography.headlineMedium,
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = bukaForm) {
                Text("Buat Laporan")
            }
            OutlinedButton(onClick = { bukaDetail(7) }) {
                Text("Detail 7")
            }
            OutlinedButton(onClick = { bukaDetail(999) }) {
                Text("Detail 999")
            }
        }

        if (daftar.isEmpty()) {
            Text("Belum ada laporan")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                itemsIndexed(daftar) { _, laporan ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { bukaDetail(laporan.id) }
                            .padding(vertical = 4.dp),
                    ) {
                        Text(laporan.judul, style = MaterialTheme.typography.titleMedium)
                        Text(laporan.lokasi)
                        Text("Prioritas: ${laporan.prioritas} • Status: ${laporan.status}")
                    }
                }
            }
        }
    }
}
