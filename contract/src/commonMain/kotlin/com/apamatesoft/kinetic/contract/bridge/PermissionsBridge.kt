package com.apamatesoft.kinetic.contract.bridge

import com.apamatesoft.kinetic.core.enum.PermissionState

/**
 * Bridge interface for handling location permissions.
 * 
 * This bridge abstracts platform-specific permission handling,
 * allowing the use case layer to request and check permissions
 * without depending on platform-specific APIs.
 */
interface PermissionsBridge {
    /**
     * Gets the current state of the location permission.
     * 
     * @return The current permission state
     */
    suspend fun getLocationPermissionState(): PermissionState
    
    /**
     * Requests the location permission from the user.
     * 
     * @return The resulting permission state after the request
     */
    suspend fun requestLocationPermission(): PermissionState
    
    /**
     * Opens the app settings screen where the user can manually grant permissions.
     */
    fun openAppSettings()
}
