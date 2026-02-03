package com.apamatesoft.kinetic.usecase

import com.apamatesoft.kinetic.contract.bridge.PermissionsBridge
import com.apamatesoft.kinetic.contract.bridge.SensorsBridge
import com.apamatesoft.kinetic.core.enum.PermissionState.*
import com.apamatesoft.kinetic.core.exception.LocationException

/**
 * Use case for validating CheckPoint emitter requirements.
 * 
 * This use case validates all requirements (GPS hardware, permissions, and GPS state)
 * before allowing route tracking to start. It does NOT start the emitter itself.
 * 
 * @property sensorsBridge Bridge for accessing device sensors
 * @property permissionsBridge Bridge for handling permissions
 */
class StartCheckPointEmitterUseCase(
    private val sensorsBridge: SensorsBridge,
    private val permissionsBridge: PermissionsBridge
) {

    /**
     * Validates GPS requirements for checkpoint tracking.
     * 
     * This method only validates requirements and does NOT start the emitter.
     * The emitter should be started by the orchestrating use case after validation.
     * 
     * @throws LocationException if GPS hardware is missing, permission is denied, or GPS is off
     */
    @Throws(LocationException::class)
    suspend operator fun invoke() {

        // Validar que el dispositivo tenga GPS
        if (!sensorsBridge.hasDeviceGps())
            throw LocationException(LocationException.Status.NO_GPS_HARDWARE)

        // Intentar obtener permiso de GPS
        val permission = permissionsBridge.getLocationPermissionState()
        when (permission) {
            DENIED -> throw LocationException(LocationException.Status.GPS_PERMISSION_DENIED)
            NEVER_ASKED -> {
                // Solicitar permiso
                val newPermissionState = permissionsBridge.requestLocationPermission()
                when (newPermissionState) {
                    GRANTED -> validateGpsService()
                    else -> throw LocationException(LocationException.Status.GPS_PERMISSION_DENIED)
                }
            }
            GRANTED -> validateGpsService()
        }
    }

    /**
     * Validates that GPS service is active.
     * 
     * @throws LocationException if GPS is turned off
     */
    @Throws(LocationException::class)
    private fun validateGpsService() {
        // Verificando que el sensor GPS esté activo
        if (!sensorsBridge.isGpsActive())
            throw LocationException(LocationException.Status.GPS_OFF)
    }
}
