package com.apamatesoft.infrastructure.di

import com.apamatesoft.infrastructure.imp.emitter.CheckPointEmitterImp
import com.apamatesoft.kinetic.contract.emitter.CheckPointEmitter
import dev.icerock.moko.permissions.PermissionsController
import org.koin.dsl.module

/**
 * Koin module for emitter implementations.
 * 
 * Provides singleton instances of all emitters.
 */
val emitterModule = module {
    single<CheckPointEmitter> { 
        CheckPointEmitterImp(
            locationBridge = get(),
            rawLocationEmitter = get(),
            permissionsController = get()
        ) 
    }
}
