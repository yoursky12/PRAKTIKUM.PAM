package com.example.latihan

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import navigation.RuteBeranda
import navigation.RuteDetail
import navigation.RuteForm
import ui.DaftarLaporanScreen
import ui.DetailLaporanScreen
import ui.FormLaporanScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        val nav = rememberNavController()

        NavHost(
            navController = nav,
            startDestination = RuteBeranda,
        ) {
            composable<RuteBeranda> {
                DaftarLaporanScreen(
                    bukaDetail = { id ->
                        nav.navigate(RuteDetail(id))
                    },
                    bukaForm = {
                        nav.navigate(RuteForm)
                    },
                )
            }

            composable<RuteDetail> { entry ->
                val rute: RuteDetail = entry.toRoute()

                DetailLaporanScreen(
                    id = rute.id,
                    kembali = {
                        nav.popBackStack()
                    },
                )
            }

            composable<RuteForm> {
                FormLaporanScreen(
                    selesai = {
                        nav.popBackStack()
                    },
                )
            }
        }
    }
}
