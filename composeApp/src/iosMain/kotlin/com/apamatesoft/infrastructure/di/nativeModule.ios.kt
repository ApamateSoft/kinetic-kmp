package com.apamatesoft.infrastructure.di

import com.apamatesoft.infrastructure.native.UuidNative
import com.apamatesoft.infrastructure.localStorage.DatabaseDriverFactory
import com.apamatesoft.infrastructure.localStorage.IosDatabaseDriverFactory
import com.apamatesoft.infrastructure.native.IosUuidNative
import dev.icerock.moko.permissions.PermissionsController as CommonPermissionsController
import dev.icerock.moko.permissions.ios.PermissionsController as IosPermissionsController
import org.koin.dsl.module
import com.apamatesoft.infrastructure.native.IosUuidNative

import com.apamatesoft.infrastructure.native.IosLocationNative
import com.apamatesoft.infrastructure.native.LocationNative

/**
 * iOS-specific Koin module for native implementations.
 *
 * Provides platform-specific dependencies like PermissionsController and UuidNative.
 */
actual val nativeModule = module {
    single<CommonPermissionsController> { IosPermissionsController() }
    single<UuidNative> { IosUuidNative() }
    single<LocationNative> { IosLocationNative() }
    single<DatabaseDriverFactory> { IosDatabaseDriverFactory() }
    single<com.apamatesoft.kinetic.contract.emitter.RawLocationEmitter> { com.apamatesoft.infrastructure.imp.emitter.IosRawLocationEmitter() }
}
