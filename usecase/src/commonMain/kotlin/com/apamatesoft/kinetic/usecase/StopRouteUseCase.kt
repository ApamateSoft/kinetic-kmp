package com.apamatesoft.kinetic.usecase

import com.apamatesoft.kinetic.contract.emitter.CheckPointEmitter

/**
 * Use case for stopping the current route tracking session.
 * 
 * This use case stops the checkpoint emitter and cleans up resources.
 * It ensures that no more checkpoints are persisted to the database.
 * 
 * @property checkPointEmitter Emitter for checkpoint data
 */
class StopRouteUseCase(
    private val checkPointEmitter: CheckPointEmitter
) {

    /**
     * Stops the current route tracking session.
     */
    operator fun invoke() {
        checkPointEmitter.stop()
    }
}
