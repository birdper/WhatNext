package org.birdper.whatnext.data.db.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "titles",
)
data class TitleEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val previewPosterUrl: String?,
    val nextDateEpisode: Long?,
)