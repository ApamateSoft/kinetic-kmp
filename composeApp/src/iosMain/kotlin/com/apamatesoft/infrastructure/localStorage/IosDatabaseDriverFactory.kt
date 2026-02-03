package com.apamatesoft.infrastructure.localStorage

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.apamatesoft.kinetic.db.KineticDatabase

class IosDatabaseDriverFactory : DatabaseDriverFactory {
    override fun createDriver(): SqlDriver {
        return NativeSqliteDriver(KineticDatabase.Schema, "kinetic.db")
    }
}
