package data

import data.model.LaporanBaruDto
import data.network.LaporanApi
import data.network.buatClient
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class LaporanApiTest {

    @Test
    fun ujiGetSemuaGetSatuDanPost() = runBlocking {
        val client = buatClient()
        try {
            val api = LaporanApi(client)

            val semua = api.semua()
            assertTrue(semua.isNotEmpty())

            val satu = api.ambil(1)
            assertEquals(1, satu.id)

            val terkirim = api.kirim(LaporanBaruDto(judul = "AC rusak", lokasi = "GKU 1 R201"))
            assertEquals("AC rusak", terkirim.judul)
        } finally {
            client.close()
        }
    }
}
