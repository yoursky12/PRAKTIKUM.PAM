package com.example.latihan

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.latihan.ui.ContohModifier
import com.example.latihan.ui.LayarDaftar
import com.example.latihan.ui.LayarKartuLaporan
import com.example.latihan.ui.LayarPerbandinganDaftar
import com.example.latihan.ui.SapaanPelapor
import com.example.latihan.ui.TombolAksi
import org.jetbrains.compose.resources.painterResource

import latihan.shared.generated.resources.Res
import latihan.shared.generated.resources.compose_multiplatform

private val contohLaporan = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", "08.10"),
    Laporan(2, "AC mati", "GKU 2 R305", "09.20", status = StatusLaporan.Diproses),
    Laporan(3, "Keran bocor", "Perpustakaan", "10.30", status = StatusLaporan.Selesai)
)

@Composable
private fun TampilkanSapaan() {
    SapaanPelapor(nama = "Niken")
}

@Composable
@Preview
fun App() {
    MaterialTheme {
        var bukaDaftar by remember { mutableStateOf(false) }
        var bukaKartu by remember { mutableStateOf(false) }
        var bukaPerbandingan by remember { mutableStateOf(false) }
        if (bukaPerbandingan) {
            LayarPerbandinganDaftar(kembali = { bukaPerbandingan = false })
            return@MaterialTheme
        }
        if (bukaKartu) {
            LayarKartuLaporan(contohLaporan, kembali = { bukaKartu = false })
            return@MaterialTheme
        }
        if (bukaDaftar) {
            val laporanAktif = contohLaporan
                .filter { it.status != StatusLaporan.Selesai }
                .sortedByDescending { it.id }
            LayarDaftar(
                semua = laporanAktif,
                kembali = { bukaDaftar = false }
            )
            return@MaterialTheme
        }
        var showContent by remember { mutableStateOf(false) }
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            TampilkanSapaan()
            TombolAksi()
            ContohModifier()
            Button(onClick = { bukaDaftar = true }) {
                Text("Buka daftar laporan")
            }
            Button(onClick = { bukaKartu = true }) {
                Text("Buka contoh kartu")
            }
            Button(onClick = { bukaPerbandingan = true }) {
                Text("Bandingkan 200 laporan")
            }
            Button(onClick = { showContent = !showContent }) {
                Text("Click me!")
            }
            AnimatedVisibility(showContent) {
                val greeting = remember { Greeting().greet() }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(painterResource(Res.drawable.compose_multiplatform), null)
                    Text("Compose: $greeting")
                }
            }
        }
    }
}
