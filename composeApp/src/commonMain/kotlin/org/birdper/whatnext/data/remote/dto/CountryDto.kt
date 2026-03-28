package org.birdper.whatnext.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class CountryDto(
    @SerialName("country")
    val country: String = "",
)