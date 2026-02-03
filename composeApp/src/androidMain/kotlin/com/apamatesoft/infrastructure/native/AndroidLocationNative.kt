package com.apamatesoft.infrastructure.native

import android.location.Location
import com.apamatesoft.kinetic.core.entity.Coordinate

class AndroidLocationNative : LocationNative {
    override fun distanceBetween(from: Coordinate, to: Coordinate): Double {
        val results = FloatArray(1)
        Location.distanceBetween(
            from.lat, from.lng,
            to.lat, to.lng,
            results
        )
        return results[0].toDouble()
    }
}
