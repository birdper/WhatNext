package org.birdper.whatnext.data.db.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "episodes",
    foreignKeys = [
        ForeignKey(
            entity = TitleEntity::class,
            parentColumns = ["kpId"],
            childColumns = ["titleKpId"],
            onDelete = ForeignKey.CASCADE,
        )
    ],
    indices = [
        Index(value =["titleKpId", "seasonNumber", "episodeNumber"], unique = true),
        Index(value = ["titleKpId", "releaseTimestamp"]),
        Index(value = ["releaseTimestamp"]),
    ]
)
class EpisodeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val titleKpId: Int,
    val seasonNumber: Int,
    val episodeNumber: Int,
    val nameRu: String,
    val releaseTimestamp: Long?,
)