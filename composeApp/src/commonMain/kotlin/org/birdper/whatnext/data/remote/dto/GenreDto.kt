package org.birdper.whatnext.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class GenreDto(
    @SerialName("genre")
    val genre: String = ""
)