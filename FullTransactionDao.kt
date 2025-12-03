package com.xpay.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface FullTransactionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(tx: FullTransactionEntity)

    @Query("SELECT * FROM transactions ORDER BY timestamp DESC")
    suspend fun all(): List<FullTransactionEntity>

    @Query("SELECT * FROM transactions WHERE syncStatus = :status ORDER BY timestamp DESC")
    suspend fun bySyncStatus(status: String): List<FullTransactionEntity>

    @Query("SELECT COUNT(*) FROM transactions WHERE syncStatus = :status")
    suspend fun countByStatus(status: String): Int

    @Query("UPDATE transactions SET syncStatus = :newStatus WHERE tokenId = :id")
    suspend fun updateStatus(id: String, newStatus: String)
}
