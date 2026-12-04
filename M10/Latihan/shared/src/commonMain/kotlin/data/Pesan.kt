package data

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException

fun pesanUntuk(e: Throwable): String = when (e) {
    is HttpRequestTimeoutException -> "Koneksi lambat, coba lagi."
    is ClientRequestException -> when (e.response.status.value) {
        401, 403 -> "Akses ditolak."
        404 -> "Data tidak ditemukan."
        else -> "Permintaan gagal (${e.response.status.value})."
    }
    is ServerResponseException -> "Server sedang bermasalah, coba lagi nanti."
    else -> "Tidak bisa terhubung ke server. Periksa koneksi internet."
}
