package com.apamatesoft.infrastructure.utils

import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.math.pow

/**
 * Utility object for formatting date, time, distance, and duration values.
 */
object DateTimeFormatter {

    /**
     * Formats a timestamp to a human-readable date and time string.
     * Format: "MMM dd, yyyy - HH:mm"
     * 
     * @param timestamp Unix timestamp in milliseconds
     * @return Formatted date and time string
     */
    fun formatDateTime(timestamp: Long): String {
        return PlatformDateFormatter.formatDateTime(timestamp)
    }

    /**
     * Formats a timestamp to time string "HH:mm:ss"
     *
     * @param timestamp Unix timestamp in milliseconds
     * @return Formatted time string
     */
    fun formatTime(timestamp: Long): String {
        val instant = Instant.fromEpochMilliseconds(timestamp)
        val dateTime = instant.toLocalDateTime(TimeZone.currentSystemDefault())
        val hour = dateTime.hour.toString().padStart(2, '0')
        val minute = dateTime.minute.toString().padStart(2, '0')
        val second = dateTime.second.toString().padStart(2, '0')
        return "$hour:$minute:$second"
    }

    /**
     * Formats distance in meters to kilometers with 2 decimal places.
     * 
     * @param distanceMeters Distance in meters
     * @return Formatted distance string (e.g., "5.23")
     */
    fun formatDistance(distanceMeters: Double): String {
        return formatDecimal(distanceMeters / 1000.0, 2)
    }

    /**
     * Formats a double to a string with a specific number of decimal places.
     * 
     * @param value The value to format
     * @param decimals Number of decimal places
     * @return Formatted string
     */
    fun formatDecimal(value: Double, decimals: Int): String {
        val factor = 10.0.pow(decimals.toDouble())
        val rounded = (value * factor).toLong().toDouble() / factor
        return rounded.toString()
    }

    /**
     * Formats duration in milliseconds to a human-readable string.
     * Format: "Xh Ym" or "Ym Zs" or "Zs"
     * 
     * @param durationMs Duration in milliseconds
     * @return Formatted duration string
     */
    fun formatDuration(durationMs: Long): String {
        val seconds = (durationMs / 1000).toInt()
        val minutes = seconds / 60
        val hours = minutes / 60

        return when {
            hours > 0 -> "${hours}h ${minutes % 60}m"
            minutes > 0 -> "${minutes}m ${seconds % 60}s"
            else -> "${seconds}s"
        }
    }
}
