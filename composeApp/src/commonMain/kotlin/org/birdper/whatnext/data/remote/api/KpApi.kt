package org.birdper.whatnext.data.remote.api

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import org.birdper.whatnext.data.remote.model.SearchByKeywordResponse
import org.birdper.whatnext.data.remote.model.SeasonResponse

class KpApi(
    private val httpClient: HttpClient,
) {

    suspend fun searchTitleByKeyword(
        keyword: String,
        page: Int,
    ): SearchByKeywordResponse =
        withContext(Dispatchers.IO) {
            httpClient.get("/api/v2.1/films/search-by-keyword") {
                url {
                    parameters.append("keyword", keyword)
                    parameters.append("page", page.toString())
                }
            }.body()
        }

    suspend fun getSeasons(kpId: Int): SeasonResponse =
        withContext(Dispatchers.IO) {
            httpClient.get("/api/v2.2/films/$kpId/seasons").body()
        }
}