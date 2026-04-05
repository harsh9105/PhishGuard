package com.uri.phishguard.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Stores every phishing/scam scan locally on-device so users can revisit results later.
 */
@Entity(tableName = "scan_history")
data class ScanHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    @ColumnInfo(name = "message_text")
    val messageText: String,

    @ColumnInfo(name = "is_scam")
    val isScam: Boolean,

    @ColumnInfo(name = "reasoning")
    val reasoning: String,

    @ColumnInfo(name = "scanned_at_epoch_millis")
    val scannedAtEpochMillis: Long,
)

