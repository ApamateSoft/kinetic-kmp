package com.apamatesoft.kinetic.core.exception

/**
 * Base exception for network-related errors.
 * 
 * This exception should be thrown by remote data sources when network operations fail.
 * It follows the "Success or Exception" principle where remote operations either succeed
 * or throw this exception.
 */
class NetworkException(
    message: String? = null,
    cause: Throwable? = null
) : Exception(message, cause)
