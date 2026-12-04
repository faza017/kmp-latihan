package com.example.laporkampus

class JVMPlatform : Platform {
    override val name: String =
        "Desktop JVM (${System.getProperty("os.name")}, Java ${System.getProperty("java.version")})"
}

actual fun getPlatform(): Platform = JVMPlatform()
