package com.apamatesoft.infrastructure.di

import com.apamatesoft.infrastructure.imp.repository.checkpoint.CheckPointLocalSourceImp
import com.apamatesoft.infrastructure.imp.repository.route.RouteLocalSourceImp
import com.apamatesoft.kinetic.contract.repository.checkpoint.CheckPointLocalSource
import com.apamatesoft.kinetic.contract.repository.route.RouteLocalSource
import org.koin.dsl.module

/**
 * Koin module for data source implementations.
 * 
 * Provides singleton instances of all local and remote data sources.
 */
val dataSourceModule = module {
    single<RouteLocalSource> { RouteLocalSourceImp(get(), get()) }
    single<CheckPointLocalSource> { CheckPointLocalSourceImp(get()) }
}
