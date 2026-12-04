package ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val foto: ByteArray? = null,
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null,
) {
    private val judulMemenuhiMinimum: Boolean
        get() = judul.trim().length >= 3

    val galatJudul: String?
        get() = if (judul.isNotEmpty() && !judulMemenuhiMinimum) "Minimal 3 huruf" else null

    val bisaKirim: Boolean
        get() = !sedangMengirim && judulMemenuhiMinimum && lokasi.isNotBlank()
}
