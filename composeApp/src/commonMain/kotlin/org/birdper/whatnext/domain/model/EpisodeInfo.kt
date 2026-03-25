package org.birdper.whatnext.domain.model

import kotlinx.datetime.LocalDate
import kotlin.time.Instant

data class EpisodeInfo(
    val id: Long,
    val season: Int,
    val number: Int,
    val title: String,
    val airDate: Instant?,
//    val isReleased: Boolean // airDate <= Today
)