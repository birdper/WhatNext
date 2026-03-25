package org.birdper.whatnext.data.db

import kotlin.time.Instant

data class HardcodedTitle(
    val id: Int,
    val name: String,
    val nextDateEpisode: Instant? = null,
)