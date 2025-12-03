package com.xpay.app.ui

import android.app.Activity
import android.content.Intent
import android.nfc.NdefMessage
import android.nfc.NfcAdapter
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.xpay.app.util.TokenBuilder
import com.xpay.app.nfc.NfcHelper
import com.xpay.app.repo.TransactionRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SendActivity : AppCompatActivity() {
    private var nfcAdapter: NfcAdapter? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_send)
        val userId = intent.getStringExtra("userId") ?: "demo_user"
        val edtTo = findViewById<EditText>(R.id.edtTo)
        val edtAmt = findViewById<EditText>(R.id.edtAmount)
        val btnSend = findViewById<Button>(R.id.btnSendNow)
        val btnNfc = findViewById<Button>(R.id.btnSendNfc)

        val repo = TransactionRepository.create(this)

        btnSend.setOnClickListener {
            val to = edtTo.text.toString().ifBlank { "receiver" }
            val amt = (edtAmt.text.toString().toDoubleOrNull() ?: 0.0)
            val paise = (amt * 100).toLong()
            CoroutineScope(Dispatchers.IO).launch {
                repo.createPendingTransaction(userId, to, paise, "ONLINE", note = "Manual send")
            }
            Toast.makeText(this, "(Demo) Saved transaction locally as PENDING", Toast.LENGTH_SHORT).show()
        }

        btnNfc.setOnClickListener {
            val to = edtTo.text.toString().ifBlank { "receiver" }
            val amt = (edtAmt.text.toString().toDoubleOrNull() ?: 0.0)
            val paise = (amt * 100).toLong()
            // create token and save pending
            CoroutineScope(Dispatchers.IO).launch {
                val entity = repo.createPendingTransaction(userId, to, paise, "NFC", note = "Sent via NFC")
                val token = TokenBuilder.buildToken(entity.payerId, entity.receiverId, entity.amountPaise.toDouble()/100.0)
                // set up NFC push on main thread
                runOnUiThread {
                    nfcAdapter = NfcAdapter.getDefaultAdapter(this@SendActivity)
                    nfcAdapter?.setNdefPushMessage(NfcHelper.buildNdefMessage(token), this@SendActivity)
                    Toast.makeText(this@SendActivity, "Tap another device to send token via NFC", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
