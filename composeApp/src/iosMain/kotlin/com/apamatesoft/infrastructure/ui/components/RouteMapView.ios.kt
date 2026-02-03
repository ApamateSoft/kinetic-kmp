package com.apamatesoft.infrastructure.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.apamatesoft.kinetic.core.entity.CheckPoint

@Composable
actual fun RouteMapView(
    checkPoints: List<CheckPoint>,
    modifier: Modifier
) {
    // TODO: Implement with MapKit for iOS
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Text("Map view - iOS implementation pending")
    }
}
