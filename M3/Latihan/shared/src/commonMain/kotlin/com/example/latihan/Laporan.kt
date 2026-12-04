package com.example.latihan

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val waktu: String,
    val fotoUrl: String? = null,
    val status: StatusLaporan = StatusLaporan.Baru
)

enum class StatusLaporan {
    Baru,
    Diproses,
    Selesai
}
