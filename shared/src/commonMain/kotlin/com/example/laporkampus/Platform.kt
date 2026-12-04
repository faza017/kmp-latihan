package com.example.laporkampus

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
