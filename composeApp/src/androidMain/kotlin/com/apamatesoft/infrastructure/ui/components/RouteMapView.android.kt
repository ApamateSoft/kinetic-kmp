package com.apamatesoft.infrastructure.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.apamatesoft.kinetic.core.entity.CheckPoint
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.Polyline

@Composable
actual fun RouteMapView(
    checkPoints: List<CheckPoint>,
    modifier: Modifier
) {
    val context = LocalContext.current
    val primaryColor = MaterialTheme.colorScheme.primary.toArgb()
    val lifecycleOwner = LocalLifecycleOwner.current
    
    if (checkPoints.isEmpty()) {
        Box(modifier = modifier, contentAlignment = Alignment.Center) {
            Text("No route data available")
        }
        return
    }

    // Configure osmdroid
    remember {
        Configuration.getInstance().userAgentValue = context.packageName
    }

    // Create MapView instance to manage its lifecycle
    val mapView = remember {
        MapView(context).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(false) // Disable interactions
            isClickable = false
            isFocusable = false
            zoomController.setVisibility(org.osmdroid.views.CustomZoomButtonsController.Visibility.NEVER)
        }
    }

    // Handle Lifecycle
    DisposableEffect(lifecycleOwner, mapView) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> mapView.onResume()
                Lifecycle.Event.ON_PAUSE -> mapView.onPause()
                else -> {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            mapView.onDetach()
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { mapView },
        update = { map ->
            // Clear existing overlays to avoid duplicates if update is called
            map.overlays.clear()
            
            val geoPoints = checkPoints.map { GeoPoint(it.coordinate.lat, it.coordinate.lng) }
            
            // 1. Draw Route
            val polyline = Polyline().apply {
                setPoints(geoPoints)
                outlinePaint.color = primaryColor
                outlinePaint.strokeWidth = 10f
            }
            map.overlays.add(polyline)
            
            // 2. Start Marker
            val startMarker = Marker(map).apply {
                position = geoPoints.first()
                title = "Start"
                setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            }
            map.overlays.add(startMarker)
            
            // 3. End Marker
            val endMarker = Marker(map).apply {
                position = geoPoints.last()
                title = "End"
                setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            }
            map.overlays.add(endMarker)
            
            // 4. Zoom to Bounds (Safe implementation)
            map.addOnLayoutChangeListener(object : android.view.View.OnLayoutChangeListener {
                override fun onLayoutChange(
                    v: android.view.View?,
                    left: Int,
                    top: Int,
                    right: Int,
                    bottom: Int,
                    oldLeft: Int,
                    oldTop: Int,
                    oldRight: Int,
                    oldBottom: Int
                ) {
                    if (map.width > 0 && map.height > 0) {
                        map.removeOnLayoutChangeListener(this) // Only need to do this once
                        try {
                            map.zoomToBoundingBox(
                                org.osmdroid.util.BoundingBox.fromGeoPoints(geoPoints),
                                false, // animated = false
                                100 // buffer
                            )
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }
            })
            
            map.invalidate()
        }
    )
}
