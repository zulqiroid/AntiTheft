package com.app.antitheft.presentation.screens.main.viewModels

import androidx.lifecycle.ViewModel
import com.app.antitheft.domain.models.DetectionMode
import com.app.antitheft.domain.useCases.StartDetectionUseCase
import com.app.antitheft.domain.useCases.StopDetectionUseCase
import com.app.antitheft.presentation.screens.main.events.MainScreenEvents
import com.app.antitheft.presentation.screens.main.states.MainUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MainViewModel(
    private val startDetection: StartDetectionUseCase,
    private val stopDetection: StopDetectionUseCase
): ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun onEvent(events: MainScreenEvents){
        when(events){
            MainScreenEvents.OnChargerButtonClicked -> {
                val current = _uiState.value
                val enabled = !current.isChargerEnabled

                if (enabled) {
                    startDetection(DetectionMode.CHARGER)
                } else {
                    stopDetection(DetectionMode.CHARGER)
                }

                _uiState.value = current.copy(isChargerEnabled = enabled)
            }

            MainScreenEvents.OnMotionButtonClicked -> {
                val current = _uiState.value
                val enabled = !current.isMotionEnabled

                if (enabled) {
                    startDetection(DetectionMode.MOTION)
                } else {
                    stopDetection(DetectionMode.MOTION)
                }

                _uiState.value = current.copy(isMotionEnabled = enabled)
            }

            MainScreenEvents.OnPocketButtonClicked -> {
                val current = _uiState.value
                val enabled = !current.isPocketEnabled

                if (enabled) {
                    startDetection(DetectionMode.POCKET)
                } else {
                    stopDetection(DetectionMode.POCKET)
                }

                _uiState.value = current.copy(isPocketEnabled = enabled)
            }
        }
    }
}