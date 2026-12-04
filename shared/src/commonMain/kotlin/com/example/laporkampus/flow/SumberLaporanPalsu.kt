package com.example.laporkampus.flow

import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.StatusLaporan
import com.example.laporkampus.model.label
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

object SumberLaporanPalsu {
    fun aliranStatus(jedaMs: Long = 300L): Flow<StatusLaporan> = flow {
        val urutan = listOf(
            StatusLaporan.Menunggu,
            StatusLaporan.Diproses,
            StatusLaporan.Selesai("Lampu sudah diganti"),
        )
        for (status in urutan) {
            delay(jedaMs)
            emit(status)
        }
    }

    /**
     * Setelah urutan filter & map ditukar (map lebih dulu daripada filter),
     * nilai di dalam filter sudah bertipe String sehingga pembandingannya juga String.
     */
    fun aliranLabelAktif(jedaMs: Long = 300L): Flow<String> =
        aliranStatus(jedaMs)
            .map { it.label() }
            .filter { it != StatusLaporan.Menunggu.label() }

    fun pantau(laporanAwal: Laporan, jedaMs: Long = 300L): Flow<Laporan> = flow {
        val daftarStatus = listOf(
            StatusLaporan.Menunggu,
            StatusLaporan.Diproses,
            StatusLaporan.Selesai("Petugas selesai menangani laporan"),
        )
        for (statusBaru in daftarStatus) {
            delay(jedaMs)
            emit(laporanAwal.copy(status = statusBaru))
        }
    }
}
