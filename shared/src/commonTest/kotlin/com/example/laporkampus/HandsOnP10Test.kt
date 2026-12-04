package com.example.laporkampus

import com.example.laporkampus.latihan.Counter
import com.example.laporkampus.latihan.FakeLogSink
import com.example.laporkampus.latihan.LogSink
import com.example.laporkampus.latihan.SessionLogger
import com.example.laporkampus.latihan.latihanKoinModule
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNotSame

class CounterTest {
    @Test
    fun tambahKurangDanResetBerfungsiDenganBenar() {
        val counter = Counter(awal = 1)
        counter.tambah()
        assertEquals(2, counter.nilai)

        counter.kurang()
        assertEquals(1, counter.nilai)

        counter.reset()
        assertEquals(0, counter.nilai)

        counter.kurang()
        assertEquals(0, counter.nilai)
    }
}

class SessionLoggerTest {
    @Test
    fun catatMasukDanKeluarMemperbaruiLogDanJumlahSesi() {
        val sink = FakeLogSink()
        val logger = SessionLogger(sink)

        logger.catatMasuk("faza")
        logger.catatMasuk("bimo")
        assertEquals(2, logger.jumlahSesiAktif())

        logger.catatKeluar("bimo")
        assertEquals(1, logger.jumlahSesiAktif())
        assertEquals(
            listOf("MASUK: faza", "MASUK: bimo", "KELUAR: bimo"),
            sink.catatan,
        )
    }
}

class KoinModuleTest : KoinTest {
    @BeforeTest
    fun mulai() {
        stopKoin()
        startKoin { modules(latihanKoinModule) }
    }

    @AfterTest
    fun selesai() {
        stopKoin()
    }

    @Test
    fun koinResolvesSingleDanFactoryDenganBenar() {
        val sink = get<LogSink>()
        val logger = get<SessionLogger>()
        assertIs<FakeLogSink>(sink)

        logger.catatMasuk("jova")
        assertEquals(listOf("MASUK: jova"), sink.catatan)

        val c1 = get<Counter>()
        val c2 = get<Counter>()
        assertNotSame(c1, c2)
    }
}
