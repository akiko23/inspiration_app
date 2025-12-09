package com.ikr.inspiration.feature.inspiration.data

data class IdeaDto(
    val id: String,
    val title: String,
    val mood: String,
    val estimatedMinutes: Int,
    val isQuickWin: Boolean,
    val completed: Boolean
)

