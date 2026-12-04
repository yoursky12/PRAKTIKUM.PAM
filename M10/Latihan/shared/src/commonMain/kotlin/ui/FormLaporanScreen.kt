package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import platform.TombolAmbilFoto
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FormLaporanScreen(
    selesai: () -> Unit = {},
    vm: FormLaporanViewModel = koinViewModel(),
) {
    val state by vm.uiState.collectAsState()

    LaunchedEffect(state.pesan) {
        if (state.pesan == "Laporan terkirim") {
            selesai()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeContentPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Form Laporan",
            style = MaterialTheme.typography.headlineMedium,
        )
        KolomTeks(
            label = "Judul",
            value = state.judul,
            onValueChange = vm::ubahJudul,
            pesanGalat = state.galatJudul,
        )
        KolomTeks(
            label = "Lokasi",
            value = state.lokasi,
            onValueChange = vm::ubahLokasi,
        )
        TombolAmbilFoto(onFoto = vm::lampirkanFoto)
        state.foto?.let { bytes ->
            Text("Foto terlampir, ${bytes.size / 1024} KB")
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = vm::kirim, enabled = state.bisaKirim) {
                Text(if (state.sedangMengirim) "Mengirim" else "Kirim")
            }
            OutlinedButton(onClick = selesai) {
                Text("Kembali")
            }
        }
        state.pesan?.let { Text(it) }
    }
}
