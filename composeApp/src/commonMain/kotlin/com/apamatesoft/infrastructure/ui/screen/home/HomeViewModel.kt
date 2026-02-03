package com.apamatesoft.infrastructure.ui.screen.home

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.apamatesoft.kinetic.contract.bridge.PermissionsBridge
import com.apamatesoft.kinetic.contract.repository.checkpoint.CheckPointRepository
import com.apamatesoft.kinetic.core.entity.CheckPoint
import com.apamatesoft.kinetic.core.exception.LocationException
import com.apamatesoft.kinetic.usecase.StartRouteUseCase
import com.apamatesoft.kinetic.usecase.StopCheckPointEmitterUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.roundToInt

/**
 * ViewModel for the Home screen.
 *
 * Implements Voyager's ScreenModel to handle screen lifecycle.
 */
class HomeViewModel(
    private val startRouteUseCase: StartRouteUseCase,
    private val stopCheckPointEmitterUseCase: StopCheckPointEmitterUseCase,
    private val checkPointRepository: CheckPointRepository,
    private val permissionBridge: PermissionsBridge
) : ScreenModel {

    data class State(
        val isLoading: Boolean = false,
        val isTracking: Boolean = false,
        val speed: String = "--",
        val locationExceptionStatus: LocationException.Status? = null,
        val currentRouteId: String? = null
    )

    sealed interface Action {
        object History : Action
        object Start : Action
        object Stop : Action
    }

    sealed interface Effect {
        object NavigateToHistory : Effect
        data class NavigateToRouteDetails(val routeId: String) : Effect
    }

    private val _state = MutableStateFlow(State())
    val state: StateFlow<State> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<Effect>()
    val effect: SharedFlow<Effect> = _effect.asSharedFlow()

    private val checkPointListener: suspend (CheckPoint?) -> Unit = { checkPoint ->
        checkPoint?.let {
            val speedKmH = it.speed * 3.6
            val formattedSpeed = (speedKmH * 10).roundToInt() / 10.0
            _state.value = _state.value.copy(speed = formattedSpeed.toString())
        }
    }

    fun onAction(action: Action) {
        when (action) {
            Action.History -> handleHistory()
            Action.Start -> handleStart()
            Action.Stop -> handleStop()
        }
    }

    private fun handleHistory() {
        screenModelScope.launch {
            _effect.emit(Effect.NavigateToHistory)
        }
    }

    private fun handleStart() {
        screenModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val routeId = withContext(Dispatchers.IO) {
                    startRouteUseCase()
                }
                checkPointRepository.add(checkPointListener)
                _state.value = _state.value.copy(
                    isTracking = true,
                    isLoading = false,
                    speed = "0.0",
                    locationExceptionStatus = null,
                    currentRouteId = routeId
                )
            } catch (e: LocationException) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    locationExceptionStatus = e.status
                )
            }
        }
    }

    private fun handleStop() {
        val routeId = _state.value.currentRouteId
        stopCheckPointEmitterUseCase()
        checkPointRepository.remove(checkPointListener)
        _state.value = _state.value.copy(isTracking = false, speed = "--", currentRouteId = null)
        
        if (routeId != null) {
            screenModelScope.launch {
                _effect.emit(Effect.NavigateToRouteDetails(routeId))
            }
        }
    }

    fun openAppSettings() = permissionBridge.openAppSettings()

    fun clearLocationException() {
        _state.value = _state.value.copy(locationExceptionStatus = null)
    }

    override fun onDispose() {
        checkPointRepository.remove(checkPointListener)
        super.onDispose()
    }
}