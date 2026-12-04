package com.example.laporkampus.model

data class Produk(
    val nama: String,
    val harga: Int,
)

fun namaProdukDiAtas(daftar: List<Produk>, batasHarga: Int): List<String> =
    daftar
        .filter { it.harga > batasHarga }
        .sortedBy { it.harga }
        .map { it.nama }
