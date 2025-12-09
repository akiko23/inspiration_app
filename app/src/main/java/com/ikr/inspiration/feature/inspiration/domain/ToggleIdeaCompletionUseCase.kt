package com.ikr.inspiration.feature.inspiration.domain

import com.ikr.inspiration.feature.inspiration.data.InspirationRepository

class ToggleIdeaCompletionUseCase(
    private val repository: InspirationRepository
) {
    operator fun invoke(id: String) {
        repository.toggleComplete(id)
    }
}

