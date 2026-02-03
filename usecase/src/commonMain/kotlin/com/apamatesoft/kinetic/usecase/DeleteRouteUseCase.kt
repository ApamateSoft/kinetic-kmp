package com.apamatesoft.kinetic.usecase

import com.apamatesoft.kinetic.contract.repository.checkpoint.CheckPointLocalSource
import com.apamatesoft.kinetic.contract.repository.route.RouteLocalSource
import com.apamatesoft.kinetic.core.entity.Route

/**
 * Use case for deleting a route and its associated checkpoints.
 * 
 * This use case removes both the route and all checkpoints that belong to it
 * from the local database, ensuring data consistency. After deletion, it returns
 * the updated list of remaining routes.
 * 
 * @property routeLocalSource Local data source for route operations
 * @property checkPointLocalSource Local data source for checkpoint operations
 */
class DeleteRouteUseCase(
    private val routeLocalSource: RouteLocalSource,
    private val checkPointLocalSource: CheckPointLocalSource
) {

    /**
     * Deletes the specified route and all its associated checkpoints,
     * then returns the updated list of remaining routes.
     * 
     * @param routeId The ID of the route to be deleted
     * @return List of remaining routes after deletion
     */
    suspend operator fun invoke(routeId: String): List<Route> {
        // Delete all checkpoints associated with the route
        checkPointLocalSource.deleteByRoute(routeId)
        
        // Delete the route itself
        routeLocalSource.deleteById(routeId)
        
        // Return the updated list of routes
        return routeLocalSource.getAll()
    }
}
