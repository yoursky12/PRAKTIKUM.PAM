package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun DaftarLaporanScreen(
    bukaDetail: (Int) -> Unit = {},
    bukaForm: () -> Unit = {},
    vm: DaftarViewModel = koinViewModel(),
) {
    val state by vm.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeContentPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        SapaanPelapor("Mahasiswa ITERA")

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

        when (val s = state) {
            DaftarUiState.Memuat -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator()
                }
            }

            DaftarUiState.Kosong -> {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Belum ada laporan.")
                    Button(onClick = vm::muat) {
                        Text("Muat ulang")
                    }
                }
            }

            is DaftarUiState.Berhasil -> {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(s.daftar, key = { it.id }) { laporan ->
                        KartuLaporan(
                            laporan = laporan,
                            onKlik = { bukaDetail(laporan.id) },
                        )
                    }
                }
            }

            is DaftarUiState.Gagal -> {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = s.pesan,
                        color = MaterialTheme.colorScheme.error,
                    )
                    Button(onClick = vm::muat) {
                        Text("Coba lagi")
                    }
                }
            }
        }
    }
}
