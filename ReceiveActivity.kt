package com.xpay.app.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import com.xpay.app.nfc.NfcHelper
import com.xpay.app.repo.TransactionRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONObject

class ReceiveActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_receive)
        val tv = findViewById<TextView>(R.id.tvReceived)
        tv.text = "Waiting for NFC token..."
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        val payload = NfcHelper.parseNdefIntent(intent)
        val tv = findViewById<TextView>(R.id.tvReceived)
        if (payload != null) {
            tv.text = "Received token:\n$payload"
            // parse JSON and save to DB as pending receive
            try {
                val obj = JSONObject(payload)
                val from = obj.optString("fromUserId", obj.optString("from", "unknown"))
                val to = obj.optString("toUserId", obj.optString("to", "unknown"))
                val amount = obj.optLong("amount", obj.optLong("amt", 0L))
                val repo = TransactionRepository.create(this)
                CoroutineScope(Dispatchers.IO).launch {
                    repo.createPendingTransaction(from, to, amount, "NFC_RECEIVE", note = "Received via NFC")
                }
            } catch (e: Exception) {
                // ignore parse errors
            }
        } else {
            tv.text = "No valid token found"
        }
    }
}
