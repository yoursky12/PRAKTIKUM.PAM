package ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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

    Column(modifier = Modifier.safeContentPadding()) {
        TextField(
            value = judul,
            onValueChange = setJudul,
            label = { Text("Judul") },
        )
        Text("${judul.length} dari 40 karakter")
    }
}
