package org.birdper.whatnext.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class SeasonResponse(
    @SerialName("total")
    val total: Int,
    @SerialName("items")
    val seasons: List<SeasonDto>,
)

@Serializable
class SeasonDto(
    val number: Int,
    val episodes: List<EpisodeDto>,
)

@Serializable
class EpisodeDto(
    val seasonNumber: Int,
    val episodeNumber: Int,
    val nameRu: String?,
    val nameEn: String?,
    val synopsis: String?,
    val releaseDate: String?,
)

