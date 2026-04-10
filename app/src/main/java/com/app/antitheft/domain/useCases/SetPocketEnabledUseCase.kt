package com.app.antitheft.domain.useCases

import com.app.antitheft.domain.repository.AntiTheftRepository

class SetPocketEnabledUseCase(
    private val repository: AntiTheftRepository
) {
    suspend operator fun invoke(value: Boolean) {
        repository.setPocketEnabled(value)
    }
}