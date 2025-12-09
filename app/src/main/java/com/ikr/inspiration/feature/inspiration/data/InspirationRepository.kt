package com.ikr.inspiration.feature.inspiration.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class InspirationRepository {
    private val ideasFlow: MutableStateFlow<List<IdeaDto>> = MutableStateFlow(
        listOf(
            IdeaDto(
                id = UUID.randomUUID().toString(),
                title = "5-минутный детокс: отключить уведомления",
                mood = "Спокойствие",
                estimatedMinutes = 5,
                isQuickWin = true,
                completed = false
            ),
            IdeaDto(
                id = UUID.randomUUID().toString(),
                title = "Напиши короткое сообщение поддержки другу",
                mood = "Связь",
                estimatedMinutes = 7,
                isQuickWin = true,
                completed = false
            ),
            IdeaDto(
                id = UUID.randomUUID().toString(),
                title = "Составь микроплан на вечер из 3 пунктов",
                mood = "Фокус",
                estimatedMinutes = 10,
                isQuickWin = false,
                completed = false
            )
        )
    )

    fun observeIdeas() = ideasFlow.asStateFlow()

    fun toggleComplete(id: String) {
        ideasFlow.value = ideasFlow.value.map { idea ->
            if (idea.id == id) idea.copy(completed = !idea.completed) else idea
        }
    }

    fun addIdea(title: String, mood: String, estimatedMinutes: Int, isQuickWin: Boolean) {
        ideasFlow.value = ideasFlow.value + IdeaDto(
            id = UUID.randomUUID().toString(),
            title = title,
            mood = mood,
            estimatedMinutes = estimatedMinutes,
            isQuickWin = isQuickWin,
            completed = false
        )
    }
}

