package com.apamatesoft.infrastructure.di

import com.apamatesoft.kinetic.usecase.*
import org.koin.dsl.module

/**
 * Koin module for use case implementations.
 * 
 * Provides factory instances of all use cases.
 */
val useCaseModule = module {
    factory { StartCheckPointEmitterUseCase(get(), get()) }
    factory { UpdateRouteUseCase(get()) }
    factory { StartRouteUseCase(get(), get(), get(), get(), get()) }
    factory { StopCheckPointEmitterUseCase(get()) }
    factory { PauseCheckPointEmitterUseCase(get()) }
    factory { StopRouteUseCase(get()) }
    factory { DeleteRouteUseCase(get(), get()) }
}
