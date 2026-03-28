package org.birdper.whatnext.ui.tracked.model

import org.birdper.whatnext.domain.model.DataError
import org.birdper.whatnext.domain.model.TrackedTitle

sealed interface TrackedTitlesUiState {
    object Idle : TrackedTitlesUiState
    object Loading : TrackedTitlesUiState
    data class Data(val titles: List<TrackedTitle>) : TrackedTitlesUiState
    data class Error(val error: DataError) : TrackedTitlesUiState
}

sealed interface SearchUiState<out T> {
    object Idle : SearchUiState<Nothing>
    object Loading : SearchUiState<Nothing>
    data class Data<T>(val titles: List<T>) : SearchUiState<T>
    data class Error(val error: DataError) : SearchUiState<Nothing>
}