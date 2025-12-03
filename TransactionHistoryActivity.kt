package com.xpay.app.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.LinearLayout
import android.widget.TextView
import com.xpay.app.repo.TransactionRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TransactionHistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(16,16,16,16) }
        setContentView(layout)
        val repo = TransactionRepository.create(this)
        CoroutineScope(Dispatchers.IO).launch {
            val list = repo.dao().all()
            withContext(Dispatchers.Main) {
                list.forEach { tx ->
                    val tv = TextView(this@TransactionHistoryActivity)
                    tv.text = "[${tx.syncStatus}] ${tx.transactionId} ${tx.payerId}->${tx.receiverId} ₹${tx.amountPaise/100.0}"
                    layout.addView(tv)
                }
            }
        }
    }
}
