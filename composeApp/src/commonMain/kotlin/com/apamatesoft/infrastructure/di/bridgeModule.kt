package com.apamatesoft.infrastructure.di

import com.apamatesoft.kinetic.contract.bridge.AwaitBridge
import com.apamatesoft.kinetic.contract.bridge.PermissionsBridge
import com.apamatesoft.kinetic.contract.bridge.SensorsBridge
import com.apamatesoft.kinetic.contract.bridge.TimeBridge
import com.apamatesoft.kinetic.contract.bridge.UuidBridge
import com.apamatesoft.kinetic.contract.bridge.LocationBridge
import com.apamatesoft.infrastructure.imp.bridge.AwaitBridgeImp
import com.apamatesoft.infrastructure.imp.bridge.PermissionsBridgeImp
import com.apamatesoft.infrastructure.imp.bridge.SensorsBridgeImp
import com.apamatesoft.infrastructure.imp.bridge.TimeBridgeImp
import com.apamatesoft.infrastructure.imp.bridge.UuidBridgeImp
import com.apamatesoft.infrastructure.imp.bridge.LocationBridgeImp
import org.koin.dsl.module

/**
 * Koin module for bridge implementations.
 * 
 * Provides singleton instances of all bridge interfaces.
 */
val bridgeModule = module {
    single<PermissionsBridge> { PermissionsBridgeImp(get()) }
    single<SensorsBridge> { SensorsBridgeImp() }
    single<TimeBridge> { TimeBridgeImp() }
    single<AwaitBridge> { AwaitBridgeImp() }
    single<UuidBridge> { UuidBridgeImp(get()) }
    single<LocationBridge> { LocationBridgeImp(get()) }
}
