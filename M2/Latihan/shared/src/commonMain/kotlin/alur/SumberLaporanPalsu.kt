package alur

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import model.Laporan
import model.StatusLaporan

class SumberLaporanPalsu {
    fun pantau(laporan: Laporan): Flow<Laporan> = flow {
        emit(laporan.copy(status = StatusLaporan.Baru))
        delay(500)
        emit(laporan.copy(status = StatusLaporan.Diproses("Pak Joko")))
        delay(500)
        emit(laporan.copy(status = StatusLaporan.Selesai("Proyektor diganti")))
    }
}
