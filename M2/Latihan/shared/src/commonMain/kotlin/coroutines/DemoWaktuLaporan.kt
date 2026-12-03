package coroutines

import kotlin.time.measureTime
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import model.Laporan

private suspend fun ambilDetail(): Laporan {
    delay(1_000)
    return Laporan(7, "Proyektor mati", "GKU 1 R201", null)
}

private suspend fun ambilRiwayat(): List<String> {
    delay(1_500)
    return listOf("Laporan diterima")
}

suspend fun main() {
    val bersamaan = measureTime {
        coroutineScope {
            val detail = async { ambilDetail() }
            val riwayat = async { ambilRiwayat() }
            detail.await()
            riwayat.await()
        }
    }
    val berurutan = measureTime {
        ambilDetail()
        ambilRiwayat()
    }

    println("Bersamaan: ${bersamaan.inWholeMilliseconds} ms")
    println("Berurutan: ${berurutan.inWholeMilliseconds} ms")
}
