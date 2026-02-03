package com.apamatesoft.infrastructure.di

import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

/**
 * Initializes Koin dependency injection.
 * 
 * This function should be called at application startup to configure
 * all Koin modules.
 * 
 * @param appDeclaration Optional additional Koin configuration
 */
fun initKoin(appDeclaration: KoinAppDeclaration = {}) {
    startKoin {
        appDeclaration()
        modules(
            nativeModule,
            bridgeModule,
            localStorageModule,
            dataSourceModule,
            repositoryModule,
            emitterModule,
            useCaseModule,
            viewModelModule
        )
    }
}
