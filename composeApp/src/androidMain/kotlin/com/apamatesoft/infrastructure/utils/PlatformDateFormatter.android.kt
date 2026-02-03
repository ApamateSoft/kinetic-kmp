package com.apamatesoft.infrastructure.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

actual object PlatformDateFormatter {
    actual fun formatDateTime(timestamp: Long): String {
        // "MMM dd, yyyy - HH:mm" e.g. "Jan 29, 2026 - 14:30" or "ene 29, 2026 - 14:30"
        val formatter = SimpleDateFormat("MMM dd, yyyy - HH:mm", Locale.getDefault())
        return formatter.format(Date(timestamp)).replaceFirstChar { it.uppercase() }
    }
}
