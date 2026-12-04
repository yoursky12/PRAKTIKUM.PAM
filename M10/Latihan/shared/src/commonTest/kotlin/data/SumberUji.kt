package data

import kotlinx.coroutines.flow.flowOf

class SumberUji : Sumber<Laporan> {
    val terkirim = mutableListOf<Laporan>()
    var gagal = false

    override suspend fun semua(): List<Laporan> {
        if (gagal) error("internet kampus mati")
        return terkirim.toList()
    }

    override suspend fun ambil(id: Int): Laporan {
        if (gagal) error("internet kampus mati")
        return terkirim.first { it.id == id }
    }

    override fun pantau(id: Int) = flowOf(terkirim.first { it.id == id })

    override suspend fun kirim(baru: Laporan): Laporan {
        if (gagal) error("internet kampus mati")
        val hasil = baru.copy(id = terkirim.size + 1)
        terkirim += hasil
        return hasil
    }
}
