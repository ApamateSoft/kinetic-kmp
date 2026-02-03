package com.apamatesoft.kinetic.contract.repository.checkpoint

import com.apamatesoft.kinetic.contract.repository.Listener
import com.apamatesoft.kinetic.contract.repository.LocalSource
import com.apamatesoft.kinetic.core.entity.CheckPoint

/**
 * Local data source interface for CheckPoint entities.
 * 
 * This interface combines LocalSource and Listener capabilities to provide
 * both storage and observability for CheckPoint data.
 */
interface CheckPointLocalSource : LocalSource<CheckPoint>, Listener<CheckPoint> {
    /**
     * Creates a new checkpoint associated with a specific route.
     * 
     * @param routeId The ID of the route this checkpoint belongs to
     * @param checkPoint The checkpoint to create
     */
    suspend fun create(routeId: String, checkPoint: CheckPoint)
    
    /**
     * Retrieves all checkpoints for a specific route.
     * 
     * @param routeId The ID of the route
     * @return List of checkpoints belonging to the route
     */
    suspend fun getByRoute(routeId: String): List<CheckPoint>
    
    /**
     * Deletes all checkpoints associated with a specific route.
     * 
     * @param routeId The ID of the route whose checkpoints will be deleted
     */
    suspend fun deleteByRoute(routeId: String)
}
