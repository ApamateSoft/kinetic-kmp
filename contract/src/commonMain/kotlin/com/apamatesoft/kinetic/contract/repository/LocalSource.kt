package com.apamatesoft.kinetic.contract.repository

/**
 * Base interface for local data sources.
 * 
 * This interface defines the standard operations for managing entities in local storage.
 * All local data sources should implement this interface.
 * 
 * @param T The type of entity being managed
 */
interface LocalSource<T> {
    /**
     * Saves an entity to local storage.
     * 
     * @param data The entity to save
     */
    suspend fun save(data: T)
    
    /**
     * Loads an entity from local storage.
     * 
     * @return The entity if it exists, null otherwise
     */
    suspend fun load(): T?
    
    /**
     * Clears the entity from local storage.
     */
    suspend fun clear()
}
