package com.example.latihan

import ai.AsistenGemini
import ai.AsistenLaporan
import ai.AsistenPalsu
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.latihan.db.LaporKampusDb
import data.Laporan
import data.Sumber
import data.SumberLaporanJaringan
import data.SumberLaporanOffline
import data.local.DriverFactory
import data.network.LaporanApi
import data.network.buatClient
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import navigation.RuteAsisten
import navigation.RuteBeranda
import navigation.RuteDetail
import navigation.RuteForm
import navigation.RuteProfil
import navigation.TAB
import navigation.pindahTab
import ui.AsistenViewModel
import ui.DaftarLaporanScreen
import ui.DaftarViewModel
import ui.DetailLaporanScreen
import ui.DetailViewModel
import ui.FormLaporanScreen
import ui.FormLaporanViewModel
import ui.LayarAsisten
import ui.LayarProfil
import di.buatDataModule
import di.uiModule
import org.koin.compose.KoinApplication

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
            LaporKampusApp(driverFactory = driverFactory, geminiApiKey = geminiApiKey)
        }
    }
}

@Composable
private fun LaporKampusApp(
    driverFactory: DriverFactory? = null,
    geminiApiKey: String = "",
) {
        val sumber: Sumber<Laporan> = remember(driverFactory) {
            val api = LaporanApi()
            if (driverFactory != null) {
                val db = LaporKampusDb(driverFactory.createDriver())
                SumberLaporanOffline(db = db, api = api)
            } else {
                SumberLaporanJaringan(api)
            }
        }
        val asisten: AsistenLaporan = remember(geminiApiKey) {
            AsistenGemini(buatClient(), geminiApiKey)
        }
        val nav = rememberNavController()

        Scaffold(
            bottomBar = {
                NavigationBar {
                    val entry by nav.currentBackStackEntryAsState()
                    TAB.forEach { tab ->
                        NavigationBarItem(
                            selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                            onClick = {
                                pindahTab(nav, tab.rute)
                            },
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
                    val vm = viewModel { DaftarViewModel(sumber) }

                    DaftarLaporanScreen(
                        vm = vm,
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
                    val vm = viewModel(key = "detail_${rute.id}") {
                        DetailViewModel(rute.id)
                    }
                    val state by vm.uiState.collectAsState()

                    DetailLaporanScreen(
                        state = state,
                        ubahStatus = vm::ubahStatus,
                        kembali = {
                            nav.popBackStack()
                        },
                    )
                }

                composable<RuteForm> {
                    val vm = viewModel { FormLaporanViewModel(sumber) }

                    FormLaporanScreen(
                        vm = vm,
                        selesai = {
                            nav.popBackStack()
                        },
                    )
                }

                composable<RuteAsisten> {
                    val vm = viewModel { AsistenViewModel(asisten) }
                    LayarAsisten(vm = vm)
                }

                composable<RuteProfil> {
                    LayarProfil()
                }
            }
        }
    }
