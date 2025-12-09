package com.ikr.inspiration.feature.inspiration.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.ikr.inspiration.R
import com.ikr.inspiration.feature.inspiration.data.InspirationRepository
import com.ikr.inspiration.feature.inspiration.domain.GetIdeasUseCase
import com.ikr.inspiration.feature.inspiration.domain.Idea
import com.ikr.inspiration.feature.inspiration.domain.ToggleIdeaCompletionUseCase
import com.ikr.inspiration.ui.theme.InspirationTheme

class InspirationFragment : Fragment() {

    private val viewModel: InspirationViewModel by viewModels {
        InspirationViewModelFactory()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                InspirationTheme {
                    val state by viewModel.state.collectAsState()
                    InspirationScreen(
                        state = state,
                        onToggle = viewModel::onToggle
                    )
                }
            }
        }
    }
}

@Composable
fun InspirationScreen(
    state: InspirationUiState,
    onToggle: (String) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = stringResourceWrapper(R.string.screen_title),
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
            )
            Text(
                text = stringResourceWrapper(R.string.subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
            )
            Divider()
            Spacer(modifier = Modifier.height(8.dp))
            if (state.ideas.isEmpty()) {
                Text(
                    text = stringResourceWrapper(R.string.empty_state),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(state.ideas) { idea ->
                        IdeaCard(idea = idea, onToggle = onToggle)
                    }
                }
            }
        }
    }
}

@Composable
private fun IdeaCard(
    idea: Idea,
    onToggle: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = idea.title,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold)
                )
                Text(
                    text = "${idea.mood} • ~${idea.estimatedMinutes} мин",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                if (idea.isQuickWin) {
                    Text(
                        text = "Quick win",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
            Checkbox(
                checked = idea.completed,
                onCheckedChange = { onToggle(idea.id) }
            )
        }
    }
}

/**
 * Small helper because stringResource is only available inside modules with Compose previews.
 */
@Composable
private fun stringResourceWrapper(id: Int): String {
    return androidx.compose.ui.res.stringResource(id)
}

private class InspirationViewModelFactory : androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        val repository = InspirationRepository()
        val getIdeas = GetIdeasUseCase(repository)
        val toggle = ToggleIdeaCompletionUseCase(repository)
        @Suppress("UNCHECKED_CAST")
        return InspirationViewModel(getIdeas, toggle) as T
    }
}

