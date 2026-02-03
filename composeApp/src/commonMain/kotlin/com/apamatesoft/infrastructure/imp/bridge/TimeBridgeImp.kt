package com.apamatesoft.infrastructure.imp.bridge

import com.apamatesoft.kinetic.contract.bridge.TimeBridge
import kotlinx.coroutines.withTimeout

/**
 * Implementation of TimeBridge using Kotlin coroutines.
 * 
 * Executes suspend functions with a timeout using kotlinx.coroutines.withTimeout.
 */
class TimeBridgeImp : TimeBridge {

    override suspend fun <T> invoke(millis: Long, block: suspend () -> T): T {
        return withTimeout(millis) {
            block()
        }
    }

}
