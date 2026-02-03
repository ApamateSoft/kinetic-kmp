package com.apamatesoft.infrastructure.ui.navigation

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import com.apamatesoft.infrastructure.ui.screen.home.HomeScreen

/**
 * Main navigation implementation using Voyager.
 */
@Composable
fun Navigation() {
    Navigator(PublicNavigation.Home) { navigator ->
        SlideTransition(navigator)
    }
}
