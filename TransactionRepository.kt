package com.xpay.app.repo

import android.content.Context
import com.xpay.app.data.AppDatabase
import com.xpay.app.data.FullTransactionEntity
import java.util.UUID

class TransactionRepository(private val db: AppDatabase) {

    fun dao() = db.fullTransactionDao()

    suspend fun createPendingTransaction(
        payerId: String,
        receiverId: String,
        amountPaise: Long,
        method: String,
        note: String? = null,
        deviceId: String? = null,
        merchantId: String? = null,
    ): FullTransactionEntity {
        val tokenId = "tok_" + System.currentTimeMillis() + "_" + UUID.randomUUID().toString().take(6)
        val txId = "txn_" + System.currentTimeMillis()
        val entity = FullTransactionEntity(
            tokenId = tokenId,
            transactionId = txId,
            payerId = payerId,
            receiverId = receiverId,
            amountPaise = amountPaise,
            currency = "INR",
            method = method,
            note = note,
            timestamp = System.currentTimeMillis(),
            syncStatus = "PENDING",
            signature = null,
            deviceId = deviceId,
            merchantId = merchantId
        )
        dao().insert(entity)
        return entity
    }

    suspend fun markSynced(tokenId: String) {
        dao().updateStatus(tokenId, "SYNCED")
    }

    suspend fun pendingList() = dao().bySyncStatus("PENDING")

    companion object {
        fun create(context: Context): TransactionRepository {
            val db = AppDatabase.getInstance(context)
            return TransactionRepository(db)
        }
    }
}
