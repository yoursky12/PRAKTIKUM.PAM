package data.model

import data.Laporan
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int,
    @SerialName("title") val judul: String,
    @SerialName("body") val lokasi: String,
)

@Serializable
data class LaporanBaruDto(
    @SerialName("title") val judul: String,
    @SerialName("body") val lokasi: String,
    val userId: Int = 1,
)

fun LaporanDto.keLaporan() = Laporan(
    id = id,
    judul = judul,
    lokasi = lokasi,
    prioritas = 2,
    status = "Baru",
)
