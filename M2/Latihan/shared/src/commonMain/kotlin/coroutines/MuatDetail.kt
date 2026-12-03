package coroutines

import kotlinx.coroutines.delay
import model.Laporan

expect suspend fun muatDetail(): Laporan

internal suspend fun simulasiMuatDetail(): Laporan {
    delay(1_000)
    return Laporan(7, "Proyektor mati", "GKU 1 R201", null)
}
