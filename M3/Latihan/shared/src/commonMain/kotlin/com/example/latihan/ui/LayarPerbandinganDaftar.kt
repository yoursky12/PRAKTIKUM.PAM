package com.example.latihan.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.latihan.Laporan

private val laporanContoh = List(200) { indeks ->
    val id = 200 - indeks
    Laporan(id, "Laporan ke-$id", "GKU ${indeks % 3 + 1}", "08.10")
}

@Composable
fun LayarPerbandinganDaftar(kembali: () -> Unit) {
    var pakaiLazyColumn by remember { mutableStateOf(false) }
    val jarakKartu = Arrangement.spacedBy(12.dp)

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.safeContentPadding()) {
            Row {
                TextButton(onClick = { pakaiLazyColumn = false }, enabled = pakaiLazyColumn) {
                    Text("Column + forEach")
                }
                TextButton(onClick = { pakaiLazyColumn = true }, enabled = !pakaiLazyColumn) {
                    Text("LazyColumn")
                }
            }
            Text("${laporanContoh.size} laporan", modifier = Modifier.padding(horizontal = 16.dp))
            if (pakaiLazyColumn) {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = jarakKartu
                ) {
                    items(laporanContoh, key = { it.id }) { laporan ->
                        KartuLaporan(laporan)
                    }
                }
            } else {
                Column(
                    modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = jarakKartu
                ) {
                    laporanContoh.forEach { laporan ->
                        KartuLaporan(laporan)
                    }
                }
            }
            TextButton(onClick = kembali) { Text("Kembali") }
        }
    }
}
