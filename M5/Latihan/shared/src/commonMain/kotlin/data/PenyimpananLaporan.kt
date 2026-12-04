package data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class Laporan(
    val judul: String,
    val lokasi: String,
    val prioritas: Int,
    val id: Int = 0,
    val status: String = "Baru",
)

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(
        listOf(
            Laporan(id = 1, judul = "AC GKU 1 R201 bocor", lokasi = "GKU 1 R201", prioritas = 1, status = "Baru"),
            Laporan(id = 2, judul = "Lampu koridor redup", lokasi = "GKU 2 Lt. 2", prioritas = 2, status = "Diproses"),
            Laporan(id = 7, judul = "Proyektor Labtek 1 mati", lokasi = "Labtek 1 R104", prioritas = 1, status = "Baru"),
        )
    )
    val daftar = _daftar.asStateFlow()

    fun tambah(laporan: Laporan) {
        _daftar.update { daftar ->
            val idBaru = if (laporan.id != 0) laporan.id else ((daftar.maxOfOrNull { it.id } ?: 0) + 1)
            listOf(laporan.copy(id = idBaru)) + daftar
        }
    }

    fun ubahStatus(id: Int, statusBaru: String) {
        _daftar.update { daftar ->
            daftar.map { item ->
                if (item.id == id) item.copy(status = statusBaru) else item
            }
        }
    }
}
