package com.apamatesoft.infrastructure.native

import com.apamatesoft.kinetic.core.entity.Coordinate
import platform.CoreLocation.CLLocation

class IosLocationNative : LocationNative {
    override fun distanceBetween(from: Coordinate, to: Coordinate): Double {
        val fromLoc = CLLocation(latitude = from.lat, longitude = from.lng)
        val toLoc = CLLocation(latitude = to.lat, longitude = to.lng)
        return fromLoc.distanceFromLocation(toLoc)
    }
}
