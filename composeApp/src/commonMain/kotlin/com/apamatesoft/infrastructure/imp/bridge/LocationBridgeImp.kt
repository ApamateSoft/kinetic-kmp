package com.apamatesoft.infrastructure.imp.bridge

import com.apamatesoft.infrastructure.native.LocationNative
import com.apamatesoft.kinetic.contract.bridge.LocationBridge
import com.apamatesoft.kinetic.core.entity.Coordinate

/**
 * Implementation of LocationBridge that delegates to native platform APIs for maximum precision.
 */
class LocationBridgeImp(
    private val locationNative: LocationNative
) : LocationBridge {
    override fun distanceBetween(from: Coordinate, to: Coordinate): Double {
        return locationNative.distanceBetween(from, to)
    }
}
