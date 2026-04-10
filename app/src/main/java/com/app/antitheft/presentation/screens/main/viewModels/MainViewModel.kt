package com.app.antitheft.presentation.screens.main.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.antitheft.domain.models.DetectionMode
import com.app.antitheft.domain.useCases.*
import com.app.antitheft.presentation.screens.main.events.MainScreenEvents
import com.app.antitheft.presentation.screens.main.states.MainUiState
 import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
 import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(
    private val startDetection: StartDetectionUseCase,
    private val stopDetection: StopDetectionUseCase,
    private val observePocket: ObservePocketUseCase,
    private val observeCharger: ObserveChargerUseCase,
    private val observeMotion: ObserveMotionUseCase,
    private val setPocket: SetPocketEnabledUseCase,
    private val setCharger: SetChargerEnabledUseCase,
    private val setMotion: SetMotionEnabledUseCase
) : ViewModel() {

    val uiState: StateFlow<MainUiState> = combine(
        observePocket(),
        observeCharger(),
        observeMotion()
    ) { pocket, charger, motion ->
        MainUiState(
            isPocketEnabled = pocket,
            isChargerEnabled = charger,
            isMotionEnabled = motion
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainUiState()
    )

    fun onEvent(events: MainScreenEvents) {
        when (events) {

            MainScreenEvents.OnPocketButtonClicked -> {
                toggleMode(
                    mode = DetectionMode.POCKET,
                    current = uiState.value.isPocketEnabled,
                    setPref = { setPocket(it) }
                )
            }

            MainScreenEvents.OnChargerButtonClicked -> {
                toggleMode(
                    mode = DetectionMode.CHARGER,
                    current = uiState.value.isChargerEnabled,
                    setPref = { setCharger(it) }
                )
            }

            MainScreenEvents.OnMotionButtonClicked -> {
                toggleMode(
                    mode = DetectionMode.MOTION,
                    current = uiState.value.isMotionEnabled,
                    setPref = { setMotion(it) }
                )
            }
        }
    }

    private fun toggleMode(
        mode: DetectionMode,
        current: Boolean,
        setPref: suspend (Boolean) -> Unit
    ) {
        val enabled = !current

        viewModelScope.launch {
            setPref(enabled)

            if (enabled) {
                startDetection(mode)
            } else {
                stopDetection(mode)
            }
        }
    }
}