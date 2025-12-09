package com.ikr.inspiration.feature.inspiration.domain

data class Idea(
    val id: String,
    val title: String,
    val mood: String,
    val estimatedMinutes: Int,
    val isQuickWin: Boolean,
    val completed: Boolean
)

