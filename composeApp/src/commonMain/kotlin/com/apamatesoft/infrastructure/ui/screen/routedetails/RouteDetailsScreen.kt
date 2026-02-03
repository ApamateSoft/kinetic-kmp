package com.apamatesoft.infrastructure.ui.screen.routedetails

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.apamatesoft.infrastructure.utils.DateTimeFormatter
import org.jetbrains.compose.resources.stringResource
import kinetic.composeapp.generated.resources.*
import com.apamatesoft.infrastructure.ui.components.RouteMapView
//import com.apamatesoft.infrastructure.ui.components.SpeedChart
//import com.apamatesoft.infrastructure.ui.components.AltitudeChart
import com.apamatesoft.kinetic.core.entity.Route

/**
 * Screen for displaying details and statistics of a completed route.
 * 
 * @param routeId The ID of the route to display
 * @param viewModel The ViewModel for this screen
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RouteDetailsScreen(
    routeId: String,
    viewModel: RouteDetailsViewModel
) {
    val navigator = LocalNavigator.currentOrThrow
    val state by viewModel.state.collectAsState(initial = RouteDetailsViewModel.State())

    LaunchedEffect(Unit) {
        viewModel.initialize(routeId)
    }

    val titleText: String = stringResource(Res.string.route_details_title)
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(titleText) },
                navigationIcon = {
                    IconButton(onClick = { navigator.pop() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else if (state.error != null) {
                Text(
                    text = state.error ?: "Error",
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.error
                )
            } else {
                state.route?.let { route ->
                    RouteDetailsContent(route = route)
                }
            }
        }
    }
}

@Composable
private fun RouteDetailsContent(route: Route) {
    val distanceLabel: String = stringResource(Res.string.route_details_distance)
    val durationLabel: String = stringResource(Res.string.route_details_duration)
    val avgSpeedLabel: String = stringResource(Res.string.route_details_avg_speed)
    val maxSpeedLabel: String = stringResource(Res.string.route_details_max_speed)
    val elevationGainLabel: String = stringResource(Res.string.route_details_elevation_gain)
    val elevationLossLabel: String = stringResource(Res.string.route_details_elevation_loss)
    val movingTimeLabel: String = stringResource(Res.string.route_details_moving_time)
    val minAltitudeLabel: String = stringResource(Res.string.route_details_min_altitude)
    val maxAltitudeLabel: String = stringResource(Res.string.route_details_max_altitude)
    val unitKm: String = stringResource(Res.string.unit_km)
    val unitM: String = stringResource(Res.string.unit_m)
    val unitKmH: String = stringResource(Res.string.unit_km_h_label)
    
    val stats = listOf(
        StatItem(distanceLabel, DateTimeFormatter.formatDistance(route.distance) + " " + unitKm, MaterialTheme.colorScheme.primary),
        StatItem(durationLabel, DateTimeFormatter.formatDuration(route.duration), MaterialTheme.colorScheme.secondary),
        StatItem(avgSpeedLabel, DateTimeFormatter.formatDecimal(route.avgSpeed * 3.6, 1) + " " + unitKmH, MaterialTheme.colorScheme.tertiary),
        StatItem(maxSpeedLabel, DateTimeFormatter.formatDecimal(route.maxSpeed * 3.6, 1) + " " + unitKmH, Color(0xFFFF5722)),
        StatItem(elevationGainLabel, DateTimeFormatter.formatDecimal(route.elevationGain, 1) + " " + unitM, Color(0xFF4CAF50)),
        StatItem(elevationLossLabel, DateTimeFormatter.formatDecimal(route.elevationLoss, 1) + " " + unitM, Color(0xFFF44336)),
        StatItem(movingTimeLabel, DateTimeFormatter.formatDuration(route.movingTime), MaterialTheme.colorScheme.primaryContainer),
        StatItem(minAltitudeLabel, DateTimeFormatter.formatDecimal(route.minAltitude, 1) + " " + unitM, Color.Gray),
        StatItem(maxAltitudeLabel, DateTimeFormatter.formatDecimal(route.maxAltitude, 1) + " " + unitM, Color.DarkGray)
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Date Header
        item {
            Text(
                text = DateTimeFormatter.formatDateTime(route.createdAt),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
        }

        // 2. Map
        if (route.checkPoints.isNotEmpty()) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    RouteMapView(
                        checkPoints = route.checkPoints,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }

        // 3. Speed Chart
        /*
        // [KINETIC PRO FEATURE]
        // IMPORTANT: DO NOT DELETE THIS CODE. 
        // This functionality is reserved for the Pro version. 
        // It is commented out for the MVP release.
        if (route.checkPoints.isNotEmpty()) {
            item {
                SpeedChart(
                    checkPoints = route.checkPoints,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp) // Reduced height ~ 1/3 less than 250
                )
            }
        }
        */

        // 4. Altitude Chart
        /*
        // [KINETIC PRO FEATURE]
        // IMPORTANT: DO NOT DELETE THIS CODE. 
        // This functionality is reserved for the Pro version. 
        // It is commented out for the MVP release.
        if (route.checkPoints.isNotEmpty()) {
            item {
                AltitudeChart(
                    checkPoints = route.checkPoints,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp) // Reduced height
                )
            }
        }
        */
        
        item {
             HorizontalDivider()
        }

        // 5. Statistics Grid (Manual Layout for LazyColumn)
        // We group stats in pairs of 2 to mimic a grid
        item {
            stats.chunked(2).forEach { rowStats ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowStats.forEach { stat ->
                        Box(modifier = Modifier.weight(1f)) {
                            StatCard(stat.label, stat.value, stat.color)
                        }
                    }
                    // Fill empty space if odd number of items
                    if (rowStats.size == 1) {
                         Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

private data class StatItem(
    val label: String,
    val value: String,
    val color: Color
)

@Composable
private fun StatCard(
    label: String,
    value: String,
    color: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = color
            )
        }
    }
}
