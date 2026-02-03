package com.apamatesoft.infrastructure.ui.screen.routedetails

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.apamatesoft.kinetic.contract.repository.route.RouteLocalSource
import com.apamatesoft.kinetic.core.entity.Route
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * ViewModel for the Route Details screen.
 * 
 * Responsible for loading the specific route data.
 * 
 * @property routeRepository Repository for accessing route data
 */
class RouteDetailsViewModel(
    private val routeRepository: RouteLocalSource
) : ScreenModel {

    data class State(
        val isLoading: Boolean = false,
        val route: Route? = null,
        val error: String? = null
    )

    private val _state: MutableStateFlow<State> = MutableStateFlow<State>(State())
    val state: StateFlow<State> = _state.asStateFlow()

    /**
     * Initializes the ViewModel by loading the route with the specified ID.
     * 
     * @param routeId The ID of the route to load.
     */
    fun initialize(routeId: String) {
        if (_state.value.route != null || _state.value.isLoading) return
        
        screenModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            try {
                val route: Route? = withContext(Dispatchers.IO) {
                    routeRepository.getById(routeId)
                }
                if (route != null) {
                    _state.value = _state.value.copy(route = route, isLoading = false)
                } else {
                    _state.value = _state.value.copy(isLoading = false, error = "Route not found")
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = e.message ?: "Unknown error")
            }
        }
    }
}
