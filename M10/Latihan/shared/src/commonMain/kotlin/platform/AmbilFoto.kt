package platform

import androidx.compose.runtime.Composable

@Composable
expect fun TombolAmbilFoto(onFoto: (ByteArray?) -> Unit)
