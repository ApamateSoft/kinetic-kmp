package com.apamatesoft.kinetic.contract.repository

/**
 * Interface for observing changes to local data sources.
 * 
 * This interface should be implemented by local data sources that need to provide
 * observability for state changes of entities.
 * 
 * @param T The type of entity being observed
 */
interface Listener<T> {
    /**
     * Adds a listener to be notified of changes.
     * 
     * @param listener Function to be called when the entity changes
     */
    suspend fun add(listener: suspend (T?) -> Unit)
    
    /**
     * Removes a specific listener.
     * 
     * @param listener The listener to remove
     */
    fun remove(listener: suspend (T?) -> Unit)
    
    /**
     * Removes all registered listeners.
     */
    fun removeAll()
}
