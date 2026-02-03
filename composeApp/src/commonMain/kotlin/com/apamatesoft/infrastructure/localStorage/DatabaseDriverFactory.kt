package com.apamatesoft.infrastructure.localStorage

import app.cash.sqldelight.db.SqlDriver

/**
 * Interface for creating SQLDelight database driver.
 */
interface DatabaseDriverFactory {
    fun createDriver(): SqlDriver
}
