package com.app.antitheft.presentation.screens.splash.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.antitheft.presentation.screens.splash.events.SplashNavEvents
import com.app.antitheft.presentation.screens.splash.states.SplashScreenStates
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SplashViewModel: ViewModel() {

    private val _state = MutableStateFlow(SplashScreenStates())
    val states = _state.asStateFlow()

    private val _navEvent= MutableSharedFlow<SplashNavEvents>()
    val navEvent = _navEvent.asSharedFlow()

    init {
        splashFlow()
    }

    fun splashFlow(){
        viewModelScope.launch {
            delay(2500)
            _navEvent.emit(SplashNavEvents.NavigateToMainScreen)
        }
    }

}