package com.example.latihan.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.latihan.StatusLaporan

@Composable
fun LabelStatus(status: StatusLaporan) {
    val warna = when (status) {
        StatusLaporan.Baru -> Color(0xFFE6E2D6)
        StatusLaporan.Diproses -> Color(0xFFF6EDCF)
        StatusLaporan.Selesai -> Color(0xFFDCEFD6)
    }

    Text(
        text = status.name,
        color = Color.Black,
        fontSize = 12.sp,
        modifier = Modifier
            .background(warna, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}
