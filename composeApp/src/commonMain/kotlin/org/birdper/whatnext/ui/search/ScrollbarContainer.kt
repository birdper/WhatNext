package org.birdper.whatnext.ui.search

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable

/**
 * Vertical scrollbar for desktop
 */
@Composable
expect fun ScrollbarContainer(
    lazyListState: LazyListState,
    content: @Composable () -> Unit,
)