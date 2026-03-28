package org.birdper.whatnext.data.db.converter

import androidx.room.TypeConverter
import kotlinx.serialization.json.Json

class StringListConverter {
    @TypeConverter
    fun fromString(value: String?): List<String>? =
        value?.let {
            try {
                Json.decodeFromString<List<String>>(it)
            } catch (e: Exception) {
                null
            }
        }

    @TypeConverter
    fun fromList(list: List<String>?): String? =
        list?.let { Json.encodeToString(it) }
}