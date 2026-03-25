package org.birdper.whatnext.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.birdper.whatnext.data.remote.util.NullAsStringSerializer

@Serializable
class SearchByKeywordResponse(
    @SerialName("films")
    val films: List<SearchItemDto> = listOf(),
    @SerialName("keyword")
    val keyword: String = "",
    @SerialName("pagesCount")
    val pagesCount: Int = 0,
    @SerialName("searchFilmsCountResult")
    val searchFilmsCountResult: Int = 0
)

@Serializable
class SearchItemDto(
    @SerialName("filmId")
    val filmId: Int = 0,
    @SerialName("nameRu")
    val nameRu: String? = null,
    @SerialName("nameEn")
    val nameEn: String? = null,
//    @SerialName("type")
//    val type: MediaTypeDto? = null,
    @SerialName("year")
    @Serializable(with = NullAsStringSerializer::class)
    val year: String? = null,
    @SerialName("description")
    val description: String? = null,
    @SerialName("rating")
    val rating: String? = null,
    @SerialName("ratingVoteCount")
    val ratingVoteCount: Int? = null,
    @SerialName("posterUrl")
    val posterUrl: String? = null,
    @SerialName("posterUrlPreview")
    val posterUrlPreview: String? = null,
    @SerialName("countries")
    val countries: List<CountryDto>?,
    @SerialName("genres")
    val genres: List<GenreDto>?,
)