package org.birdper.whatnext.data.db.model

import androidx.room.Embedded

class TitleWithNextEpisode(
    @Embedded val title: TitleEntity,
    @Embedded val episode: EpisodeEntity?,
)