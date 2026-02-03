package com.apamatesoft.kinetic.contract.repository.route

import com.apamatesoft.kinetic.contract.repository.LocalSource
import com.apamatesoft.kinetic.core.entity.Route

/**
 * Local data source interface for Route entities.
 * 
 * This interface provides storage capabilities for Route data
 * without observability features (no Listener implementation).
 */
interface RouteLocalSource : LocalSource<Route> {
    /**
     * Retrieves a route by its ID.
     * 
     * @param id The ID of the route to retrieve
     * @return The route if found, null otherwise
     */
    suspend fun getById(id: String): Route?

    /**
     * Updates an existing route.
     * 
     * @param data The route data to update
     */
    suspend fun update(data: Route)
    
    /**
     * Retrieves all routes.
     * 
     * @return List of all routes
     */
    suspend fun getAll(): List<Route>
    
    /**
     * Deletes a route by its ID.
     * 
     * @param id The ID of the route to delete
     */
    suspend fun deleteById(id: String)
}
