package coroutines

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import model.Laporan

actual suspend fun muatDetail(): Laporan = withContext(Dispatchers.IO) {
    simulasiMuatDetail()
}
