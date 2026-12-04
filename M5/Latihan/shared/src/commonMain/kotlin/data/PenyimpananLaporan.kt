package data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class Laporan(
    val judul: String,
    val lokasi: String,
    val prioritas: Int,
)

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow<List<Laporan>>(emptyList())
    val daftar = _daftar.asStateFlow()

    fun tambah(laporan: Laporan) {
        _daftar.update { daftar -> listOf(laporan) + daftar }
    }
}
