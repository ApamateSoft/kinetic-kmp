package com.apamatesoft.infrastructure.ui.screen.home

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.apamatesoft.infrastructure.ui.component.dialog.InfoDialogState
import com.apamatesoft.infrastructure.ui.component.dialog.LocalInfoDialogController
import com.apamatesoft.infrastructure.ui.navigation.PublicNavigation
import com.apamatesoft.kinetic.core.exception.LocationException
import com.apamatesoft.infrastructure.native.getPlatform
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import kinetic.composeapp.generated.resources.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.*

/**
 * HomeScreen implementation.
 * Handles logical side of the Home screen.
 * 
 * @param viewModel The ViewModel for this screen
 */
@Composable
fun HomeScreen(viewModel: HomeViewModel) {
    val navigator = LocalNavigator.currentOrThrow
    val state by viewModel.state.collectAsState()
    val infoDialogController = LocalInfoDialogController.current

    // Extract string resources in composable context
    val gpsOffTitle = stringResource(Res.string.gps_off_title)
    val gpsOffMessage = stringResource(Res.string.gps_off_message)
    val gpsPermissionDeniedTitle = stringResource(Res.string.gps_permission_denied_title)
    val gpsPermissionDeniedMessage = stringResource(Res.string.gps_permission_denied_message)
    val gpsPermissionOpenSettings = stringResource(Res.string.gps_permission_open_settings)
    val noGpsHardwareTitle = stringResource(Res.string.no_gps_hardware_title)
    val noGpsHardwareMessage = stringResource(Res.string.no_gps_hardware_message)
    val confirmText = stringResource(Res.string.info_dialog_confirm)
    val cancelText = stringResource(Res.string.info_dialog_cancel)

    // Handle Effects
    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                HomeViewModel.Effect.NavigateToHistory -> navigator.push(PublicNavigation.History)
                is HomeViewModel.Effect.NavigateToRouteDetails -> navigator.push(PublicNavigation.RouteDetails(effect.routeId))
            }
        }
    }

    // Handle Location Exception Dialogs
    LaunchedEffect(state.locationExceptionStatus) {
        state.locationExceptionStatus?.let { status ->
            when (status) {
                LocationException.Status.GPS_OFF -> {
                    infoDialogController.show(
                        InfoDialogState(
                            title = gpsOffTitle,
                            message = gpsOffMessage,
                            cancelable = true,
                            positiveButton = InfoDialogState.Button(
                                text = confirmText
                            ) {
                                viewModel.clearLocationException()
                            }
                        )
                    )
                }
                LocationException.Status.GPS_PERMISSION_DENIED -> {
                    infoDialogController.show(
                        InfoDialogState(
                            title = gpsPermissionDeniedTitle,
                            message = gpsPermissionDeniedMessage,
                            cancelable = false,
                            positiveButton = InfoDialogState.Button(
                                text = gpsPermissionOpenSettings
                            ) {
                                viewModel.openAppSettings()
                                viewModel.clearLocationException()
                            },
                            negativeButton = InfoDialogState.Button(
                                text = cancelText
                            ) {
                                viewModel.clearLocationException()
                            }
                        )
                    )
                }
                LocationException.Status.NO_GPS_HARDWARE -> {
                    infoDialogController.show(
                        InfoDialogState(
                            title = noGpsHardwareTitle,
                            message = noGpsHardwareMessage,
                            cancelable = false,
                            positiveButton = InfoDialogState.Button(
                                text = confirmText
                            ) {
                                viewModel.clearLocationException()
                            }
                        )
                    )
                }
            }
        }
    }

    HomeContent(
        state = state,
        onAction = { action -> viewModel.onAction(action) }
    )
}

/**
 * HomeContent implementation.
 * Pure UI layer for the Home screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeContent(
    state: HomeViewModel.State,
    onAction: (HomeViewModel.Action) -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(modifier = Modifier.height(16.dp))
                NavigationDrawerItem(
                    label = { Text(stringResource(Res.string.home_drawer_history)) },
                    icon = { Icon(Icons.Default.History, contentDescription = null) },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        onAction(HomeViewModel.Action.History)
                    }
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "${stringResource(Res.string.app_version_label)} ${getPlatform().version}",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.outline
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(Res.string.app_name)) },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = stringResource(Res.string.menu_description))
                        }
                    }
                )
            },
            bottomBar = {
                BottomAppBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    actions = {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (!state.isTracking) {
                                FloatingActionButton(
                                    onClick = { onAction(HomeViewModel.Action.Start) },
                                    containerColor = MaterialTheme.colorScheme.primary
                               ) {
                                    Icon(Icons.Default.PlayArrow, contentDescription = "Start")
                                }
                            } else {
                                FloatingActionButton(
                                    onClick = { onAction(HomeViewModel.Action.Stop) },
                                    containerColor = MaterialTheme.colorScheme.errorContainer,
                                    contentColor = MaterialTheme.colorScheme.onErrorContainer
                                ) {
                                    Icon(Icons.Default.Stop, contentDescription = "Stop")
                                }
                            }
                        }
                    }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = state.speed,
                    fontSize = 80.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = stringResource(Res.string.unit_km_h),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.outline
                )
            }
        }
    }
}
