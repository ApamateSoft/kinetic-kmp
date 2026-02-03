package com.apamatesoft.infrastructure.native

import com.apamatesoft.kinetic.core.entity.Coordinate

/**
 * Interface for native location utilities.
 */
interface LocationNative {
    /**
     * Calculates the distance between two coordinates in meters using native platform APIs.
     * 
     * @param from Starting coordinate
     * @param to Destination coordinate
     * @return Distance in meters
     */
    fun distanceBetween(from: Coordinate, to: Coordinate): Double
}
