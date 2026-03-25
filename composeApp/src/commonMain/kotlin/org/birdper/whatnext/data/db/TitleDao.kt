package org.birdper.whatnext.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import org.birdper.whatnext.data.db.model.TitleEntity

@Dao
interface TitleDao {
    @Insert
    suspend fun insert(title: TitleEntity)

    @Query("SELECT * FROM titles")
    fun getAllAsFlow(): Flow<List<TitleEntity>>

    @Query("DELETE FROM titles WHERE id = :id")
    suspend fun deleteById(id: Int)
}