package platform

interface Pemberitahu {
    fun tampilkan(judul: String, isi: String)
}

class PemberitahuPalsu : Pemberitahu {
    val riwayat = mutableListOf<String>()

    override fun tampilkan(judul: String, isi: String) {
        riwayat += "$judul: $isi"
    }
}
