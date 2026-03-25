package org.birdper.whatnext.di

import kotlinx.serialization.json.Json

internal class JsonProvider {
    fun get(): Json = Json {
        isLenient = true
        ignoreUnknownKeys = true
    }
}
