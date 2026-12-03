# Tugas Praktikum PAM - MyFirstKMPApp

## Identitas Mahasiswa
* **Nama:** Frichintia Niken G.N.
* **NIM:** 124140106
* **Kelas:** RC

## Deskripsi Proyek
**MyFirstKMPApp** merupakan aplikasi lintas platform sederhana berbasis **Kotlin Multiplatform (KMP)** dan **Compose Multiplatform**. Aplikasi ini menampilkan identitas mahasiswa (Nama dan NIM) serta mendeteksi nama platform/sistem operasi perangkat secara dinamis menggunakan mekanisme `expect`/`actual`.

## Struktur Kode Utama (`commonMain`)
* **`App.kt`**: Mengatur tampilan antarmuka utama (*UI*) berbasis Material 3 yang menampilkan teks sapaan nama, NIM, serta informasi platform yang sedang digunakan melalui fungsi `getPlatform().name`.
* **`Platform.kt`**: Mendefinisikan *interface* `Platform` dan deklarasi `expect fun getPlatform(): Platform` sebagai kontrak untuk mengambil informasi sistem operasi pada masing-masing target platform.
* **`Greeting.kt`**: Kelas penghubung yang memanggil fungsi `getPlatform()` untuk mendapatkan nama platform perangkat dan meneruskannya ke fungsi sapaan.
* **`GreetingUtil.kt`**: Menyediakan fungsi utilitas `sayHello(to: String)` untuk memformat teks sapaan.

## Target yang Berhasil Dijalankan
* **Android** (dijalankan melalui Android Emulator di Android Studio)
