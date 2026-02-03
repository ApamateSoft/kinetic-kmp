package com.apamatesoft.kinetic.contract.emitter

data class LocationConfig(
    val minTimeMs: Long = 2000L,
    val minDistanceMeters: Float = 0f,
    val iosPausesAutomatically: Boolean = true
)

data class LocationModel(
    val latitude: Double,
    val longitude: Double,
    val altitude: Double,
    val speed: Double, // m/s
    val timestampMs: Long
)

/**
 * Emitter for raw location updates from the underlying system (GPS).
 */
interface RawLocationEmitter : Emitter<LocationModel> {
    /**
     * Starts the emitter with specific configuration.
     * @param config The configuration to use.
     */
    fun start(config: LocationConfig)
}
