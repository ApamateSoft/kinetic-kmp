package com.apamatesoft.infrastructure.utils

expect object PlatformDateFormatter {
    fun formatDateTime(timestamp: Long): String
}
