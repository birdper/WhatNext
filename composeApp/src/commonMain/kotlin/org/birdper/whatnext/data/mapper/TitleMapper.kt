package org.birdper.whatnext.data.mapper

import org.birdper.whatnext.data.db.model.TitleEntity
import org.birdper.whatnext.data.db.model.TitleWithNextEpisode
import org.birdper.whatnext.data.remote.dto.SearchItemDto
import org.birdper.whatnext.domain.model.Title
import org.birdper.whatnext.domain.model.TrackedTitle

fun Title.toTitleEntity(): TitleEntity =
    TitleEntity(
        kpId = kpId,
        name = name,
        previewPosterUrl = previewPosterUrl,
        releaseYear = releaseYear,
        countries = countries,
    )

fun TitleEntity.toTitleDomain(): Title =
    Title(
        kpId = kpId,
        name = name,
        previewPosterUrl = previewPosterUrl,
        releaseYear = releaseYear,
        countries = countries,
    )

fun SearchItemDto.toTitleDomain(): Title =
    Title(
        kpId = filmId,
        name = nameRu ?: nameEn ?: "No name",
        previewPosterUrl = posterUrlPreview,
        releaseYear = year?.toIntOrNull(),
        countries = countries?.map { it.country } ,
    )

fun TitleWithNextEpisode.toTrackedTitleDomain(): TrackedTitle =
    TrackedTitle(
        title = title.toTitleDomain(),
        nextEpisodeInfo = episode?.toEpisodeInfo(),
    )
