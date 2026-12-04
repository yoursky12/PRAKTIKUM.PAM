package data

import kotlin.test.Test
import kotlin.test.assertEquals

class StatusCodeTest {

    @Test
    fun ujiArtiStatusTermasuk301() {
        assertEquals("berhasil", artiStatus(200))
        assertEquals("pengalihan", artiStatus(301))
        assertEquals("tidak ditemukan", artiStatus(404))
        assertEquals("server bermasalah", artiStatus(500))
    }
}
