package com.xpay.app.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class WalletActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wallet)
        val userId = intent.getStringExtra("userId") ?: "demo_user"
        val tv = findViewById<TextView>(R.id.tvWelcome)
        tv.text = "Welcome, $userId"

        findViewById<Button>(R.id.btnSend).setOnClickListener {
            val i = Intent(this, SendActivity::class.java)
            i.putExtra("userId", userId)
            startActivity(i)
        }
        findViewById<Button>(R.id.btnReceive).setOnClickListener {
            val i = Intent(this, ReceiveActivity::class.java)
            i.putExtra("userId", userId)
            startActivity(i)
        }
        findViewById<Button>(R.id.btnHistory).setOnClickListener {
            startActivity(Intent(this, TransactionHistoryActivity::class.java))
        }
        findViewById<Button>(R.id.btnMerchant).setOnClickListener {
            startActivity(Intent(this, MerchantDashboardActivity::class.java))
        }
    }
}
