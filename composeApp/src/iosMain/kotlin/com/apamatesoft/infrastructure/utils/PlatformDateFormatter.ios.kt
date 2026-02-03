package com.apamatesoft.infrastructure.utils

import platform.Foundation.NSDate
import platform.Foundation.NSDateFormatter
import platform.Foundation.NSLocale
import platform.Foundation.currentLocale

actual object PlatformDateFormatter {
    actual fun formatDateTime(timestamp: Long): String {
        val date = NSDate.dateWithTimeIntervalSince1970(timestamp / 1000.0)
        val formatter = NSDateFormatter()
        formatter.locale = NSLocale.currentLocale
        formatter.dateFormat = "MMM dd, yyyy - HH:mm"
        
        return formatter.stringFromDate(date).replaceFirstChar { it.uppercase() }
    }
}
