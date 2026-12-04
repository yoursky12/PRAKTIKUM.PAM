package data

import com.example.latihan.db.LaporKampusDb
import data.local.DriverFactory
import kotlin.test.Test
import kotlin.test.assertEquals

class LaporanDbTest {

    @Test
    fun ujiSimpanDuaKaliDanCetakHasil() {
        val db = LaporKampusDb(DriverFactory().createDriver())
        val q = db.laporanQueries

        q.simpan(1L, "AC GKU 1 R201 netes", "GKU 1 R201", 1L, "Baru")
        q.simpan(2L, "Lampu koridor mati", "GKU 2 Lt. 2", 2L, "Diproses")

        val hasil = q.semua().executeAsList()
        hasil.forEach { println(it) }

        assertEquals(2, hasil.size)
        assertEquals("Lampu koridor mati", hasil[0].judul)
        assertEquals("AC GKU 1 R201 netes", hasil[1].judul)
    }
}
