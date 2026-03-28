package org.birdper.whatnext.data

import io.ktor.client.plugins.ResponseException
import io.ktor.utils.io.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.toLocalDateTime
import kotlinx.io.IOException
import org.birdper.whatnext.data.db.TitleDao
import org.birdper.whatnext.data.mapper.toEpisodeEntity
import org.birdper.whatnext.data.mapper.toTitleDomain
import org.birdper.whatnext.data.mapper.toTitleEntity
import org.birdper.whatnext.data.mapper.toTrackedTitleDomain
import org.birdper.whatnext.data.remote.api.KpApi
import org.birdper.whatnext.domain.model.DataError
import org.birdper.whatnext.domain.model.Result
import org.birdper.whatnext.domain.model.Title
import org.birdper.whatnext.domain.model.TrackedTitle
import org.birdper.whatnext.domain.repository.TitleRepository
import kotlin.time.Clock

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
            Result.Success(response.films.map { it.toTitleDomain() })
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            Result.Error(mapApiErrorToDomain(e))
        }

    override fun getTrackedTitles(): Flow<List<TrackedTitle>> {
        return dao.getTitlesWithNextEpisodeFlow(getTodayTimestamp())
            .map { titles ->
                titles.map { it.toTrackedTitleDomain() }
            }
    }

    override fun getTrackedTitleIds(): Flow<Set<Int>> =
        dao.observeTrackedTitleIds().map { it.toSet() }

    override suspend fun saveToTracked(title: Title) {
//        TODO Add handle errors
        val response = api.getSeasons(title.kpId)

        val episodes = response.seasons
            .takeLast(1)
            .flatMap { season ->
                season.episodes.map { it.toEpisodeEntity(title.kpId) }
            }
        dao.insertTitleWithEpisodes(title.toTitleEntity(), episodes)
    }

    override suspend fun removeFromTracked(title: Title) {
        dao.deleteTitle(title.toTitleEntity())
    }
}


private fun getTodayTimestamp(): Long {
    val timeZone = TimeZone.currentSystemDefault()
    return Clock.System.now()
        .toLocalDateTime(timeZone)
        .date
        .atStartOfDayIn(timeZone)
        .toEpochMilliseconds()
}


private fun mapApiErrorToDomain(exception: Throwable): DataError {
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