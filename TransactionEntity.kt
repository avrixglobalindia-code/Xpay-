package com.xpay.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey val tokenId: String,
    val amount: Long,
    val fromUser: String,
    val toUser: String,
    val timestamp: Long,
    val status: String,
    val rawJson: String
)
