package com.example.latihan

fun ulangi(jumlah: Int, aksi: (Int) -> Unit) {
    for (indeks in 0 until jumlah) {
        aksi(indeks)
    }
}
