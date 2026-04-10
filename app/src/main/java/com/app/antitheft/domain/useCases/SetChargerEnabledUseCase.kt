package com.app.antitheft.domain.useCases

import com.app.antitheft.domain.repository.AntiTheftRepository

class SetChargerEnabledUseCase(
    private val repository: AntiTheftRepository
) {
    suspend operator fun invoke(value: Boolean) {
        repository.setChargerEnabled(value)
    }
}