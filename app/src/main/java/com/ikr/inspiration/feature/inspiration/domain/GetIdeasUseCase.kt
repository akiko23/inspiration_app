package com.ikr.inspiration.feature.inspiration.domain

import com.ikr.inspiration.feature.inspiration.data.InspirationRepository
import kotlinx.coroutines.flow.map

class GetIdeasUseCase(
    private val repository: InspirationRepository
)
{
    operator fun invoke() = repository.observeIdeas().map { list ->
        list.map { dto ->
            Idea(
                id = dto.id,
                title = dto.title,
                mood = dto.mood,
                estimatedMinutes = dto.estimatedMinutes,
                isQuickWin = dto.isQuickWin,
                completed = dto.completed
            )
        }
    }
}

