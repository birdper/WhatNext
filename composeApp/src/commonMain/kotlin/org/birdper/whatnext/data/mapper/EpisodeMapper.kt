package org.birdper.whatnext.data.mapper

import org.birdper.whatnext.data.db.model.EpisodeEntity
import org.birdper.whatnext.data.remote.dto.EpisodeDto
import org.birdper.whatnext.data.remote.util.parseDateStringToInstant
import org.birdper.whatnext.domain.model.EpisodeInfo
import kotlin.time.Instant

fun EpisodeDto.toEpisodeEntity(kpId: Int): EpisodeEntity =
    EpisodeEntity(
        titleKpId = kpId,
        seasonNumber = seasonNumber,
        episodeNumber = episodeNumber,
        nameRu = nameRu ?: "Нет названия",
        releaseTimestamp = parseDateStringToInstant(releaseDate)?.toEpochMilliseconds(),
    )

fun EpisodeEntity.toEpisodeInfo(): EpisodeInfo =
    EpisodeInfo(
        id = id,
        seasonNumber = seasonNumber,
        episodeNumber = episodeNumber,
        episodeTitle = nameRu,
        airDate = releaseTimestamp?.let { Instant.fromEpochMilliseconds(it) },
    )