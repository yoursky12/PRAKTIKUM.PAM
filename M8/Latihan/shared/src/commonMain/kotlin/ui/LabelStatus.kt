package ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LabelStatus(status: String) {
    val warna = when (status) {
        "Diproses" -> Color(0xFFF6EDCF)
        "Selesai" -> Color(0xFFDCEFD6)
        else -> Color(0xFFE6E2D6)
    }

    Text(
        text = status,
        color = Color.Black,
        fontSize = 12.sp,
        modifier = Modifier
            .background(warna, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp),
    )
}
