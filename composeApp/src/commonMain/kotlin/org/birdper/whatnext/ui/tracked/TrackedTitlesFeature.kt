package org.birdper.whatnext.ui.tracked

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.snapshotFlow
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.birdper.whatnext.domain.model.Title
import org.birdper.whatnext.domain.model.onFailure
import org.birdper.whatnext.domain.model.onSuccess
import org.birdper.whatnext.domain.repository.TitleRepository
import org.birdper.whatnext.ui.tracked.model.TrackedTitlesScreenState
import org.birdper.whatnext.ui.tracked.model.TrackedTitlesUiState
import org.birdper.whatnext.util.CoroutineInstanceImpl
import org.birdper.whatnext.util.CoroutineInstance

class TrackedTitlesFeature(
    private val repository: TitleRepository,
    coroutineScope: CoroutineInstance = CoroutineInstanceImpl(),
) : CoroutineInstance by coroutineScope {

    private val _state = MutableStateFlow(TrackedTitlesScreenState())
    val state = _state.asStateFlow()

    val searchFieldState = TextFieldState()

    init {
        observeSearchQuery()
        loadTitles()
    }

    @OptIn(FlowPreview::class)
    private fun observeSearchQuery() {
        coroutineScope.launch {
            snapshotFlow { searchFieldState.text }
                .filter { it.isNotBlank() }
                .debounce(500)
                .collectLatest { textFieldState ->
                    repository.searchByKeyword(textFieldState.toString())
                        .onSuccess { foundedTitles ->
                            _state.update { prevState ->
                                prevState.copy(searchState = TrackedTitlesUiState.Data(foundedTitles))
                            }
                        }.onFailure { error ->
                            _state.update { prevState ->
                                prevState.copy(searchState = TrackedTitlesUiState.Error(error))
                            }
                        }
                }
        }
    }

    fun saveToTracked(title: Title) {
        coroutineScope.launch {
            repository.saveToTracked(title)
        }
    }

    private fun loadTitles() {
        coroutineScope.launch {
            _state.update { prevState ->
                prevState.copy(trackedListState = TrackedTitlesUiState.Loading)
            }
            repository.getTrackedTitles().collect {
                _state.update { prevState ->
                    prevState.copy(trackedListState = TrackedTitlesUiState.Data(it))
                }
            }
        }
    }

    fun removeTitle(id: Int) {
        coroutineScope.launch {
            repository.removeFromTracked(id)
        }
    }
}