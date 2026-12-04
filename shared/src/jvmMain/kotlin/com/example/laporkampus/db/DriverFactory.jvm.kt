package com.example.laporkampus.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.io.File

private fun defaultDesktopDbPath(): String {
    val home = System.getProperty("user.home") ?: "."
    return File(File(home, ".laporkampus"), "lapor_kampus.db").absolutePath
}

actual class DriverFactory(
    private val filePath: String = defaultDesktopDbPath(),
) {
    actual fun createDriver(): SqlDriver {
        if (filePath == JdbcSqliteDriver.IN_MEMORY) {
            return JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY).also { driver ->
                LaporDatabase.Schema.create(driver)
            }
        }
        val dbFile = File(filePath)
        dbFile.parentFile?.mkdirs()
        val perluBuatSkema = !dbFile.exists() || dbFile.length() == 0L
        val driver = JdbcSqliteDriver("jdbc:sqlite:${dbFile.absolutePath}")
        if (perluBuatSkema) {
            LaporDatabase.Schema.create(driver)
        }
        return driver
    }
}
