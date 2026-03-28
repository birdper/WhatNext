package org.birdper.whatnext.data.db

import androidx.room.AutoMigration
import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.DeleteColumn
import androidx.room.RenameColumn
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.AutoMigrationSpec
import org.birdper.whatnext.data.db.converter.StringListConverter
import org.birdper.whatnext.data.db.model.EpisodeEntity
import org.birdper.whatnext.data.db.model.TitleEntity

@Database(
    version = 2,
    entities = [
        TitleEntity::class,
        EpisodeEntity::class
    ],
    autoMigrations = [
        AutoMigration(from = 1, to = 2, spec = AppDatabase.AutoMigrationFrom1To2::class),
    ]
)
@TypeConverters(StringListConverter::class)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun getDao(): TitleDao

    @RenameColumn(tableName = "titles", fromColumnName = "id", toColumnName = "kpId")
    @DeleteColumn(tableName = "titles", columnName = "nextDateEpisode")
    class AutoMigrationFrom1To2 : AutoMigrationSpec
}