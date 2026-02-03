package com.apamatesoft.kinetic.usecase

import com.apamatesoft.kinetic.contract.emitter.CheckPointEmitter

/**
 * Use case for pausing the CheckPoint emitter.
 * 
 * This use case pauses the checkpoint emitter temporarily
 * without stopping it completely, allowing it to be resumed later.
 * 
 * @property checkPointEmitter Emitter for checkpoint data
 */
class PauseCheckPointEmitterUseCase(
    private val checkPointEmitter: CheckPointEmitter
) {

    /**
     * Pauses the checkpoint emitter.
     */
    operator fun invoke() {
        checkPointEmitter.pause()
    }
}
