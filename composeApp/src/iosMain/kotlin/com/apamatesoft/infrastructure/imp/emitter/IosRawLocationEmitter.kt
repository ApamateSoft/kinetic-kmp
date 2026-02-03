package com.apamatesoft.infrastructure.imp.emitter

import com.apamatesoft.kinetic.contract.emitter.RawLocationEmitter
import com.apamatesoft.kinetic.contract.emitter.LocationConfig
import com.apamatesoft.kinetic.contract.emitter.LocationModel
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.useContents
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import platform.CoreLocation.CLLocation
import platform.CoreLocation.CLLocationManager
import platform.CoreLocation.CLLocationManagerDelegateProtocol
import platform.CoreLocation.kCLLocationAccuracyBest
import platform.Foundation.NSError
import platform.darwin.NSObject

class IosRawLocationEmitter : RawLocationEmitter {

    private var listeners = mutableSetOf<suspend (LocationModel) -> Unit>()
    private var isStarted = false
    private val locationManager = CLLocationManager()
    private val scope = CoroutineScope(Dispatchers.Main)
    
    // Delegate must be held as strong reference
    private val delegate = LocationDelegate()

    private inner class LocationDelegate : NSObject(), CLLocationManagerDelegateProtocol {
        @OptIn(ExperimentalForeignApi::class)
        override fun locationManager(manager: CLLocationManager, didUpdateLocations: List<*>) {
            val locations = didUpdateLocations.mapNotNull { it as? CLLocation }
            locations.lastOrNull()?.let { location ->
                val model = LocationModel(
                    latitude = location.coordinate.useContents { latitude },
                    longitude = location.coordinate.useContents { longitude },
                    altitude = location.altitude,
                    speed = location.speed,
                    timestampMs = (location.timestamp.timeIntervalSince1970 * 1000).toLong()
                )
                
                scope.launch {
                    val currentListeners = listeners.toSet()
                     for (listener in currentListeners) {
                        listener(model)
                    }
                }
            }
        }

        override fun locationManager(manager: CLLocationManager, didFailWithError: NSError) {
             // Handle error or log
        }
    }

    init {
        locationManager.delegate = delegate
    }

    override fun addOnceListener(listener: suspend (LocationModel) -> Unit) {
        lateinit var wrapper: suspend (LocationModel) -> Unit
        wrapper = { model ->
            removeListener(wrapper)
            listener(model)
        }
        addListener(wrapper)
    }

    override fun addListener(listener: suspend (LocationModel) -> Unit) {
        listeners.add(listener)
    }

    override fun removeListener(listener: suspend (LocationModel) -> Unit) {
        listeners.remove(listener)
    }

    override fun removeAllListeners() {
        listeners.clear()
    }

    override fun start(config: LocationConfig) {
        if (isStarted) return
        isStarted = true
        
        locationManager.desiredAccuracy = kCLLocationAccuracyBest
        locationManager.distanceFilter = config.minDistanceMeters.toDouble()
        locationManager.pausesLocationUpdatesAutomatically = config.iosPausesAutomatically
        
        locationManager.startUpdatingLocation()
    }

    override fun start() {
        start(LocationConfig())
    }

    override fun stop() {
        isStarted = false
        locationManager.stopUpdatingLocation()
    }

    override fun pause() {
        stop()
    }

    override fun isStarted(): Boolean = isStarted
}
