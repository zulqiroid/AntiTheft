package com.app.antitheft.domain.useCases

import com.app.antitheft.domain.repository.AntiTheftRepository

class ObserveChargerUseCase(
    private val repository: AntiTheftRepository
) {
    operator fun invoke() = repository.observeCharger()
}