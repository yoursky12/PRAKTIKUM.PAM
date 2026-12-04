package ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.Laporan
import data.Sumber
import data.pesanUntuk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel(
    private val sumber: Sumber<Laporan>
) : ViewModel() {

    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) {
        _uiState.update { it.copy(judul = teks.take(40), pesan = null) }
    }

    fun ubahLokasi(teks: String) {
        _uiState.update { it.copy(lokasi = teks, pesan = null) }
    }

    fun kirim() {
        val saatIni = _uiState.value
        if (!saatIni.bisaKirim) return

        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true, pesan = null) }

            _uiState.value = try {
                sumber.kirim(
                    Laporan(
                        judul = saatIni.judul.trim(),
                        lokasi = saatIni.lokasi.trim(),
                        prioritas = saatIni.prioritas,
                    )
                )
                FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                saatIni.copy(
                    sedangMengirim = false,
                    pesan = pesanUntuk(e),
                )
            }
        }
    }
}
