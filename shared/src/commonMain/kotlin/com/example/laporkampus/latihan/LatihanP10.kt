package com.example.laporkampus.latihan

import org.koin.dsl.module

class Counter(awal: Int = 0) {
    var nilai: Int = awal
        private set

    fun tambah() {
        nilai += 1
    }

    fun kurang() {
        if (nilai > 0) nilai -= 1
    }

    fun reset() {
        nilai = 0
    }
}

interface LogSink {
    fun tulis(pesan: String)
}

class FakeLogSink : LogSink {
    val catatan: MutableList<String> = mutableListOf()

    override fun tulis(pesan: String) {
        catatan.add(pesan)
    }
}

class SessionLogger(private val sink: LogSink) {
    private val sesiAktif = mutableSetOf<String>()

    fun catatMasuk(pengguna: String) {
        sesiAktif.add(pengguna)
        sink.tulis("MASUK: $pengguna")
    }

    fun catatKeluar(pengguna: String) {
        sesiAktif.remove(pengguna)
        sink.tulis("KELUAR: $pengguna")
    }

    fun jumlahSesiAktif(): Int = sesiAktif.size
}

val latihanKoinModule = module {
    single<LogSink> { FakeLogSink() }
    single { SessionLogger(get()) }
    factory { Counter() }
}
