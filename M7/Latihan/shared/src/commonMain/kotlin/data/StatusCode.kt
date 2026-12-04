package data

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "berhasil"
    in 300..399 -> "pengalihan"
    401, 403 -> "akses ditolak"
    404 -> "tidak ditemukan"
    in 400..499 -> "permintaan salah"
    in 500..599 -> "server bermasalah"
    else -> "tidak dikenal"
}
