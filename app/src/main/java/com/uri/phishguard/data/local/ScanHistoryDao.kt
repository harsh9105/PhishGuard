package com.uri.phishguard.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.OnConflictStrategy
import kotlinx.coroutines.flow.Flow

@Dao
interface ScanHistoryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: ScanHistoryEntity): Long

    @Query("SELECT * FROM scan_history ORDER BY scanned_at_epoch_millis DESC")
    suspend fun getAll(): List<ScanHistoryEntity>

    @Query("SELECT * FROM scan_history ORDER BY scanned_at_epoch_millis DESC")
    fun observeAll(): Flow<List<ScanHistoryEntity>>

    @Query("DELETE FROM scan_history")
    suspend fun clearAll()
}

