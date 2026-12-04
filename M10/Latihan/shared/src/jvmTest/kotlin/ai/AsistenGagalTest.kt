package ai

import kotlinx.coroutines.runBlocking
import ui.AsistenUiState
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class AsistenGagalTest {

    @Test
    fun asistenGagalSelaluMengembalikanFailure() = runBlocking {
        val asisten = AsistenGagal("Timeout jaringan")
        val hasil = asisten.sarankan("AC di GKU 1 R201 netes")

        assertTrue(hasil.isFailure)
        val state: AsistenUiState = hasil.fold(
            onSuccess = { AsistenUiState.Saran(it) },
            onFailure = { AsistenUiState.Gagal("Saran AI belum bisa dibuat. Isi form secara manual.") },
        )
        assertIs<AsistenUiState.Gagal>(state)
        assertEquals("Saran AI belum bisa dibuat. Isi form secara manual.", state.pesan)
    }
}
