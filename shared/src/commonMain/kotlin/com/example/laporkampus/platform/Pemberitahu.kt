package com.example.laporkampus.platform

interface Pemberitahu {
    fun kirim(judul: String, pesan: String)
}

class PemberitahuPalsu : Pemberitahu {
    val pesanTerkirim: MutableList<String> = mutableListOf()

    override fun kirim(judul: String, pesan: String) {
        pesanTerkirim.add("$judul: $pesan")
    }
}
