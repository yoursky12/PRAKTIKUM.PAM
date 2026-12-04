package ui

import data.Laporan

sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data object Kosong : DaftarUiState
    data class Berhasil(val daftar: List<Laporan>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}
