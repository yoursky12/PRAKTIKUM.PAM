package ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.Laporan
import data.Sumber
import data.SumberLaporanOffline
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

    init {
        if (sumber is SumberLaporanOffline) {
            sumber.ambilDraf()?.let { (judulTersimpan, lokasiTersimpan) ->
                _uiState.update {
                    it.copy(judul = judulTersimpan, lokasi = lokasiTersimpan)
                }
            }
        }
    }

    fun ubahJudul(teks: String) {
        val baru = teks.take(40)
        _uiState.update { it.copy(judul = baru, pesan = null) }
        simpanDrafOtomatis()
    }

    fun ubahLokasi(teks: String) {
        _uiState.update { it.copy(lokasi = teks, pesan = null) }
        simpanDrafOtomatis()
    }

    fun lampirkanFoto(foto: ByteArray?) {
        _uiState.update { it.copy(foto = foto) }
    }

    private fun simpanDrafOtomatis() {
        if (sumber is SumberLaporanOffline) {
            val state = _uiState.value
            sumber.simpanDraf(state.judul, state.lokasi)
        }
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
                if (sumber is SumberLaporanOffline) {
                    sumber.hapusDraf()
                }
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
