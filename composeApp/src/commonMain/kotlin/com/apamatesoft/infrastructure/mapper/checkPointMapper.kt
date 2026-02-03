package com.apamatesoft.infrastructure.mapper

import com.apamatesoft.kinetic.db.CheckPoint as CheckPointRecord
import com.apamatesoft.kinetic.core.entity.CheckPoint
import com.apamatesoft.kinetic.core.entity.Coordinate

/**
 * Mapper functions to convert between CheckPointRecord (SQLDelight) and CheckPoint (Domain Entity).
 */

/**
 * Converts CheckPointRecord to CheckPoint domain entity.
 */
fun CheckPointRecord.toCheckPoint(): CheckPoint {
    return CheckPoint(
        coordinate = Coordinate(
            lat = this.latitude,
            lng = this.longitude,
            altitude = this.altitude
        ),
        speed = this.speed,
        distance = this.distance,
        avgSpeed = this.avgSpeed,
        unixTime = this.unixTime
    )
}

/**
 * Converts CheckPoint domain entity to CheckPointRecord.
 */
fun CheckPoint.toCheckPointRecord(routeId: String): CheckPointRecord {
    return CheckPointRecord(
        id = 0, // Auto-incremented
        routeId = routeId,
        latitude = this.coordinate.lat,
        longitude = this.coordinate.lng,
        altitude = this.coordinate.altitude,
        speed = this.speed,
        distance = this.distance,
        avgSpeed = this.avgSpeed,
        unixTime = this.unixTime
    )
}
