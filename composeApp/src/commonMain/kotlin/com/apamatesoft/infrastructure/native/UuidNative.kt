package com.apamatesoft.infrastructure.native

/**
 * Native UUID generator interface.
 * 
 * This expect/actual class provides platform-specific UUID generation.
 * Each platform implements this using its native UUID capabilities.
 */
/**
 * Native UUID generator interface.
 */
interface UuidNative {
    /**
     * Generates a new UUID string using platform-specific implementation.
     * 
     * @return UUID in standard format
     */
    fun generate(): String
}
