package com.apamatesoft.kinetic.core.entity

/**
 * Represents a checkpoint in a tracking session.
 * 
 * @property unixTime Time in milliseconds since Unix epoch
 * @property coordinate Geographical coordinate with altitude
 * @property speed Instantaneous speed in meters per second at this checkpoint
 * @property distance Cumulative distance in meters from the start of the route
 * @property avgSpeed Average speed in meters per second from the start to this checkpoint
 */
data class CheckPoint(
    val unixTime: Long,
    val coordinate: Coordinate,
    val speed: Double,
    val distance: Double,
    val avgSpeed: Double
)
