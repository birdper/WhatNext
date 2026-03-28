package org.birdper.whatnext.data.db.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "titles",
)
data class TitleEntity(
    @PrimaryKey val kpId: Int,
    val name: String,
    val releaseYear: Int?,
    val previewPosterUrl: String?,
    val countries: List<String>?,
)