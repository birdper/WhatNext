package org.birdper.whatnext.ui.search

import BookmarkAdded
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.material3.AppBarWithSearch
import androidx.compose.material3.AppBarWithSearchColors
import androidx.compose.material3.ExpandedFullScreenSearchBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.SearchBarState
import androidx.compose.material3.SearchBarValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastJoinToString
import coil3.compose.AsyncImage
import kotlinx.coroutines.launch
import org.birdper.whatnext.domain.model.Title
import org.birdper.whatnext.ui.icons.ArrowBackIosStyle
import org.birdper.whatnext.ui.icons.Close
import org.birdper.whatnext.ui.icons.Search
import org.birdper.whatnext.ui.icons.WhatNextIcons
import org.birdper.whatnext.ui.icons.filled.BookmarkAdd
import org.birdper.whatnext.ui.tracked.TrackedTitlesComponent
import org.birdper.whatnext.ui.tracked.model.SearchUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBarWithSearch(
    component: TrackedTitlesComponent,
    modifier: Modifier = Modifier,
) {
    val uiState by component.searchState.collectAsState()

    val searchBarState = rememberSearchBarState()
    val scrollBehavior = SearchBarDefaults.enterAlwaysSearchBarScrollBehavior()
    val appBarWithSearchColors = SearchBarDefaults.appBarWithSearchColors()

    val inputField = @Composable {
        SearchInputField(
            component.searchFieldState,
            searchBarState,
            appBarWithSearchColors
        )
    }
    AppBarWithSearch(
        scrollBehavior = scrollBehavior,
        state = searchBarState,
        colors = appBarWithSearchColors,
        inputField = inputField,
    )

    ExpandedFullScreenSearchBar(
        state = searchBarState,
        inputField = inputField,
        colors = SearchBarDefaults.colors(dividerColor = Color.Unspecified),
    ) {
        when (val state = uiState) {
            is SearchUiState.Data -> {
                if (state.titles.isEmpty()) {
                    Text("Ничего не найдено")
                } else {
                    val lazyListState = rememberLazyListState()
                    ScrollbarContainer(lazyListState) {
                        LazyColumn(
                            state = lazyListState,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            item {
                                Text("Результаты поиска")
                                Spacer(modifier = Modifier.height(8.dp))
                            }
                            items(state.titles) { searchTitle ->
                                SearchCard(
                                    title = searchTitle.title,
                                    isTracked = searchTitle.isTracked,
                                    onAddToTracked = { component.onSaveToTracked(searchTitle.title) }
                                )
                            }
                        }
                    }
                }
            }

            SearchUiState.Idle -> {}

            is SearchUiState.Error -> Text("Error")

            SearchUiState.Loading -> Text("Loading")
        }
    }

}

@Composable
fun SearchCard(
    title: Title,
    isTracked: Boolean,
    onAddToTracked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedCard(
        modifier = modifier
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp)
        ) {
            AsyncImage(
                modifier = Modifier
                    .width(100.dp)
                    .clip(RoundedCornerShape(8.dp)),
                model = title.previewPosterUrl,
                contentDescription = null
            )
            Spacer(Modifier.width(16.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title.name,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(8.dp))
                Text(text = title.releaseYear.toString())
                Spacer(Modifier.height(4.dp))
                Text(
                    text = title.countries
                        ?.take(2)
                        ?.fastJoinToString()
                        ?: ""
                )
            }
            if (isTracked) {
                Icon(
                    imageVector = WhatNextIcons.Filled.BookmarkAdded,
                    contentDescription = "Title added to tracked"
                )

            } else {
                IconButton(onClick = onAddToTracked) {
                    Icon(
                        imageVector = WhatNextIcons.Filled.BookmarkAdd,
                        contentDescription = "Add to tracked"
                    )
                }
            }
        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SearchInputField(
    textFieldState: TextFieldState,
    searchBarState: SearchBarState,
    appBarWithSearchColors: AppBarWithSearchColors,
) {
    val scope = rememberCoroutineScope()
    SearchBarDefaults.InputField(
        textFieldState = textFieldState,
        searchBarState = searchBarState,
        colors = appBarWithSearchColors.searchBarColors.inputFieldColors,
        onSearch = {
            scope.launch { searchBarState.animateToCollapsed() }
        },
        placeholder = {
            Text(modifier = Modifier.clearAndSetSemantics {}, text = "Search")
        },
        leadingIcon = {
            if (searchBarState.currentValue == SearchBarValue.Expanded) {
                IconButton(
                    onClick = { scope.launch { searchBarState.animateToCollapsed() } }
                ) {
                    Icon(
                        imageVector = WhatNextIcons.ArrowBackIosStyle,
                        contentDescription = "Go back"
                    )
                }
            } else {
                Icon(
                    imageVector = WhatNextIcons.Search,
                    contentDescription = null
                )
            }
        },
        trailingIcon = {
            if (textFieldState.text.isNotBlank()) {
                IconButton(
                    onClick = { textFieldState.clearText() }
                ) {
                    Icon(
                        imageVector = WhatNextIcons.Close,
                        contentDescription = "Clear query"
                    )
                }
            }
        },
    )
}

@Preview(showBackground = true)
@Composable
private fun SearchCardPreview() {
    val sampleTitle = Title(
        kpId = 1,
        name = "One Piece",
        previewPosterUrl = null,
        releaseYear = 2000,
        countries = listOf("Japan", "Canada", "USA")

    )
    MaterialTheme {
        SearchCard(
            title = sampleTitle,
            isTracked = false,
            modifier = Modifier.padding(16.dp),
            onAddToTracked = {},
        )
    }
}