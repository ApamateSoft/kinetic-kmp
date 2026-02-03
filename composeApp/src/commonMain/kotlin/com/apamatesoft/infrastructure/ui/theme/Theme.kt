package com.apamatesoft.infrastructure.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * Kinetic Dark Color Scheme
 * Optimized for driving and low-light conditions
 */
private val KineticDarkColorScheme = darkColorScheme(
    primary = PrimaryRose,
    onPrimary = TextLight,
    primaryContainer = SurfaceMutedPurple,
    onPrimaryContainer = TextLight,
    
    secondary = PrimaryRed,
    onSecondary = TextLight,
    secondaryContainer = SurfaceDarkPurple,
    onSecondaryContainer = TextLight,
    
    tertiary = SurfaceMutedPurple,
    onTertiary = TextLight,
    
    background = BackgroundDarkTeal,
    onBackground = TextLight,
    
    surface = SurfaceDarkPurple,
    onSurface = TextLight,
    surfaceVariant = BackgroundDarkTeal,
    onSurfaceVariant = TextMuted,
    
    error = PrimaryRed,
    onError = TextLight,
    errorContainer = OutlineDarkBrown,
    onErrorContainer = TextLight,
    
    outline = OutlineDarkBrown,
    outlineVariant = TextDim,
    
    scrim = Color(0xFF000000)
)

/**
 * Kinetic Theme Composable
 * Applies the dark theme to the application
 */
@Composable
fun KineticTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = KineticDarkColorScheme,
        content = content
    )
}
