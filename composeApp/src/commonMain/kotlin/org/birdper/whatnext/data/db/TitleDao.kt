package org.birdper.whatnext.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow
import org.birdper.whatnext.data.db.model.EpisodeEntity
import org.birdper.whatnext.data.db.model.TitleEntity
import org.birdper.whatnext.data.db.model.TitleWithNextEpisode

@Dao
interface TitleDao {
    @Query("""
    SELECT t.*, e.*
    FROM titles AS t
    LEFT JOIN episodes AS e ON e.id = (
        SELECT id FROM episodes 
        WHERE titleKpId = t.kpId 
            AND releaseTimestamp >= :todayTimestamp
        ORDER BY releaseTimestamp ASC 
        LIMIT 1
    )
    ORDER BY
        (e.releaseTimestamp IS NULL),
        e.releaseTimestamp ASC
""")
    fun getTitlesWithNextEpisodeFlow(todayTimestamp: Long): Flow<List<TitleWithNextEpisode>>

    @Query("SELECT kpId FROM titles")
    fun observeTrackedTitleIds(): Flow<List<Int>>

    @Transaction
    suspend fun insertTitleWithEpisodes(title: TitleEntity, episodes: List<EpisodeEntity>) {
        upsertTitle(title)
        upsertEpisodes(episodes)
    }

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTitle(title: TitleEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertEpisodes(episodes: List<EpisodeEntity>)

    @Delete
    suspend fun deleteTitle(title: TitleEntity)
}