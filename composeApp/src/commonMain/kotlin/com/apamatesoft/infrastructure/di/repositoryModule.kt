package com.apamatesoft.infrastructure.di

import com.apamatesoft.kinetic.contract.repository.checkpoint.CheckPointRepository
import com.apamatesoft.kinetic.contract.repository.route.RouteRepository
import org.koin.dsl.module

/**
 * Koin module for repository implementations.
 * 
 * Provides singleton instances of all repositories.
 * Repositories use delegation to expose LocalSource and RemoteSource methods.
 */
val repositoryModule = module {
    single { RouteRepository(get()) }
    single { CheckPointRepository(get()) }
}
