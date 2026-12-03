package com.example.latihan.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun TombolAksi() {
    Column {
        Button(onClick = {}) {
            Text("Kirim laporan")
        }
        OutlinedButton(onClick = {}) {
            Text("Simpan draf")
        }
        TextButton(onClick = {}) {
            Text("Batal")
        }
    }
}
