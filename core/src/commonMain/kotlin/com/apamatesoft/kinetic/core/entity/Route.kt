package com.apamatesoft.kinetic.core.entity

/**
 * Represents a route composed of multiple checkpoints.
 * 
 * A route is a collection of checkpoints that form a tracked path,
 * such as a running or cycling route.
 * 
 * @property id Unique identifier for the route (UUID format)
 * @property distance Total distance of the route in meters
 * @property duration Total duration of the route in milliseconds
 * @property avgSpeed Average speed of the route in meters per second
 * @property maxSpeed Maximum speed reached during the route in meters per second
 * @property elevationGain Total elevation gained in meters (sum of all uphill sections)
 * @property elevationLoss Total elevation lost in meters (sum of all downhill sections)
 * @property movingTime Time spent moving in milliseconds (excluding pauses)
 * @property minAltitude Minimum altitude reached in meters
 * @property maxAltitude Maximum altitude reached in meters
 * @property createdAt Timestamp when the route was created
 * @property checkPoints List of checkpoints that make up the route
 */
data class Route(
    val id: String,
    val distance: Double = 0.0,
    val duration: Long = 0,
    val avgSpeed: Double = 0.0,
    val maxSpeed: Double = 0.0,
    val elevationGain: Double = 0.0,
    val elevationLoss: Double = 0.0,
    val movingTime: Long = 0,
    val minAltitude: Double = 0.0,
    val maxAltitude: Double = 0.0,
    val createdAt: Long = 0,
    val checkPoints: List<CheckPoint> = emptyList()
)
