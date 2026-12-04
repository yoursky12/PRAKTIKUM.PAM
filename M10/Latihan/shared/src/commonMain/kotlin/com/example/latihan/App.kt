package com.example.latihan

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import data.local.DriverFactory
import di.buatDataModule
import di.uiModule
import navigation.RuteAsisten
import navigation.RuteBeranda
import navigation.RuteDetail
import navigation.RuteForm
import navigation.RuteProfil
import navigation.TAB
import navigation.pindahTab
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import ui.DaftarLaporanScreen
import ui.DetailLaporanScreen
import ui.DetailViewModel
import ui.FormLaporanScreen
import ui.LayarAsisten
import ui.LayarProfil

@Composable
@Preview
fun App(
    driverFactory: DriverFactory? = null,
    geminiApiKey: String = "",
) {
    KoinApplication(application = {
        modules(
            buatDataModule(driverFactory = driverFactory, geminiApiKey = geminiApiKey),
            uiModule,
        )
    }) {
        MaterialTheme {
            LaporKampusApp()
        }
    }
}

@Composable
private fun LaporKampusApp() {
    val nav = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val entry by nav.currentBackStackEntryAsState()
                TAB.forEach { tab ->
                    NavigationBarItem(
                        selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                        onClick = { pindahTab(nav, tab.rute) },
                        icon = {
                            Icon(
                                imageVector = tab.ikon,
                                contentDescription = tab.label,
                            )
                        },
                        label = { Text(tab.label) },
                    )
                }
            }
        },
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = RuteBeranda,
            modifier = Modifier.padding(padding),
        ) {
            composable<RuteBeranda> {
                DaftarLaporanScreen(
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) },
                )
            }

            composable<RuteDetail> { entry ->
                val rute: RuteDetail = entry.toRoute()
                val vm: DetailViewModel = koinViewModel(key = "detail_${rute.id}") {
                    parametersOf(rute.id)
                }
                val state by vm.uiState.collectAsState()

                DetailLaporanScreen(
                    state = state,
                    ubahStatus = vm::ubahStatus,
                    kembali = { nav.popBackStack() },
                )
            }

            composable<RuteForm> {
                FormLaporanScreen(
                    selesai = { nav.popBackStack() },
                )
            }

            composable<RuteAsisten> {
                LayarAsisten()
            }

            composable<RuteProfil> {
                LayarProfil()
            }
        }
    }
}
