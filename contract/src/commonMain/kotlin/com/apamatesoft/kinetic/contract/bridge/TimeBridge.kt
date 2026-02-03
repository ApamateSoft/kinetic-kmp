package com.apamatesoft.kinetic.contract.bridge

/**
 * Bridge for executing tasks with a timeout.
 * 
 * This bridge abstracts coroutine timeout primitives, maintaining purity
 * in Core/Contract/UseCase layers while providing timeout functionality.
 */
interface TimeBridge {
    /**
     * Ejecuta una tarea con un tiempo límite.
     * Retorna el resultado de la tarea o lanza una excepción si excede el tiempo.
     * 
     * @param T The type of the result
     * @param millis Timeout in milliseconds
     * @param block The suspend function to execute with timeout
     * @return The result of the block execution
     * @throws Exception if the timeout is exceeded or the block throws
     */
    @Throws(Exception::class)
    suspend operator fun <T> invoke(millis: Long, block: suspend () -> T): T
}
