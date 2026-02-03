package com.apamatesoft.infrastructure.imp.bridge

import com.apamatesoft.kinetic.contract.bridge.UuidBridge
import com.apamatesoft.infrastructure.native.UuidNative

/**
 * Implementation of UuidBridge.
 * 
 * Delegates UUID generation to UuidNative, which provides platform-specific
 * implementations. This allows easy switching to a different UUID library
 * in the future without changing this class.
 * 
 * @property uuidNative Platform-specific UUID generator
 */
class UuidBridgeImp(
    private val uuidNative: UuidNative
) : UuidBridge {
    
    override fun generate(): String {
        return uuidNative.generate()
    }
}
