package com.apamatesoft.infrastructure.imp.bridge

import com.apamatesoft.kinetic.contract.bridge.SensorsBridge

/**
 * Implementation of SensorsBridge.
 * 
 * Currently mocked to always return true for GPS availability and active state.
 * This should be replaced with actual platform-specific implementations.
 */
class SensorsBridgeImp : SensorsBridge {

    override fun hasDeviceGps(): Boolean {
        // TODO: Implement actual GPS hardware detection
        return true
    }

    override fun isGpsActive(): Boolean {
        // TODO: Implement actual GPS state checking
        return true
    }

}
