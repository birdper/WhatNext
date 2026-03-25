package org.birdper.whatnext.data.remote.mapper

import org.birdper.whatnext.data.remote.model.SearchItemDto
import org.birdper.whatnext.domain.model.Title

internal fun SearchItemDto.toDomain(): Title =
    Title(
        id = filmId,
        name = nameRu ?: nameEn ?: "No name",
        previewPosterUrl = posterUrlPreview,
        nextDateEpisode = null,
        releaseYear = year?.toIntOrNull(),
        countries = countries?.map { it.country } ,
    )