package com.example.laporkampus.platform

import kotlin.math.hypot

data class Gedung(
    val nama: String,
    val x: Double,
    val y: Double,
)

fun gedungTerdekat(x: Double, y: Double, daftar: List<Gedung>): Gedung? =
    daftar.minByOrNull { gedung -> hypot(gedung.x - x, gedung.y - y) }
