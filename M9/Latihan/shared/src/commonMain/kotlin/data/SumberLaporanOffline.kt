package data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.latihan.db.LaporKampusDb
import data.model.LaporanBaruDto
import data.model.keLaporan
import data.network.LaporanApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val api: LaporanApi,
) : Sumber<Laporan> {

    private val q = db.laporanQueries
    private val qDraf = db.drafQueries

    fun ambilDraf(): Pair<String, String>? =
        qDraf.ambil().executeAsOneOrNull()?.let { it.judul to it.lokasi }

    fun simpanDraf(judul: String, lokasi: String) {
        qDraf.simpan(judul = judul, lokasi = lokasi)
    }

    fun hapusDraf() {
        qDraf.hapus()
    }

    fun pantauSemua(): Flow<List<Laporan>> =
        q.semua().asFlow().mapToList(Dispatchers.Default).map { baris ->
            baris.map {
                Laporan(
                    id = it.id.toInt(),
                    judul = it.judul,
                    lokasi = it.lokasi,
                    prioritas = it.prioritas.toInt(),
                    status = it.status,
                )
            }
        }

    suspend fun segarkan() {
        val dariServer = api.semua().map { it.keLaporan() }
        db.transaction {
            q.hapusSemua()
            dariServer.forEach { item ->
                q.simpan(
                    id = item.id.toLong(),
                    judul = item.judul,
                    lokasi = item.lokasi,
                    prioritas = item.prioritas.toLong(),
                    status = item.status,
                )
            }
        }
    }

    override suspend fun semua(): List<Laporan> =
        q.semua().executeAsList().map {
            Laporan(
                id = it.id.toInt(),
                judul = it.judul,
                lokasi = it.lokasi,
                prioritas = it.prioritas.toInt(),
                status = it.status,
            )
        }

    override suspend fun ambil(id: Int): Laporan {
        val baris = q.byId(id.toLong()).executeAsOneOrNull()
        return if (baris != null) {
            Laporan(
                id = baris.id.toInt(),
                judul = baris.judul,
                lokasi = baris.lokasi,
                prioritas = baris.prioritas.toInt(),
                status = baris.status,
            )
        } else {
            api.ambil(id).keLaporan()
        }
    }

    override fun pantau(id: Int): Flow<Laporan> =
        pantauSemua().map { list -> list.first { it.id == id } }

    override suspend fun kirim(baru: Laporan): Laporan {
        val terkirim = api.kirim(
            LaporanBaruDto(judul = baru.judul, lokasi = baru.lokasi)
        ).keLaporan()
        q.simpan(
            id = terkirim.id.toLong(),
            judul = terkirim.judul,
            lokasi = terkirim.lokasi,
            prioritas = terkirim.prioritas.toLong(),
            status = terkirim.status,
        )
        return terkirim
    }
}
