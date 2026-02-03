package com.apamatesoft.infrastructure.localStorage

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.apamatesoft.kinetic.db.KineticDatabase

class AndroidDatabaseDriverFactory(private val context: Context) : DatabaseDriverFactory {
    override fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(KineticDatabase.Schema, context, "kinetic.db")
    }
}
