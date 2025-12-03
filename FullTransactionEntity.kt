package com.xpay.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class FullTransactionEntity(
    @PrimaryKey val tokenId: String,
    val transactionId: String?,
    val payerId: String,
    val receiverId: String,
    val amountPaise: Long,
    val currency: String,
    val method: String, // NFC, QR, ONLINE, OFFLINE
    val note: String?,
    val timestamp: Long,
    val syncStatus: String, // PENDING, SYNCED, FAILED
    val signature: String?,
    val deviceId: String?,
    val merchantId: String?
)
