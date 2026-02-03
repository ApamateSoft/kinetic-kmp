package com.apamatesoft.kinetic.contract.bridge

/**
 * Bridge para convertir operaciones basadas en callbacks en funciones suspend.
 * Abstrae el uso de primitivas de coroutines mantiendo la pureza de las capas Core/Contract/UseCase.
 */
interface AwaitBridge {
    /**
     * Convierte una operación asíncrona basada en callback en una función suspend.
     *
     * @param T Tipo del resultado esperado
     * @param block Lambda que recibe un callback y ejecuta la operación asíncrona
     * @return El valor capturado por el callback
     *
     * Ejemplo:
     * ```kotlin
     * val result = awaitBridge { callback ->
     *     emitter.addOnceListener(callback)
     *     emitter.start()
     * }
     * ```
     */
    suspend operator fun <T> invoke(block: (callback: (T) -> Unit) -> Unit): T
}
