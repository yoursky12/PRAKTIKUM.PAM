package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailLaporanScreen(
    state: DetailUiState,
    ubahStatus: (String) -> Unit,
    kembali: () -> Unit,
) {
    when (state) {
        DetailUiState.Memuat -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator()
            }
        }

        DetailUiState.TidakDitemukan -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeContentPadding()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = "Laporan tidak ditemukan",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.error,
                )
                Button(onClick = kembali) {
                    Text("Kembali")
                }
            }
        }

        is DetailUiState.Ada -> {
            val laporan = state.laporan
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeContentPadding()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = "Detail Laporan #${laporan.id}",
                    style = MaterialTheme.typography.headlineMedium,
                )
                Text(
                    text = laporan.judul,
                    style = MaterialTheme.typography.titleLarge,
                )
                Text("Lokasi: ${laporan.lokasi}")
                Text("Prioritas: ${laporan.prioritas}")
                Text("Status: ${laporan.status}")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { ubahStatus("Diproses") }) {
                        Text("Tandai Diproses")
                    }
                    Button(onClick = { ubahStatus("Selesai") }) {
                        Text("Tandai Selesai")
                    }
                }
                Button(onClick = kembali) {
                    Text("Kembali")
                }
            }
        }
    }
}
