package org.birdper.whatnext.domain.model

import kotlin.time.Instant

data class Title(
    val id: Int,
    val name: String,
    val previewPosterUrl: String?,
//    val posterUrl: String,
//    val description: String,
//    val nextEpisode: EpisodeInfo?,
    // for main
    val nextDateEpisode: Instant?,

//    for search
    val releaseYear: Int?,
    val countries: List<String>?,
)

