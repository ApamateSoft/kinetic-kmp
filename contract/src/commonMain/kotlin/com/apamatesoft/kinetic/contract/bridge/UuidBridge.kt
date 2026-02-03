package com.apamatesoft.kinetic.contract.bridge

/**
 * Bridge interface for UUID generation.
 * 
 * This bridge provides platform-independent UUID generation functionality.
 * Each platform should implement this interface using its native UUID capabilities.
 */
interface UuidBridge {
    /**
     * Generates a new UUID string.
     * 
     * @return UUID in standard format (e.g., "550e8400-e29b-41d4-a716-446655440000")
     */
    fun generate(): String
}
