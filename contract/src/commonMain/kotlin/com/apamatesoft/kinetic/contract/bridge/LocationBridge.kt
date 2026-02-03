package com.apamatesoft.kinetic.contract.bridge

import com.apamatesoft.kinetic.core.entity.Coordinate

/**
 * Bridge for location-related calculations and utilities.
 */
interface LocationBridge {
    /**
     * Calculates the distance between two coordinates in meters.
     *
     * @param from The starting coordinate
     * @param to The destination coordinate
     * @return The distance in meters
     */
    fun distanceBetween(from: Coordinate, to: Coordinate): Double
}


