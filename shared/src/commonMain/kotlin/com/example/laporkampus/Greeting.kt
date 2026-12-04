package com.example.laporkampus

class Greeting {
    private val platform = getPlatform()

    fun greet(nama: String = "M Faza Prasetyo"): String {
        return "Halo, $nama!"
    }

    fun platformInfo(): String {
        return platform.name
    }
}
