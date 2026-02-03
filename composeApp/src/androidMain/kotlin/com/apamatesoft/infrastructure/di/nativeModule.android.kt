package com.apamatesoft.infrastructure.di

import com.apamatesoft.infrastructure.native.UuidNative
import com.apamatesoft.infrastructure.localStorage.DatabaseDriverFactory
import dev.icerock.moko.permissions.PermissionsController
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

import com.apamatesoft.infrastructure.localStorage.AndroidDatabaseDriverFactory

/**
 * Android-specific Koin module for native implementations.
 * 
 * Provides platform-specific dependencies like PermissionsController and UuidNative.
 */
import com.apamatesoft.infrastructure.native.AndroidUuidNative
import com.apamatesoft.infrastructure.native.AndroidLocationNative
import com.apamatesoft.infrastructure.native.LocationNative

actual val nativeModule = module {
    single { PermissionsController(androidContext()) }
    single<UuidNative> { AndroidUuidNative() }
    single<LocationNative> { AndroidLocationNative() }
    single<DatabaseDriverFactory> { AndroidDatabaseDriverFactory(androidContext()) }
    single<com.apamatesoft.kinetic.contract.emitter.RawLocationEmitter> {
        com.apamatesoft.infrastructure.imp.emitter.AndroidRawLocationEmitter(
            com.google.android.gms.location.LocationServices.getFusedLocationProviderClient(androidContext())
        )
    }
}
