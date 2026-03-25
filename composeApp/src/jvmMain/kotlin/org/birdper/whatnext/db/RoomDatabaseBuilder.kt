package org.birdper.whatnext.db

import androidx.room.Room
import androidx.room.RoomDatabase
import org.birdper.whatnext.di.AppDatabase
import java.io.File

/**
 * Note: System.getProperty("java.io.tmpdir") points to the temporary folder on the system,
 * which might be cleaned upon reboot.
 * For example, on macOS, you can instead use the ~/Library/Application Support/[your-app] folder.
 */
fun getDatabaseBuilder(): RoomDatabase.Builder<AppDatabase> {
    val dbFile = File(System.getProperty("java.io.tmpdir"), "my_room.db")
    return Room.databaseBuilder<AppDatabase>(
        name = dbFile.absolutePath,
    )
}