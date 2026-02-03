package com.apamatesoft.infrastructure.di

import com.apamatesoft.kinetic.db.KineticDatabase
import com.apamatesoft.infrastructure.localStorage.DatabaseDriverFactory
import org.koin.dsl.module

/**
 * Koin module for local storage (Room database) dependencies.
 * 
 * Provides singleton instances of database, DAOs, and related components.
 * The database builder is platform-specific (expect/actual).
 */
val localStorageModule = module {
    single { 
        KineticDatabase(
            driver = get<DatabaseDriverFactory>().createDriver()
        ) 
    }
    
    single { get<KineticDatabase>().routesQueries }
    single { get<KineticDatabase>().checkPointsQueries }
}
