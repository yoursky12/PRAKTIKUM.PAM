package ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun FormLaporan() {
    var judul by rememberSaveable { mutableStateOf("") }

    Column(modifier = Modifier.safeContentPadding()) {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") },
        )
        Text("${judul.length} dari 40 karakter")
    }
}
