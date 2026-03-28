package org.birdper.whatnext.ui.tracked

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.snapshotFlow
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.birdper.whatnext.domain.model.SearchTitle
import org.birdper.whatnext.domain.model.Title
import org.birdper.whatnext.domain.model.onFailure
import org.birdper.whatnext.domain.model.onSuccess
import org.birdper.whatnext.domain.repository.TitleRepository
import org.birdper.whatnext.ui.tracked.model.SearchUiState
import org.birdper.whatnext.ui.tracked.model.TrackedTitlesUiState
import org.birdper.whatnext.util.CoroutineInstance
import org.birdper.whatnext.util.CoroutineInstanceImpl

class TrackedTitlesFeature(
    private val repository: TitleRepository,
    coroutineInstance: CoroutineInstance = CoroutineInstanceImpl(),
) : CoroutineInstance by coroutineInstance {

    private val _trackedState = MutableStateFlow<TrackedTitlesUiState>(TrackedTitlesUiState.Idle)
    val trackedState = _trackedState.asStateFlow()

    private val _rawSearchState = MutableStateFlow<SearchUiState<Title>>(SearchUiState.Idle)
    val searchState: StateFlow<SearchUiState<SearchTitle>> = combine(
        _rawSearchState,
        repository.getTrackedTitleIds()
    ) { rawState, trackedIds ->
        when (rawState) {
            is SearchUiState.Idle -> SearchUiState.Idle
            is SearchUiState.Loading -> SearchUiState.Loading
            is SearchUiState.Error -> SearchUiState.Error(rawState.error)
            is SearchUiState.Data -> {
                val searchedTitles = rawState.titles.map { title ->
                    SearchTitle(
                        title = title,
                        isTracked = trackedIds.contains(title.kpId)
                    )
                }
                SearchUiState.Data(searchedTitles)
            }
        }
    }.stateIn(
        scope = coroutineScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = SearchUiState.Idle
    )

    val searchFieldState = TextFieldState()

    init {
        observeSearchQuery()
        loadTrackedTitles()
    }

    @OptIn(FlowPreview::class)
    private fun observeSearchQuery() {
        coroutineScope.launch {
            snapshotFlow { searchFieldState.text }
                .debounce(500)
                .filter { it.isNotBlank() }
                .collectLatest { queryFieldState ->
                    _rawSearchState.value = SearchUiState.Loading

                    repository.searchByKeyword(queryFieldState.toString())
                        .onSuccess { titles ->
                            _rawSearchState.value = SearchUiState.Data(titles)
                        }
                        .onFailure { error ->
                            _rawSearchState.value = SearchUiState.Error(error)
                        }
                }
        }
    }

    private fun loadTrackedTitles() {
        coroutineScope.launch {
            _trackedState.value = TrackedTitlesUiState.Loading

            repository.getTrackedTitles().collect { titles ->
                if (titles.isEmpty()) {
                    _trackedState.value = TrackedTitlesUiState.Idle
                } else {
                    _trackedState.value = TrackedTitlesUiState.Data(titles)
                }
            }
        }
    }

    fun saveToTracked(title: Title) {
        coroutineScope.launch {
            repository.saveToTracked(title)
        }
    }

    fun removeTitle(title: Title) {
        coroutineScope.launch {
            repository.removeFromTracked(title)
        }
    }
}