package org.birdper.whatnext.ui.tracked.model

import org.birdper.whatnext.domain.model.DataError
import org.birdper.whatnext.domain.model.Title

sealed interface TrackedTitlesUiState {
    object Idle : TrackedTitlesUiState
    object Loading : TrackedTitlesUiState
    data class Data(val titles: List<Title>) : TrackedTitlesUiState
    data class Error(val error: DataError) : TrackedTitlesUiState
}

data class TrackedTitlesScreenState(
    val trackedListState: TrackedTitlesUiState = TrackedTitlesUiState.Idle,
    val searchState: TrackedTitlesUiState = TrackedTitlesUiState.Idle
)