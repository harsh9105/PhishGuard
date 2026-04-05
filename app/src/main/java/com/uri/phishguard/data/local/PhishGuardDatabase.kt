package com.uri.phishguard.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Single Room database instance for the app.
 *
 * We keep it as a lazy singleton to avoid recreating the DB across screens.
 */
@Database(
    entities = [ScanHistoryEntity::class],
    version = 1,
    exportSchema = false
)
abstract class PhishGuardDatabase : RoomDatabase() {

    abstract fun scanHistoryDao(): ScanHistoryDao

    companion object {
        @Volatile
        private var INSTANCE: PhishGuardDatabase? = null

        fun getInstance(context: Context): PhishGuardDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PhishGuardDatabase::class.java,
                    "phishguard.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}

