package com.ikr.inspiration.feature.inspiration.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ikr.inspiration.feature.inspiration.domain.GetIdeasUseCase
import com.ikr.inspiration.feature.inspiration.domain.Idea
import com.ikr.inspiration.feature.inspiration.domain.ToggleIdeaCompletionUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class InspirationViewModel(
    private val getIdeasUseCase: GetIdeasUseCase,
    private val toggleIdeaCompletionUseCase: ToggleIdeaCompletionUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(InspirationUiState(emptyList()))
    val state: StateFlow<InspirationUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getIdeasUseCase().collect { ideas ->
                _state.value = InspirationUiState(ideas)
            }
        }
    }

    fun onToggle(id: String) {
        toggleIdeaCompletionUseCase(id)
    }
}

data class InspirationUiState(
    val ideas: List<Idea>
)

