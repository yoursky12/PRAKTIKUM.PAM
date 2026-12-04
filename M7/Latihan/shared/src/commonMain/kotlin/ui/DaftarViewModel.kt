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
import kotlinx.coroutines.launch

class DaftarViewModel(
    private val sumber: Sumber<Laporan>
) : ViewModel() {

    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState = _uiState.asStateFlow()

    init {
        if (sumber is SumberLaporanOffline) {
            viewModelScope.launch {
                sumber.pantauSemua().collect { list ->
                    if (list.isNotEmpty()) {
                        _uiState.value = DaftarUiState.Berhasil(list)
                    }
                }
            }
        }
        muat()
    }

    fun muat() {
        viewModelScope.launch {
            if (_uiState.value !is DaftarUiState.Berhasil) {
                _uiState.value = DaftarUiState.Memuat
            }
            try {
                if (sumber is SumberLaporanOffline) {
                    sumber.segarkan()
                    val lokal = sumber.semua()
                    _uiState.value = if (lokal.isEmpty()) {
                        DaftarUiState.Kosong
                    } else {
                        DaftarUiState.Berhasil(lokal)
                    }
                } else {
                    val hasil = sumber.semua()
                    _uiState.value = if (hasil.isEmpty()) {
                        DaftarUiState.Kosong
                    } else {
                        DaftarUiState.Berhasil(hasil)
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (_uiState.value !is DaftarUiState.Berhasil) {
                    _uiState.value = DaftarUiState.Gagal(pesanUntuk(e))
                }
            }
        }
    }
}
