package com.apamatesoft.infrastructure.ui.screen.history

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.apamatesoft.infrastructure.ui.component.dialog.InfoDialogState
import com.apamatesoft.infrastructure.ui.component.dialog.LocalInfoDialogController
import com.apamatesoft.infrastructure.utils.DateTimeFormatter
import com.apamatesoft.infrastructure.ui.navigation.PublicNavigation
import com.apamatesoft.kinetic.core.entity.Route
import org.jetbrains.compose.resources.stringResource
import kinetic.composeapp.generated.resources.*

/**
 * HistoryScreen implementation.
 * Handles logical side of the History screen.
 * 
 * @param viewModel The ViewModel for this screen
 */
@Composable
fun HistoryScreen(viewModel: HistoryViewModel) {
    val state by viewModel.state.collectAsState()
    val infoDialogController = LocalInfoDialogController.current
    val navigator = LocalNavigator.currentOrThrow

    // Get string resources outside LaunchedEffect
    val deleteTitle = stringResource(Res.string.history_delete_title)
    val deleteMessage = stringResource(Res.string.history_delete_message)
    val deleteConfirm = stringResource(Res.string.history_delete_confirm)
    val deleteCancel = stringResource(Res.string.history_delete_cancel)

    // Show delete confirmation dialog when routeToDelete is not null
    LaunchedEffect(state.routeToDelete) {
        state.routeToDelete?.let {
            infoDialogController.show(
                InfoDialogState(
                    title = deleteTitle,
                    message = deleteMessage,
                    positiveButton = InfoDialogState.Button(
                        text = deleteConfirm,
                        onClick = { viewModel.onAction(HistoryViewModel.Action.ConfirmDelete) }
                    ),
                    negativeButton = InfoDialogState.Button(
                        text = deleteCancel,
                        onClick = { viewModel.onAction(HistoryViewModel.Action.CancelDelete) }
                    )
                )
            )
        }
    }

    HistoryContent(
        state = state,
        onAction = { action -> 
            if (action is HistoryViewModel.Action.OnRouteClick) {
                navigator.push(PublicNavigation.RouteDetails(action.route.id))
            } else {
                viewModel.onAction(action)
            }
        },
        onBackClick = { navigator.replaceAll(PublicNavigation.Home) }
    )
}

/**
 * HistoryContent implementation.
 * Pure UI layer for the History screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryContent(
    state: HistoryViewModel.State,
    onAction: (HistoryViewModel.Action) -> Unit,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(Res.string.history_title)) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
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
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.primary
                )
            } else if (state.routes.isEmpty()) {
                EmptyState()
            } else {
                RouteList(
                    routes = state.routes,
                    onRouteClick = { route -> onAction(HistoryViewModel.Action.OnRouteClick(route)) },
                    onSwipeToDelete = { route -> onAction(HistoryViewModel.Action.OnSwipeToDelete(route)) }
                )
            }
        }
    }
}

@Composable
private fun EmptyState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(Res.string.history_empty),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun RouteList(
    routes: List<Route>,
    onRouteClick: (Route) -> Unit,
    onSwipeToDelete: (Route) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            items = routes,
            key = { route -> route.id }
        ) { route ->
            SwipeToDeleteItem(
                route = route,
                onSwipeToDelete = onSwipeToDelete,
                onClick = { onRouteClick(route) }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SwipeToDeleteItem(
    route: Route,
    onSwipeToDelete: (Route) -> Unit,
    onClick: () -> Unit
) {
    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { dismissValue ->
            if (dismissValue == SwipeToDismissBoxValue.StartToEnd) {
                onSwipeToDelete(route)
                false // Return false to make it snap back
            } else {
                false
            }
        }
    )

    SwipeToDismissBox(
        state = dismissState,
        backgroundContent = {
            DismissBackground(dismissState.dismissDirection)
        },
        content = {
            RouteItem(
                route = route,
                onClick = onClick
            )
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DismissBackground(dismissDirection: SwipeToDismissBoxValue) {
    val color = when (dismissDirection) {
        SwipeToDismissBoxValue.StartToEnd -> MaterialTheme.colorScheme.error
        else -> Color.Transparent
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color, shape = RoundedCornerShape(12.dp))
            .padding(horizontal = 20.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        if (dismissDirection == SwipeToDismissBoxValue.StartToEnd) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Delete",
                tint = MaterialTheme.colorScheme.onError
            )
        }
    }
}

@Composable
private fun RouteItem(
    route: Route,
    onClick: () -> Unit
) {
    val distanceKm = DateTimeFormatter.formatDistance(route.distance)
    val duration = DateTimeFormatter.formatDuration(route.duration)
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Date and Time
            Text(
                text = DateTimeFormatter.formatDateTime(route.createdAt),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Distance
                RouteDetail(
                    label = "$distanceKm km",
                    color = MaterialTheme.colorScheme.primary
                )

                // Duration
                RouteDetail(
                    label = duration,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

@Composable
private fun RouteDetail(
    label: String,
    color: Color
) {
    Text(
        text = label,
        style = MaterialTheme.typography.bodyMedium,
        color = color,
        fontWeight = FontWeight.Medium
    )
}
