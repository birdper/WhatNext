package org.birdper.whatnext.data

import io.ktor.client.plugins.ResponseException
import io.ktor.utils.io.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.io.IOException
import org.birdper.whatnext.data.db.TitleDao
import org.birdper.whatnext.data.db.mapper.toDomain
import org.birdper.whatnext.data.db.mapper.toEntity
import org.birdper.whatnext.data.remote.api.KpApi
import org.birdper.whatnext.data.remote.mapper.toDomain
import org.birdper.whatnext.domain.model.DataError
import org.birdper.whatnext.domain.model.Result
import org.birdper.whatnext.domain.model.Title
import org.birdper.whatnext.domain.repository.TitleRepository

class TitleRepositoryImpl(
    private val dao: TitleDao,
    private val api: KpApi,
) : TitleRepository {

    override suspend fun searchByKeyword(
        query: String,
        page: Int,
    ): Result<List<Title>, DataError> =
        try {
            val response = api.searchTitleByKeyword(query, page)
            Result.Success(response.films.map { it.toDomain() })
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            Result.Error(mapApiErrorToDomain(e))
        }

    override fun getTrackedTitles(): Flow<List<Title>> =
        dao.getAllAsFlow().map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun saveToTracked(title: Title) {
        dao.insert(title.toEntity())
    }

    override suspend fun removeFromTracked(id: Int) {
        dao.deleteById(id)
    }
}


fun mapApiErrorToDomain(exception: Throwable): DataError {
    // TODO add log
//    Log.e("Network", "API Error: ${exception.message}", exception)
    return when (exception) {
        is ResponseException -> {
            when (exception.response.status.value) {
                402, 429 -> {
                    DataError.TooManyRequests
                }

                401 -> {
                    // Crashlytics.logException(exception)
                    DataError.ServerUnavailable
                }

                else -> {
                    DataError.ServerUnavailable
                }
            }
        }

        is IOException -> DataError.NoNetwork
        else -> DataError.Unknown
    }
}