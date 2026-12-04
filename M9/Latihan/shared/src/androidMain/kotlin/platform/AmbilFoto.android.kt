package platform

import android.graphics.Bitmap
import androidx.compose.runtime.Composable
import ui.TombolFoto
import java.io.ByteArrayOutputStream

@Composable
actual fun TombolAmbilFoto(onFoto: (ByteArray?) -> Unit) {
    TombolFoto { bitmap ->
        val bytes = bitmap?.let { b ->
            val keluar = ByteArrayOutputStream()
            b.compress(Bitmap.CompressFormat.JPEG, 85, keluar)
            keluar.toByteArray()
        }
        onFoto(bytes)
    }
}
