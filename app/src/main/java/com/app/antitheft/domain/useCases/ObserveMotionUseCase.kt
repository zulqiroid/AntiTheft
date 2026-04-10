package com.app.antitheft.domain.useCases

import com.app.antitheft.domain.repository.AntiTheftRepository

class ObserveMotionUseCase(
    private val repository: AntiTheftRepository
) {
    operator fun invoke() = repository.observeMotion()
}