package com.apamatesoft.infrastructure.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.apamatesoft.infrastructure.utils.DateTimeFormatter
import com.apamatesoft.kinetic.core.entity.CheckPoint
import org.jetbrains.compose.resources.stringResource
import kinetic.composeapp.generated.resources.*
import kotlin.math.roundToInt

@Composable
fun SpeedChart(
    checkPoints: List<CheckPoint>,
    modifier: Modifier = Modifier
) {
    if (checkPoints.isEmpty()) return
    
    // Extract speed data in Km/h (m/s * 3.6)
    val speedData = checkPoints.map { (it.speed * 3.6).toFloat() }
    val avgSpeedData = checkPoints.map { (it.avgSpeed * 3.6).toFloat() }
    
    val profileTitle = stringResource(Res.string.chart_speed_profile)
    val speedLabel = stringResource(Res.string.chart_label_speed)
    val timeLabel = stringResource(Res.string.chart_label_time)
    val avgLabel = stringResource(Res.string.chart_label_avg)
    val unitKmH = stringResource(Res.string.unit_km_h)
    
    ChartCard(
        title = profileTitle,
        legendLabel = "$speedLabel ($unitKmH)",
        legendColor = MaterialTheme.colorScheme.primary,
        modifier = modifier
    ) {
        SimpleLineChart(
            data = speedData,
            modifier = Modifier.fillMaxSize(),
            lineColor = MaterialTheme.colorScheme.primary,
            overlayData = avgSpeedData,
            overlayColor = Color.Gray,
            valueFormatter = { index, value -> 
                val point = checkPoints[index]
                val time = DateTimeFormatter.formatTime(point.unixTime)
                val avg = avgSpeedData[index]
                "$timeLabel: $time\n$speedLabel: ${DateTimeFormatter.formatDecimal(value.toDouble(), 1)} $unitKmH\n$avgLabel: ${DateTimeFormatter.formatDecimal(avg.toDouble(), 1)} $unitKmH"
            }
        )
    }
}

@Composable
fun AltitudeChart(
    checkPoints: List<CheckPoint>,
    modifier: Modifier = Modifier
) {
    if (checkPoints.isEmpty()) return
    
    // Extract altitude data
    val data = checkPoints.map { it.coordinate.altitude.toFloat() }
    
    val profileTitle = stringResource(Res.string.chart_altitude_profile)
    val altitudeLabel = stringResource(Res.string.chart_label_altitude)
    val timeLabel = stringResource(Res.string.chart_label_time)
    val unitM = stringResource(Res.string.unit_m)
    
    ChartCard(
        title = profileTitle,
        legendLabel = "$altitudeLabel ($unitM)",
        legendColor = MaterialTheme.colorScheme.tertiary,
        modifier = modifier
    ) {
        SimpleLineChart(
            data = data,
            modifier = Modifier.fillMaxSize(),
            lineColor = MaterialTheme.colorScheme.tertiary,
            valueFormatter = { index, value -> 
                val point = checkPoints[index]
                val time = DateTimeFormatter.formatTime(point.unixTime)
                "$timeLabel: $time\n$altitudeLabel: ${DateTimeFormatter.formatDecimal(value.toDouble(), 1)} $unitM"
            }
        )
    }
}

@Composable
private fun ChartCard(
    title: String,
    legendLabel: String,
    legendColor: Color,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.weight(1f))
                Surface(
                    color = legendColor,
                    modifier = Modifier.size(10.dp),
                    shape = MaterialTheme.shapes.extraSmall
                ) {}
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = legendLabel,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                content()
            }
        }
    }
}

@Composable
private fun SimpleLineChart(
    data: List<Float>,
    modifier: Modifier = Modifier,
    lineColor: Color = MaterialTheme.colorScheme.primary,
    overlayData: List<Float>? = null,
    overlayColor: Color = Color.Gray,
    valueFormatter: (Int, Float) -> String
) {
    var selectedIndex by remember { mutableStateOf<Int?>(null) }
    val textColor = MaterialTheme.colorScheme.onSurface
    val surfaceColor = MaterialTheme.colorScheme.surfaceContainerHigh

    val updateSelection = { x: Float, width: Float ->
        if (data.isNotEmpty()) {
            val stepX = width / (data.size - 1).coerceAtLeast(1)
            selectedIndex = (x / stepX).roundToInt().coerceIn(0, data.lastIndex)
        }
    }

    Canvas(
        modifier = modifier.pointerInput(Unit) {
            detectTapGestures(
                onPress = { offset ->
                    updateSelection(offset.x, size.width.toFloat())
                },
                onTap = { offset ->
                     updateSelection(offset.x, size.width.toFloat())
                }
            )
        }.pointerInput(Unit) {
            detectHorizontalDragGestures(
                onDragStart = { offset -> updateSelection(offset.x, size.width.toFloat()) },
                onDragEnd = { /* Keep last selection */ },
                onHorizontalDrag = { change, _ -> 
                    updateSelection(change.position.x, size.width.toFloat())
                }
            )
        }
    ) {
        if (data.isEmpty()) return@Canvas
        
        val width = size.width
        val height = size.height
        
        // Calculate range considering both data and overlay
        val allValues = if (overlayData != null) data + overlayData else data
        val maxVal = allValues.maxOrNull() ?: 1f
        val minVal = allValues.minOrNull() ?: 0f
        val range = (maxVal - minVal).coerceAtLeast(1f)
        
        val stepX = width / (data.size - 1).coerceAtLeast(1)
        
        // 1. Draw Overlay Path (Running Average)
        if (overlayData != null && overlayData.size == data.size) {
            val overlayPath = Path().apply {
                val startY = height - ((overlayData.first() - minVal) / range) * height
                moveTo(0f, startY)
                
                overlayData.forEachIndexed { index, value ->
                    if (index == 0) return@forEachIndexed
                    val x = index * stepX
                    val y = height - ((value - minVal) / range) * height
                    lineTo(x, y)
                }
            }
            drawPath(
                path = overlayPath,
                color = overlayColor.copy(alpha = 0.7f),
                style = Stroke(
                    width = 2.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                )
            )
        }

        // 2. Draw Main Data Path
        val path = Path().apply {
            val startY = height - ((data.first() - minVal) / range) * height
            moveTo(0f, startY)
            
            data.forEachIndexed { index, value ->
                if (index == 0) return@forEachIndexed
                val x = index * stepX
                val y = height - ((value - minVal) / range) * height
                lineTo(x, y)
            }
        }
        
        drawPath(
            path = path,
            color = lineColor,
            style = Stroke(width = 2.dp.toPx())
        )
        
        // 3. Draw Selection Indicator
        selectedIndex?.let { index ->
            val value = data[index]
            val x = index * stepX
            val y = height - ((value - minVal) / range) * height
            
            // Vertical Line
            drawLine(
                color = Color.DarkGray,
                start = Offset(x, 0f),
                end = Offset(x, height),
                strokeWidth = 1.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
            )
            
            // Dot on Main Line
            drawCircle(
                color = lineColor,
                radius = 4.dp.toPx(),
                center = Offset(x, y)
            )
            
            // Dot on Overlay Line
             if (overlayData != null && index in overlayData.indices) {
                 val overlayValue = overlayData[index]
                 val overlayY = height - ((overlayValue - minVal) / range) * height
                 drawCircle(
                    color = overlayColor,
                    radius = 3.dp.toPx(),
                    center = Offset(x, overlayY)
                )
             }
        }
    }
    
    // Overlay for Tooltip
    if (selectedIndex != null) {
        val index = selectedIndex!!
        val value = data[index]
        val text = valueFormatter(index, value)
        
        Box(modifier = Modifier.fillMaxSize()) {
            Surface(
                color = surfaceColor,
                shadowElevation = 4.dp,
                shape = MaterialTheme.shapes.small,
                modifier = Modifier
                    .align(Alignment.TopStart) // Fixed position or dynamic
                    .padding(4.dp)
            ) {
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(8.dp),
                    color = textColor
                )
            }
        }
    }
}
