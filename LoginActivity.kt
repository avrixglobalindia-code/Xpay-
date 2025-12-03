package com.xpay.app.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val edt = findViewById<EditText>(R.id.editUserId)
        val btn = findViewById<Button>(R.id.btnLogin)
        btn.setOnClickListener {
            val user = edt.text.toString().ifBlank { "demo_user" }
            val i = Intent(this, WalletActivity::class.java)
            i.putExtra("userId", user)
            startActivity(i)
            finish()
        }
    }
}
