package org.birdper.whatnext.ui.search

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable

@Composable
actual fun ScrollbarContainer(
    lazyListState: LazyListState,
    content: @Composable () -> Unit,
) {
    content()
}