package org.birdper.whatnext.data.db.mapper

import org.birdper.whatnext.data.db.model.TitleEntity
import org.birdper.whatnext.domain.model.Title

fun Title.toEntity(): TitleEntity =
    TitleEntity(
        id = id,
        name = name,
        previewPosterUrl = previewPosterUrl,
        nextDateEpisode = null,
    )

fun TitleEntity.toDomain(): Title =
    Title(
        id = id,
        name = name,
        previewPosterUrl = previewPosterUrl,
        nextDateEpisode = null,
        releaseYear = null,
        countries = listOf()
    )