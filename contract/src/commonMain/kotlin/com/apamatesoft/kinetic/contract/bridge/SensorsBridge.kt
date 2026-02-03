package com.apamatesoft.kinetic.contract.bridge

/**
 * Bridge interface for accessing device sensors information.
 * 
 * This bridge abstracts platform-specific sensor APIs,
 * allowing the use case layer to check sensor availability
 * without depending on platform-specific implementations.
 */
interface SensorsBridge {
    /**
     * Checks if the device has GPS hardware.
     * 
     * @return true if the device has GPS capability, false otherwise
     */
    fun hasDeviceGps(): Boolean

    /**
     * Checks if GPS is currently active/enabled on the device.
     * 
     * @return true if GPS is active, false otherwise
     */
    fun isGpsActive(): Boolean
}
