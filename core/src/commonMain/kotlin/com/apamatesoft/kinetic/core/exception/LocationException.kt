package com.apamatesoft.kinetic.core.exception

/**
 * Exception thrown when there are issues with location services.
 * 
 * @property status The specific status indicating the type of location error
 */
class LocationException(val status: Status) : Exception("Location error: $status") {
    /**
     * Possible location error statuses.
     */
    enum class Status {
        /**
         * GPS is turned off on the device.
         */
        GPS_OFF,
        
        /**
         * GPS permission was denied by the user.
         */
        GPS_PERMISSION_DENIED,
        
        /**
         * Device does not have GPS hardware.
         */
        NO_GPS_HARDWARE
    }
}
