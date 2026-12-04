package ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun FormLaporanScreen(vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() }) {
    val state by vm.uiState.collectAsState()

    Column(modifier = Modifier.safeContentPadding()) {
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
        Button(onClick = vm::kirim, enabled = state.bisaKirim) {
            Text(if (state.sedangMengirim) "Mengirim" else "Kirim")
        }
        state.pesan?.let { Text(it) }
    }
}
