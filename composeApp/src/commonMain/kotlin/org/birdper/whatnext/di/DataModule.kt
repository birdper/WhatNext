package org.birdper.whatnext.di

import org.birdper.whatnext.composeApp.BuildKonfig
import org.birdper.whatnext.data.TitleRepositoryImpl
import org.birdper.whatnext.data.db.AppDatabase
import org.birdper.whatnext.data.remote.api.KpApi
import org.birdper.whatnext.domain.repository.TitleRepository

class NetworkModule {
    private val json by lazy { JsonProvider().get() }

    private val httpClient by lazy {
        HttpClientProvider(
            baseUrl = BuildKonfig.KP_BASE_URL,
            xApiKey = BuildKonfig.KP_API_KEY,
            json = json,
        ).get()
    }

    val kpApi by lazy { KpApi(httpClient) }
}

class DataModule(
    private val networkModule: NetworkModule,
    private val database: AppDatabase,
) {
    val repository: TitleRepository by lazy {
        TitleRepositoryImpl(
            api = networkModule.kpApi,
            dao = database.getDao(),
        )
    }
}