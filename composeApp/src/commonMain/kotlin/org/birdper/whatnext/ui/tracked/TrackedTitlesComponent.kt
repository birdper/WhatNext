package org.birdper.whatnext.ui.tracked

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.essenty.instancekeeper.retainedInstance
import org.birdper.whatnext.domain.model.Title
import org.birdper.whatnext.domain.repository.TitleRepository

class TrackedTitlesComponent(
    private val titlesRepository: TitleRepository,
    componentContext: ComponentContext,
) : ComponentContext by componentContext {

    private val feature = retainedInstance {
        TrackedTitlesFeature(titlesRepository)
    }

    val trackedState = feature.trackedState
    val searchState = feature.searchState
    val searchFieldState = feature.searchFieldState


    fun onSaveToTracked(title: Title) {
        feature.saveToTracked(title)
    }

    fun onRemoveFromTracked(title: Title) {
        feature.removeTitle(title)
    }

//    // TODO перенсти логику сортировки в data/feature
//    private fun sortTitlesByNextDate(titles: List<Title>): Map<Instant?, List<Title>> {
//        return titles.sortedWith(compareBy(nullsLast()) { it.nextDateEpisode })
//            .groupBy { it.nextDateEpisode }
//    }
}