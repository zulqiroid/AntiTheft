package com.app.antitheft.presentation.screens.main.events

sealed class MainScreenEvents {
    object OnPocketButtonClicked: MainScreenEvents()
    object OnChargerButtonClicked: MainScreenEvents()
    object OnMotionButtonClicked: MainScreenEvents()
}