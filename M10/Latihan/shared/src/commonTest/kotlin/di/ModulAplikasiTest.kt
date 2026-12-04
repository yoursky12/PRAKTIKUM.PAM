package di

import ai.AsistenGagal
import ai.AsistenLaporan
import data.Laporan
import data.Sumber
import data.SumberUji
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import ui.AsistenUiState
import ui.AsistenViewModel
import ui.FormLaporanViewModel
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs

val modulUji = module {
    single<Sumber<Laporan>> { SumberUji() }
    single<AsistenLaporan> { AsistenGagal() }
}

class ModulAplikasiTest : KoinTest {

    @BeforeTest
    fun mulai() {
        startKoin {
            modules(uiModule, modulUji)
        }
    }

    @AfterTest
    fun selesai() = stopKoin()

    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormLaporanViewModel>()
        assertFalse(vm.uiState.value.bisaKirim)
    }

    @Test
    fun asistenViewModelDirakitKoin() {
        val vm = get<AsistenViewModel>()
        assertIs<AsistenUiState.Kosong>(vm.ui.value)
    }
}
