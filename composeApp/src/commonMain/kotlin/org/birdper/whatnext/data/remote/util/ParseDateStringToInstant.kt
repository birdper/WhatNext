package org.birdper.whatnext.data.remote.util

import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlin.time.Instant

fun parseDateStringToInstant(dateString: String?): Instant? {
    if (dateString == null) return null

    return try {
        val localDate = LocalDate.parse(dateString)
        localDate.atStartOfDayIn(TimeZone.UTC)
    } catch (e: Exception) {
//        TODO add log
//        Log.e(e, "Could not parse date: $dateString")
        null
    }
}