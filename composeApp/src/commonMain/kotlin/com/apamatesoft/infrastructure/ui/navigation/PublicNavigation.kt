package com.apamatesoft.infrastructure.ui.navigation

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.koinScreenModel
import com.apamatesoft.infrastructure.ui.screen.home.HomeScreen
import com.apamatesoft.infrastructure.ui.screen.home.HomeViewModel
import com.apamatesoft.infrastructure.ui.screen.history.HistoryScreen
import com.apamatesoft.infrastructure.ui.screen.history.HistoryViewModel
import com.apamatesoft.infrastructure.ui.screen.routedetails.RouteDetailsScreen
import com.apamatesoft.infrastructure.ui.screen.routedetails.RouteDetailsViewModel

/**
 * Sealed class representing all public screens in the application.
 */
sealed class PublicNavigation : Screen {

    /**
     * Home Screen.
     */
    object Home : PublicNavigation() {
        @Composable
        override fun Content() = HomeScreen(
            viewModel = koinScreenModel<HomeViewModel>()
        )
    }

    /**
     * History Screen.
     */
    object History : PublicNavigation() {
        @Composable
        override fun Content() = HistoryScreen(
            viewModel = koinScreenModel<HistoryViewModel>()
        )
    }

    /**
     * Route Details Screen.
     * 
     * @property routeId The ID of the route to display
     */
    data class RouteDetails(val routeId: String) : PublicNavigation() {
        @Composable
        override fun Content() = RouteDetailsScreen(
            routeId = routeId,
            viewModel = koinScreenModel<RouteDetailsViewModel>()
        )
    }

}
