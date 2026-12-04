package com.example.laporkampus.db

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver

actual class DriverFactory(
    private val context: Context,
    private val namaBerkas: String = "lapor_kampus.db",
) {
    actual fun createDriver(): SqlDriver =
        AndroidSqliteDriver(LaporDatabase.Schema, context, namaBerkas)
}
