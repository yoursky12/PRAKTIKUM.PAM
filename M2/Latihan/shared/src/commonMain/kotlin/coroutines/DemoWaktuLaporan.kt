package coroutines

import kotlin.time.measureTime
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay

private suspend fun ambilRiwayat(waktuTungguMs: Long = 1_500): List<String> {
    delay(waktuTungguMs)
    return listOf("Laporan diterima")
}

suspend fun main() {
    val bersamaan = measureTime {
        coroutineScope {
            val detail = async { muatDetail() }
            val riwayat = async { ambilRiwayat() }
            detail.await()
            riwayat.await()
        }
    }
    val berurutan = measureTime {
        muatDetail()
        ambilRiwayat()
    }
    val langsungAwait = measureTime {
        coroutineScope {
            async { muatDetail() }.await()
            async { ambilRiwayat(waktuTungguMs = 800) }.await()
        }
    }

    println("Bersamaan: ${bersamaan.inWholeMilliseconds} ms")
    println("Berurutan: ${berurutan.inWholeMilliseconds} ms")
    println("Langsung await (riwayat 800 ms): ${langsungAwait.inWholeMilliseconds} ms")
}
