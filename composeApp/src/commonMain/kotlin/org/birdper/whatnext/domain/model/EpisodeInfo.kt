package org.birdper.whatnext.domain.model

import kotlin.time.Instant

data class EpisodeInfo(
    val id: Int,
    val seasonNumber: Int,
    val episodeNumber: Int,
    val episodeTitle: String,
    val airDate: Instant?,
//    val isReleased: Boolean // airDate <= Today
)