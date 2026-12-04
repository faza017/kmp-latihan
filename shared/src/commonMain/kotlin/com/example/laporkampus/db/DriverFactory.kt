package com.example.laporkampus.db

import app.cash.sqldelight.db.SqlDriver

expect class DriverFactory {
    fun createDriver(): SqlDriver
}

fun buatDatabase(driverFactory: DriverFactory): LaporDatabase =
    LaporDatabase(driverFactory.createDriver())
