package com.apamatesoft.infrastructure.imp.bridge

import com.apamatesoft.kinetic.contract.bridge.PermissionsBridge
import com.apamatesoft.kinetic.core.enum.PermissionState
import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.PermissionsController
import dev.icerock.moko.permissions.DeniedAlwaysException
import dev.icerock.moko.permissions.location.COARSE_LOCATION

/**
 * Implementation of PermissionsBridge using Moko Permissions library.
 * 
 * Handles location permission requests and state checking across platforms
 * using the Moko Permissions library.
 * 
 * @property controller The Moko PermissionsController instance
 */
class PermissionsBridgeImp(
    private val controller: PermissionsController
) : PermissionsBridge {

    override suspend fun getLocationPermissionState(): PermissionState {
        return try {
            val state = controller.getPermissionState(Permission.COARSE_LOCATION)
            when (state) {
                dev.icerock.moko.permissions.PermissionState.Granted       -> PermissionState.GRANTED
                dev.icerock.moko.permissions.PermissionState.DeniedAlways  -> PermissionState.DENIED
                dev.icerock.moko.permissions.PermissionState.Denied        -> PermissionState.NEVER_ASKED
                dev.icerock.moko.permissions.PermissionState.NotDetermined -> PermissionState.NEVER_ASKED
                dev.icerock.moko.permissions.PermissionState.NotGranted    -> PermissionState.NEVER_ASKED
            }
        } catch (e: Exception) {
            PermissionState.DENIED
        }
    }

    override suspend fun requestLocationPermission(): PermissionState {
        return try {
            controller.providePermission(Permission.COARSE_LOCATION)
            getLocationPermissionState()
        } catch (e: DeniedAlwaysException) {
            // User denied permission permanently (Don't ask again)
            PermissionState.DENIED
        } catch (e: Exception) {
            // Any other exception
            PermissionState.DENIED
        }
    }

    override fun openAppSettings() {
        controller.openAppSettings()
    }

}
