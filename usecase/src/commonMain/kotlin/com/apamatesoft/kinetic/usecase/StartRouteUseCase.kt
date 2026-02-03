package com.apamatesoft.kinetic.usecase

import com.apamatesoft.kinetic.contract.bridge.UuidBridge
import com.apamatesoft.kinetic.contract.emitter.CheckPointEmitter
import com.apamatesoft.kinetic.contract.repository.checkpoint.CheckPointRepository
import com.apamatesoft.kinetic.core.exception.LocationException

/**
 * Use case for starting route tracking.
 * 
 * This use case orchestrates the entire route tracking initialization process:
 * 1. Generates a unique UUID for the route
 * 2. Creates and persists an empty route
 * 3. Validates GPS requirements (hardware, permissions, GPS state)
 * 4. Starts the checkpoint emitter
 * 5. Subscribes to checkpoint updates for automatic persistence
 * 
 * @property uuidBridge Bridge for UUID generation
 * @property checkPointRepository Repository for checkpoint persistence
 * @property startCheckPointEmitterUseCase Use case for validating GPS requirements
 * @property checkPointEmitter Emitter for checkpoint data
 */
class StartRouteUseCase(
    private val uuidBridge: UuidBridge,
    private val checkPointRepository: CheckPointRepository,
    private val startCheckPointEmitterUseCase: StartCheckPointEmitterUseCase,
    private val updateRouteUseCase: UpdateRouteUseCase,
    private val checkPointEmitter: CheckPointEmitter
) {

    /**
     * Starts route tracking and returns the generated route ID.
     * 
     * This method will:
     * - Generate a new UUID for the route
     * - Create and save an empty route
     * - Validate all GPS requirements
     * - Start the checkpoint emitter
     * - Subscribe to checkpoint updates for automatic persistence
     * 
     * @return The UUID of the newly created route
     * @throws LocationException if GPS hardware is missing, permission is denied, or GPS is off
     */
    @Throws(LocationException::class)
    suspend operator fun invoke(): String {

        // 1. Generar UUID para la nueva ruta
        val routeId = uuidBridge.generate()

        // 2. Inicializar la ruta en la base de datos
        updateRouteUseCase(routeId)

        // 3. Validar requisitos de GPS, permisos y sensores
        startCheckPointEmitterUseCase.invoke()

        // 4. Iniciar el emitter
        checkPointEmitter.start()

        // 5. Suscribirse al emitter para persistir checkpoints y actualizar la ruta automáticamente
        checkPointEmitter.addListener { checkPoint ->
            checkPointRepository.create(routeId, checkPoint)
            updateRouteUseCase(routeId, checkPoint)
        }

        // 6. Retornar el routeId generado
        return routeId
    }
}
