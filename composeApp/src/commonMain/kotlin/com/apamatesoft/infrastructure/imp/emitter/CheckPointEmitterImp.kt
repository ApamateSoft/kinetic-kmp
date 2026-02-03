package com.apamatesoft.infrastructure.imp.emitter

import com.apamatesoft.kinetic.contract.bridge.LocationBridge
import com.apamatesoft.kinetic.contract.emitter.CheckPointEmitter
import com.apamatesoft.kinetic.contract.emitter.LocationConfig
import com.apamatesoft.kinetic.contract.emitter.LocationModel
import com.apamatesoft.kinetic.contract.emitter.RawLocationEmitter
import com.apamatesoft.kinetic.core.entity.CheckPoint
import com.apamatesoft.kinetic.core.entity.Coordinate
import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.PermissionsController
import dev.icerock.moko.permissions.location.COARSE_LOCATION
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/**
 * Implementation of CheckPointEmitter using RawLocationEmitter.
 */
class CheckPointEmitterImp(
    private val locationBridge: LocationBridge,
    private val rawLocationEmitter: RawLocationEmitter,
    private val permissionsController: PermissionsController
) : CheckPointEmitter {

    private var listeners = setOf<suspend (CheckPoint) -> Unit>()
    private var isStarted = false
    private val scope = CoroutineScope(Dispatchers.Main)

    private var lastCoordinate: Coordinate? = null
    private var accumulatedDistance: Double = 0.0
    private var startTime: Long? = null

    // Native optimization parameters
    private val locationConfig = LocationConfig(
        minTimeMs = 3000L,       // 3 seconds
        minDistanceMeters = 10f, // 10 meters
        iosPausesAutomatically = true
    )

    private val locationListener: suspend (LocationModel) -> Unit = { locationModel ->
        val currentCoordinate = Coordinate(
            lat = locationModel.latitude,
            lng = locationModel.longitude,
            altitude = locationModel.altitude
        )

        // Track start time
        if (startTime == null) {
            startTime = locationModel.timestampMs
        }

        lastCoordinate?.let { last ->
            accumulatedDistance += locationBridge.distanceBetween(last, currentCoordinate)
        }
        lastCoordinate = currentCoordinate

        // Calculate average speed
        val elapsedTime = locationModel.timestampMs - (startTime ?: locationModel.timestampMs)
        val avgSpeed = if (elapsedTime > 0) {
            accumulatedDistance / (elapsedTime / 1000.0) // m/s
        } else {
            0.0
        }

        val checkPoint = CheckPoint(
            unixTime = locationModel.timestampMs,
            coordinate = currentCoordinate,
            speed = locationModel.speed, // Speed from GPS
            distance = accumulatedDistance,
            avgSpeed = avgSpeed
        )

        // Notify listeners
        listeners.forEach { listener ->
            listener(checkPoint)
        }
    }

    override fun addOnceListener(listener: suspend (CheckPoint) -> Unit) {
        lateinit var wrapper: suspend (CheckPoint) -> Unit
        wrapper = { checkPoint ->
            removeListener(wrapper)
            listener(checkPoint)
        }
        addListener(wrapper)
    }

    override fun addListener(listener: suspend (CheckPoint) -> Unit) {
        listeners = listeners + listener
    }

    override fun removeListener(listener: suspend (CheckPoint) -> Unit) {
        listeners = listeners - listener
    }

    override fun removeAllListeners() {
        listeners = emptySet()
    }

    override fun start() {
        if (isStarted) return

        scope.launch {
            try {
                permissionsController.providePermission(Permission.COARSE_LOCATION)
                isStarted = true
                rawLocationEmitter.addListener(locationListener)
                rawLocationEmitter.start(locationConfig)
            } catch (e: Exception) {
                e.printStackTrace()
                isStarted = false
            }
        }
    }

    override fun stop() {
        isStarted = false
        rawLocationEmitter.stop()
        rawLocationEmitter.removeListener(locationListener)
        lastCoordinate = null
        accumulatedDistance = 0.0
        startTime = null
        removeAllListeners()
    }

    override fun pause() {
        // Pause underlying emitter but keep local state
        rawLocationEmitter.pause()
        // isStarted remains true logically? 
        // Or if we pause, we should stop tracking but keep CheckPointEmitter considered "Active" in UI?
        // Emitter interface says pause() pauses the emitter temporarily.
    }

    override fun isStarted(): Boolean {
        return isStarted
    }
}
