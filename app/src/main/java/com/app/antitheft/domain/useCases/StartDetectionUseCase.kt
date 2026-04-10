package com.app.antitheft.domain.useCases

import com.app.antitheft.domain.models.DetectionMode
import com.app.antitheft.domain.repository.AntiTheftRepository

class StartDetectionUseCase(
    private val repository: AntiTheftRepository
) {

    operator fun invoke(mode: DetectionMode) {
        repository.startDetection(mode)
    }
}