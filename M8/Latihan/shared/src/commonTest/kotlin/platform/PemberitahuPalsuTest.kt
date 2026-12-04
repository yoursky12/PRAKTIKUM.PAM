package platform

import kotlin.test.Test
import kotlin.test.assertEquals

class PemberitahuPalsuTest {

    @Test
    fun ujiPemberitahuPalsuMenyimpanPesan() {
        val pemberitahu = PemberitahuPalsu()

        pemberitahu.tampilkan("Laporan #7", "Diproses")
        pemberitahu.tampilkan("Laporan #7", "Selesai")

        assertEquals(2, pemberitahu.riwayat.size)
        assertEquals("Laporan #7: Diproses", pemberitahu.riwayat[0])
        assertEquals("Laporan #7: Selesai", pemberitahu.riwayat[1])
    }
}
