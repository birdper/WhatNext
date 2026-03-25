package org.birdper.whatnext.ui.tracked

import BookmarkRemove
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.birdper.whatnext.data.SampleData
import org.birdper.whatnext.domain.model.Title
import org.birdper.whatnext.ui.icons.WhatNextIcons
import org.birdper.whatnext.ui.search.AppBarWithSearch
import org.birdper.whatnext.ui.tracked.model.TrackedTitlesUiState
import kotlin.time.Instant

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackedTitlesScreen(
    component: TrackedTitlesComponent,
    modifier: Modifier = Modifier,
) {
    val uiState by component.state.collectAsState()

    TrackedTitlesContent(
        uiState = uiState.trackedListState,
        topBar = { AppBarWithSearch(component) },
        modifier = modifier,
        onRemoveClick = { component.onRemoveFromTracked(it) }
    )
}

@Composable
private fun TrackedTitlesContent(
    uiState: TrackedTitlesUiState,
    topBar: @Composable () -> Unit,
    onRemoveClick: (Title) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        topBar = topBar,
        modifier = modifier,
    ) { contentPadding ->
        when (uiState) {
            is TrackedTitlesUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .padding(top = contentPadding.calculateTopPadding())
                        .fillMaxSize(),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    CircularProgressIndicator()
                }
            }

            TrackedTitlesUiState.Idle -> {
                Box(
                    modifier = Modifier
                        .padding(contentPadding)
                        .fillMaxSize(),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    Text("Добавьте сериалы в трекинг")
                }
            }

            is TrackedTitlesUiState.Data -> {
                TitleList(
                    titles = uiState.titles,
                    contentPadding = contentPadding,
                    onRemoveClick = { onRemoveClick(it) },
                )
            }

            is TrackedTitlesUiState.Error -> {
                Box(
                    modifier = Modifier
                        .padding(top = contentPadding.calculateTopPadding())
                        .fillMaxSize(),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    Text("Ой, ошибка")
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TitleList(
//    titles: Map<Instant?, List<Title>>,
    titles: List<Title>,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    onRemoveClick: (Title) -> Unit,
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = contentPadding,
    ) {
        items(titles) {
            TitleCard(
                title = it,
                onRemoveClick = { onRemoveClick(it) },
            )
        }

/*
        // Grouped by date
        titles.forEach { (date, titles) ->
            stickyHeader {
                DateCard(date)
            }
            items(items = titles) { title ->
                TitleCard(title)
            }
            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
*/
    }
}

@Composable
fun DateCard(date: Instant?) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
    ) {
        val dateText = if (date != null) {
            val localDate = date.toLocalDateTime(TimeZone.UTC)

            "${localDate.day} ${localDate.month.name.lowercase()}"
        } else {
            "Без даты"
        }

        Text(
            text = dateText,
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}

@Composable
fun TitleCard(
    title: Title,
    onRemoveClick: () -> Unit,
) {
    OutlinedCard {
        Row(
            modifier = Modifier
                .padding(16.dp)
        ) {
            AsyncImage(
                modifier = Modifier
                    .width(100.dp)
                    .clip(RoundedCornerShape(8.dp)),
                model = title.previewPosterUrl,
                contentDescription = null
            )
            Spacer(Modifier.width(8.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(text = title.name)
                Spacer(Modifier.height(8.dp))
                Text(text = "N Сезон, M Серия")
            }
            IconButton(onClick = onRemoveClick) {
                Icon(
                    imageVector = WhatNextIcons.Filled.BookmarkRemove,
                    contentDescription = "Remove from tracked"
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TrackedTitlesScreenPreview() {
    val sampleTitles = SampleData.titlesForPreview.map {
        Title(
            id = it.id,
            name = it.name,
            previewPosterUrl = null,
            nextDateEpisode = it.nextDateEpisode,
            releaseYear = 2000,
            countries = listOf("Japan")
        )
    }
    MaterialTheme {
        TrackedTitlesContent(
            uiState = TrackedTitlesUiState.Data(sampleTitles),
            topBar = {},
            onRemoveClick = {},
        )
    }
}