package org.birdper.whatnext.domain.model

data class Title(
    val kpId: Int,
    val name: String,
    val releaseYear: Int?,
    val previewPosterUrl: String?,
    val countries: List<String>?,
    //  val posterUrl: String,
    //  val description: String,
)


data class TrackedTitle(
    val title: Title,
    val nextEpisodeInfo: EpisodeInfo?,
)


data class SearchTitle(
    val title: Title,
    val isTracked: Boolean,
)