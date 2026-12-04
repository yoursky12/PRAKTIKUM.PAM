package navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController

data class Tab(
    val label: String,
    val ikon: ImageVector,
    val rute: Any,
)

val TAB = listOf(
    Tab("Beranda", Icons.Default.Home, RuteBeranda),
    Tab("Asisten", Icons.Default.AutoAwesome, RuteAsisten),
    Tab("Profil", Icons.Default.Person, RuteProfil),
)

fun pindahTab(nav: NavHostController, tujuan: Any) {
    nav.navigate(tujuan) {
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
