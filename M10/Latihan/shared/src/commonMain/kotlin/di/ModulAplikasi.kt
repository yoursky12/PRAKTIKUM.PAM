package di

import ai.AsistenGemini
import ai.AsistenLaporan
import ai.AsistenPalsu
import com.example.latihan.db.LaporKampusDb
import data.Laporan
import data.Sumber
import data.SumberLaporanJaringan
import data.SumberLaporanOffline
import data.local.DriverFactory
import data.network.LaporanApi
import data.network.buatClient
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import ui.AsistenViewModel
import ui.DaftarViewModel
import ui.DetailViewModel
import ui.FormLaporanViewModel

fun buatDataModule(
    driverFactory: DriverFactory? = null,
    geminiApiKey: String = "",
) = module {
    single { buatClient() }
    single { LaporanApi(get()) }
    single<Sumber<Laporan>> {
        val api = get<LaporanApi>()
        if (driverFactory != null) {
            val db = LaporKampusDb(driverFactory.createDriver())
            SumberLaporanOffline(db = db, api = api)
        } else {
            SumberLaporanJaringan(api)
        }
    }
    single<AsistenLaporan> {
        if (geminiApiKey.isNotBlank()) {
            AsistenGemini(get(), geminiApiKey)
        } else {
            AsistenPalsu()
        }
    }
}

val dataModule = buatDataModule()

val uiModule = module {
    viewModel { DaftarViewModel(get()) }
    viewModel { FormLaporanViewModel(get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { (id: Int) -> DetailViewModel(id) }
}
