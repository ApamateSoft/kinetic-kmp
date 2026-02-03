package com.apamatesoft.infrastructure.imp.bridge

import com.apamatesoft.kinetic.contract.bridge.AwaitBridge
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

/**
 * Implementation of AwaitBridge using Kotlin coroutines.
 * 
 * Converts callback-based asynchronous operations into suspend functions
 * using suspendCoroutine.
 */
class AwaitBridgeImp : AwaitBridge {

    override suspend fun <T> invoke(block: (callback: (T) -> Unit) -> Unit): T = suspendCoroutine { continuation ->
        block(continuation::resume)
    }

}
