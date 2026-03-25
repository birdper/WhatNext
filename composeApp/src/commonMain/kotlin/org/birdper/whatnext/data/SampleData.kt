package org.birdper.whatnext.data

import org.birdper.whatnext.data.db.HardcodedTitle
import kotlin.time.Clock
import kotlin.time.Duration.Companion.days
import kotlin.time.Instant

object SampleData {
    private val now: Instant = Clock.System.now()

    val titlesForPreview = listOf(
        HardcodedTitle(id = 5, name = "Моя геройская академия", nextDateEpisode = now + 7.days),

        HardcodedTitle(id = 1, name = "Ван-Пис", nextDateEpisode = now),
        HardcodedTitle(id = 2, name = "Невероятные приключения ДжоДжо", nextDateEpisode = now),

        HardcodedTitle(id = 3, name = "Атака Титанов", nextDateEpisode = now + 3.days),
        HardcodedTitle(id = 4, name = "Клинок, рассекающий демонов", nextDateEpisode = now + 3.days),

        HardcodedTitle(id = 6, name = "Берсерк"),
        HardcodedTitle(id = 7, name = "Моя геройская академия 7", nextDateEpisode = now + 7.days),

        HardcodedTitle(id = 8, name = "Ван-Пис 8", nextDateEpisode = now),
        HardcodedTitle(id = 9, name = "Невероятные приключения ДжоДжо 9", nextDateEpisode = now),

        HardcodedTitle(id = 10, name = "Атака Титанов 10", nextDateEpisode = now + 3.days),
        HardcodedTitle(id = 11, name = "Клинок, рассекающий демонов 11", nextDateEpisode = now + 3.days),

        HardcodedTitle(id = 12, name = "Берсерк 12")
    )
}