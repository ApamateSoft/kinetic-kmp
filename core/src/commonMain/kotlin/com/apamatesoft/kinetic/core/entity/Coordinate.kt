package com.apamatesoft.kinetic.core.entity

/**
 * Represents a geographical coordinate with altitude.
 * 
 * @property lat Latitude in decimal degrees (-90 to 90)
 * @property lng Longitude in decimal degrees (-180 to 180)
 * @property altitude Altitude in meters
 */
data class Coordinate(
    val lat: Double,
    val lng: Double,
    val altitude: Double
)
