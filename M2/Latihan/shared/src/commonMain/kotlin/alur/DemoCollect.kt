package alur

import kotlin.time.measureTime
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import model.Laporan
import model.StatusLaporan
import model.label

suspend fun main() {
    val laporan = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
    val aliran = SumberLaporanPalsu().pantau(laporan).map { it.status }

    println("Collect pertama")
    val pertama = measureTime {
        aliran.collect { println(it.label()) }
    }
    println("Durasi pertama: ${pertama.inWholeMilliseconds} ms")

    println("Collect kedua")
    val kedua = measureTime {
        aliran.collect { println(it.label()) }
    }
    println("Durasi kedua: ${kedua.inWholeMilliseconds} ms")

    println("Filter sebelum map")
    aliran
        .filter { it is StatusLaporan.Diproses }
        .map { it.label() }
        .collect { println(it) }

    println("Map sebelum filter")
    aliran
        .map { it.label() }
        .filter { it.startsWith("Ditangani ") }
        .collect { println(it) }
}
