package ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.Laporan
import data.PenyimpananLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.getAndUpdate
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) {
        _uiState.update { it.copy(judul = teks.take(40)) }
    }

    fun ubahLokasi(teks: String) {
        _uiState.update { it.copy(lokasi = teks) }
    }

    fun kirim() {
        val stateSebelumKirim = _uiState.getAndUpdate { state ->
            if (state.bisaKirim) state.copy(sedangMengirim = true) else state
        }
        if (!stateSebelumKirim.bisaKirim) return

        viewModelScope.launch {
            delay(800)
            PenyimpananLaporan.tambah(
                Laporan(
                    judul = stateSebelumKirim.judul,
                    lokasi = stateSebelumKirim.lokasi,
                    prioritas = stateSebelumKirim.prioritas,
                ),
            )
            _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
        }
    }
}
