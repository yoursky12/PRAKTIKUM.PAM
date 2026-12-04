package platform

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
actual fun TombolAmbilFoto(onFoto: (ByteArray?) -> Unit) {
    Button(onClick = { onFoto(null) }) {
        Text("Ambil foto bukti")
    }
}
