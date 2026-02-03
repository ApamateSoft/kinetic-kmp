package com.apamatesoft.kinetic.usecase

import com.apamatesoft.kinetic.contract.repository.route.RouteRepository
import com.apamatesoft.kinetic.core.entity.CheckPoint
import com.apamatesoft.kinetic.core.entity.Route

/**
 * Use case for updating route statistics based on new checkpoint data.
 * 
 * This use case handles the logic for calculating comprehensive route metrics
 * including distance, duration, speeds, elevation changes, and altitude range.
 * 
 * @property routeRepository Repository for route persistence
 */
class UpdateRouteUseCase(
    private val routeRepository: RouteRepository
) {

    /**
     * Updates the route statistics for the given route ID using the provided checkpoint.
     * 
     * If the route doesn't exist, it creates a new one.
     * If it exists, it calculates:
     * - distance: from the checkpoint's accumulated distance
     * - duration: current checkpoint time - route creation time
     * - avgSpeed: from checkpoint's avgSpeed (already calculated)
     * - maxSpeed: maximum speed across all checkpoints
     * - elevationGain: sum of all uphill elevation changes
     * - elevationLoss: sum of all downhill elevation changes
     * - movingTime: time spent moving (speed > 0.5 m/s)
     * - minAltitude/maxAltitude: altitude range
     * 
     * @param routeId The ID of the route to update
     * @param checkPoint The latest checkpoint data
     */
    suspend operator fun invoke(routeId: String, checkPoint: CheckPoint? = null) {
        val route = routeRepository.getById(routeId)
        
        if (route == null) {
            // Initial save when the route is first created
            routeRepository.save(Route(id = routeId))
            return
        }

        if (checkPoint == null) return

        // Get all checkpoints to calculate elevation metrics
        // Note: route.checkPoints already includes the current checkpoint because it was saved before this call
        val allCheckPoints = route.checkPoints
        
        // Calculate elevation gain/loss
        var elevationGain = 0.0
        var elevationLoss = 0.0
        for (i in 1 until allCheckPoints.size) {
            val altitudeDiff = allCheckPoints[i].coordinate.altitude - allCheckPoints[i - 1].coordinate.altitude
            if (altitudeDiff > 0) {
                elevationGain += altitudeDiff
            } else {
                elevationLoss += kotlin.math.abs(altitudeDiff)
            }
        }
        
        // Calculate max speed
        val maxSpeed = kotlin.math.max(route.maxSpeed, checkPoint.speed)
        
        // Calculate altitude range
        val minAltitude = if (route.minAltitude == 0.0) {
            checkPoint.coordinate.altitude
        } else {
            kotlin.math.min(route.minAltitude, checkPoint.coordinate.altitude)
        }
        val maxAltitude = kotlin.math.max(route.maxAltitude, checkPoint.coordinate.altitude)
        
        // Calculate moving time (speed > 0.5 m/s threshold to filter out stops)
        val movingTimeIncrement = if (checkPoint.speed > 0.5 && allCheckPoints.size > 1) {
            checkPoint.unixTime - allCheckPoints[allCheckPoints.size - 2].unixTime
        } else {
            0L
        }
        val newMovingTime = route.movingTime + movingTimeIncrement

        // Calculate basic statistics
        val newDistance = checkPoint.distance
        val newDuration = checkPoint.unixTime - route.createdAt
        val newAvgSpeed = checkPoint.avgSpeed

        // Update the route summary
        routeRepository.update(
            route.copy(
                distance = newDistance,
                duration = newDuration,
                avgSpeed = newAvgSpeed,
                maxSpeed = maxSpeed,
                elevationGain = elevationGain,
                elevationLoss = elevationLoss,
                movingTime = newMovingTime,
                minAltitude = minAltitude,
                maxAltitude = maxAltitude
            )
        )
    }
}
