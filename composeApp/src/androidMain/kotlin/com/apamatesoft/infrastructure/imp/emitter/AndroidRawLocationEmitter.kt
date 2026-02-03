package com.apamatesoft.infrastructure.imp.emitter

import android.annotation.SuppressLint
import android.os.Looper
import com.apamatesoft.kinetic.contract.emitter.RawLocationEmitter
import com.apamatesoft.kinetic.contract.emitter.LocationConfig
import com.apamatesoft.kinetic.contract.emitter.LocationModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.Priority
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AndroidRawLocationEmitter(
    private val client: FusedLocationProviderClient
) : RawLocationEmitter {

    private val scope = CoroutineScope(Dispatchers.Main)
    private var listeners = mutableSetOf<suspend (LocationModel) -> Unit>()
    private var isStarted = false
    private var locationCallback: LocationCallback? = null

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

    @SuppressLint("MissingPermission")
    override fun start(config: LocationConfig) {
        if (isStarted) return
        isStarted = true

        val request = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, config.minTimeMs)
            .setMinUpdateDistanceMeters(config.minDistanceMeters)
            .setMinUpdateIntervalMillis(config.minTimeMs / 2)
            .build()
            
        locationCallback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                result.lastLocation?.let { location ->
                    notifyListeners(location)
                }
            }
        }
        
        try {
            // Get last known location for immediate response
            client.lastLocation.addOnSuccessListener { location ->
                if (location != null && isStarted) {
                    notifyListeners(location)
                }
            }
            client.requestLocationUpdates(request, locationCallback!!, Looper.getMainLooper())
        } catch (e: Exception) {
            e.printStackTrace()
            isStarted = false
        }
    }

    private fun notifyListeners(location: android.location.Location) {
        val model = LocationModel(
            latitude = location.latitude,
            longitude = location.longitude,
            altitude = location.altitude,
            speed = location.speed.toDouble(),
            timestampMs = location.time
        )
        
        scope.launch {
            val currentListeners = listeners.toSet()
            for (listener in currentListeners) {
                listener(model)
            }
        }
    }

    // Default start from Emitter interface, uses default config
    override fun start() {
        start(LocationConfig())
    }

    override fun stop() {
        isStarted = false
        locationCallback?.let {
            client.removeLocationUpdates(it)
        }
        locationCallback = null
    }

    override fun pause() {
        stop()
    }

    override fun isStarted(): Boolean = isStarted
}
