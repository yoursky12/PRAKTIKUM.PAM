package ui

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FormLaporanUiStateTest {

    @Test
    fun formKosongTidakBisaDikirim() {
        // Arrange
        val state = FormLaporanUiState()

        // Act
        val hasil = state.bisaKirim

        // Assert
        assertFalse(hasil)
    }

    @Test
    fun judulHanyaSpasiTidakBisaDikirim() {
        // Arrange
        val state = FormLaporanUiState(
            judul = "   ",
            lokasi = "GKU 1 R201",
        )

        // Act
        val hasil = state.bisaKirim

        // Assert
        assertFalse(hasil)
    }

    @Test
    fun judulDanLokasiTerisiBisaDikirim() {
        // Arrange
        val state = FormLaporanUiState(
            judul = "AC mati",
            lokasi = "GKU 1 R201",
        )

        // Act
        val hasil = state.bisaKirim

        // Assert
        assertTrue(hasil)
    }

    @Test
    fun sedangMengirimTidakBisaDikirimLagi() {
        // Arrange
        val state = FormLaporanUiState(
            judul = "AC mati",
            lokasi = "GKU 1 R201",
            sedangMengirim = true,
        )

        // Act
        val hasil = state.bisaKirim

        // Assert
        assertFalse(hasil)
    }
}
