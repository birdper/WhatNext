package org.birdper.whatnext.domain.repository

import kotlinx.coroutines.flow.Flow
import org.birdper.whatnext.domain.model.DataError
import org.birdper.whatnext.domain.model.Result
import org.birdper.whatnext.domain.model.Title

interface TitleRepository {

    suspend fun searchByKeyword(query: String, page: Int = 1): Result<List<Title>, DataError>
    fun getTrackedTitles(): Flow<List<Title>>
    suspend fun saveToTracked(title: Title)
    suspend fun removeFromTracked(id: Int)
}