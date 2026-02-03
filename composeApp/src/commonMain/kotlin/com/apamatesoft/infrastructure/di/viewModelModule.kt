package com.apamatesoft.infrastructure.di

import com.apamatesoft.infrastructure.ui.screen.home.HomeViewModel
import com.apamatesoft.infrastructure.ui.screen.history.HistoryViewModel
import com.apamatesoft.infrastructure.ui.screen.routedetails.RouteDetailsViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

/**
 * Koin module for ViewModel implementations.
 * 
 * Provides viewModel instances using Koin's viewModel DSL.
 */
val viewModelModule = module {
    factory { HomeViewModel(get(), get(), get(), get()) }
    factory { HistoryViewModel(get(), get()) }
    factory { RouteDetailsViewModel(get()) }
}
