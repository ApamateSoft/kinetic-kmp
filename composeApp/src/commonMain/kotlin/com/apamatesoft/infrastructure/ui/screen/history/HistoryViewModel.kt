package com.apamatesoft.infrastructure.ui.screen.history

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.apamatesoft.kinetic.contract.repository.route.RouteRepository
import com.apamatesoft.kinetic.core.entity.Route
import com.apamatesoft.kinetic.usecase.DeleteRouteUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * ViewModel for the History screen.
 * 
 * Handles loading and displaying the list of previous routes,
 * and managing route deletion with confirmation.
 * 
 * @property routeRepository Repository for accessing route data
 * @property deleteRouteUseCase Use case for deleting routes
 */
class HistoryViewModel(
    private val routeRepository: RouteRepository,
    private val deleteRouteUseCase: DeleteRouteUseCase
) : ScreenModel {

    data class State(
        val isLoading: Boolean = false,
        val routes: List<Route> = emptyList(),
        val routeToDelete: Route? = null
    )

    sealed interface Action {
        data class OnRouteClick(val route: Route) : Action
        data class OnSwipeToDelete(val route: Route) : Action
        data object ConfirmDelete : Action
        data object CancelDelete : Action
        data object LoadRoutes : Action
    }

    private val _state = MutableStateFlow(State())
    val state: StateFlow<State> = _state.asStateFlow()

    init {
        loadRoutes()
    }

    fun onAction(action: Action) {
        when (action) {
            is Action.OnRouteClick -> handleRouteClick(action.route)
            is Action.OnSwipeToDelete -> handleSwipeToDelete(action.route)
            Action.ConfirmDelete -> handleConfirmDelete()
            Action.CancelDelete -> handleCancelDelete()
            Action.LoadRoutes -> handleLoadRoutes()
        }
    }

    private fun handleRouteClick(route: Route) {
        // TODO: Navigate to route detail screen
    }

    private fun handleSwipeToDelete(route: Route) {
        _state.value = _state.value.copy(routeToDelete = route)
    }

    private fun handleConfirmDelete() {
        _state.value.routeToDelete?.let { route ->
            deleteRoute(route.id)
        }
        _state.value = _state.value.copy(routeToDelete = null)
    }

    private fun handleCancelDelete() {
        _state.value = _state.value.copy(routeToDelete = null)
    }

    private fun handleLoadRoutes() {
        loadRoutes()
    }

    private fun loadRoutes() {
        screenModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val routes = withContext(Dispatchers.IO) {
                    routeRepository.getAll()
                }
                _state.value = _state.value.copy(
                    routes = routes,
                    isLoading = false
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    routes = emptyList(),
                    isLoading = false
                )
            }
        }
    }

    private fun deleteRoute(routeId: String) {
        screenModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val updatedRoutes = withContext(Dispatchers.IO) {
                    deleteRouteUseCase(routeId)
                }
                _state.value = _state.value.copy(
                    routes = updatedRoutes,
                    isLoading = false
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false)
            }
        }
    }
}
