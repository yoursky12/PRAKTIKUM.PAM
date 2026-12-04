package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LayarAsisten(vm: AsistenViewModel = koinViewModel()) {
    var deskripsi by rememberSaveable { mutableStateOf("") }
    var saranDipakai by rememberSaveable { mutableStateOf<String?>(null) }
    val uiState by vm.ui.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Asisten Kampus",
            style = MaterialTheme.typography.headlineMedium,
        )

        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi kerusakan fasilitas") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
        )

        Button(
            onClick = {
                saranDipakai = null
                vm.minta(deskripsi)
            },
            enabled = deskripsi.isNotBlank() && uiState != AsistenUiState.Memuat,
        ) {
            Text(if (uiState == AsistenUiState.Memuat) "Memuat..." else "Minta Saran AI")
        }

        when (val state = uiState) {
            AsistenUiState.Kosong -> {
                Text("Belum ada saran. Tulis deskripsi kerusakan lalu tekan Minta Saran AI.")
            }

            AsistenUiState.Memuat -> {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    CircularProgressIndicator()
                    Text("Meminta saran AI...")
                }
            }

            is AsistenUiState.Saran -> {
                KartuSaran(
                    saran = state.isi,
                    onPakai = {
                        saranDipakai = "Saran dipakai: ${state.isi.kategori} | ${state.isi.gedung} | Urgensi ${state.isi.urgensi}"
                        vm.abaikan()
                    },
                    onAbaikan = {
                        saranDipakai = null
                        vm.abaikan()
                    },
                )
            }

            is AsistenUiState.Gagal -> {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(state.pesan, color = MaterialTheme.colorScheme.error)
                    OutlinedButton(onClick = { vm.minta(deskripsi) }) {
                        Text("Coba Lagi")
                    }
                }
            }
        }

        saranDipakai?.let { info ->
            Text(info, color = MaterialTheme.colorScheme.primary)
        }
    }
}
