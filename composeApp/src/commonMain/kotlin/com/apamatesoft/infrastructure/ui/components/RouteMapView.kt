package com.apamatesoft.infrastructure.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.apamatesoft.kinetic.core.entity.CheckPoint

@Composable
expect fun RouteMapView(
    checkPoints: List<CheckPoint>,
    modifier: Modifier = Modifier
)
