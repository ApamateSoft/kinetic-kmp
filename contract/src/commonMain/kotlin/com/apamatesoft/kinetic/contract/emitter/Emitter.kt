package com.apamatesoft.kinetic.contract.emitter

/**
 * Base interface for periodic data emitters.
 * 
 * This interface should be implemented by all data sources that emit data periodically.
 * Emitters are responsible for providing continuous streams of data.
 * 
 * @param T The type of data being emitted
 */
interface Emitter<T> {
    /**
     * Adds a listener that will be called only once when data is emitted.
     * The listener will be automatically removed after being invoked.
     * 
     * @param listener Function to be called once when data is emitted
     */
    fun addOnceListener(listener: suspend (T) -> Unit)
    
    /**
     * Adds a listener that will be called every time data is emitted.
     * 
     * @param listener Function to be called when data is emitted
     */
    fun addListener(listener: suspend (T) -> Unit)
    
    /**
     * Removes a specific listener.
     * 
     * @param listener The listener to remove
     */
    fun removeListener(listener: suspend (T) -> Unit)
    
    /**
     * Removes all registered listeners.
     */
    fun removeAllListeners()
    
    /**
     * Starts the emitter.
     */
    fun start()
    
    /**
     * Stops the emitter.
     */
    fun stop()
    
    /**
     * Pauses the emitter temporarily.
     */
    fun pause()
    
    /**
     * Checks if the emitter is currently started.
     * 
     * @return true if the emitter is started, false otherwise
     */
    fun isStarted(): Boolean
}
