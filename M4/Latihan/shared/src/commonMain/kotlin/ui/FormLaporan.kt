package ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier

@Composable
fun FormLaporan() {
    // 1. Objek state: baca dan ubah lewat judulState.value.
    // val judulState = rememberSaveable { mutableStateOf("") }

    // 2. Delegasi: baca dan ubah langsung lewat judul.
    // var judul by rememberSaveable { mutableStateOf("") }

    // 3. Destructuring: baca lewat judul dan ubah lewat setJudul.
    val (judul, setJudul) = rememberSaveable { mutableStateOf("") }

    val (lokasi, setLokasi) = rememberSaveable { mutableStateOf("") }
    val (deskripsi, setDeskripsi) = rememberSaveable { mutableStateOf("") }

    Column(modifier = Modifier.safeContentPadding()) {
        KolomTeks(label = "Judul", value = judul, onValueChange = setJudul)
        Text("${judul.length} dari 40 karakter")
        KolomTeks(label = "Lokasi", value = lokasi, onValueChange = setLokasi)
        KolomTeks(label = "Deskripsi", value = deskripsi, onValueChange = setDeskripsi)

        Button(
            onClick = {
                setJudul("")
                setLokasi("")
                setDeskripsi("")
            },
        ) {
            Text("Kosongkan")
        }
    }
}
