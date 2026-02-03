package com.apamatesoft.infrastructure.mapper

import com.apamatesoft.kinetic.db.Route as RouteRecord
import com.apamatesoft.kinetic.core.entity.Route
import com.apamatesoft.kinetic.core.entity.CheckPoint

import kotlinx.datetime.Clock

/**
 * Mapper functions to convert between RouteRecord (SQLDelight) and Route (Domain Entity).
 */

/**
 * Converts RouteRecord to Route domain entity.
 */
fun RouteRecord.toRoute(checkPoints: List<CheckPoint> = emptyList()): Route {
    return Route(
        id = this.id,
        distance = this.distance,
        duration = this.duration,
        avgSpeed = this.avgSpeed,
        maxSpeed = this.maxSpeed,
        elevationGain = this.elevationGain,
        elevationLoss = this.elevationLoss,
        movingTime = this.movingTime,
        minAltitude = this.minAltitude,
        maxAltitude = this.maxAltitude,
        createdAt = this.createdAt,
        checkPoints = checkPoints
    )
}

/**
 * Converts Route domain entity to RouteRecord.
 */
fun Route.toRouteRecord(): RouteRecord {
    val time = if (this.createdAt == 0L) kotlinx.datetime.Clock.System.now().toEpochMilliseconds() else this.createdAt
    return RouteRecord(
        id = this.id,
        distance = this.distance,
        duration = this.duration,
        avgSpeed = this.avgSpeed,
        maxSpeed = this.maxSpeed,
        elevationGain = this.elevationGain,
        elevationLoss = this.elevationLoss,
        movingTime = this.movingTime,
        minAltitude = this.minAltitude,
        maxAltitude = this.maxAltitude,
        createdAt = time
    )
}
