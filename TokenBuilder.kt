package com.xpay.app.util

import org.json.JSONObject
import java.util.UUID
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

object TokenBuilder {
    private const val SECRET = "demo_shared_secret"

    fun buildToken(sender: String, receiver: String, amount: Double): String {
        val obj = JSONObject()
        val tokenId = "tok_" + System.currentTimeMillis() + "_" + UUID.randomUUID().toString().take(6)
        obj.put("tokenId", tokenId)
        obj.put("fromUserId", sender)
        obj.put("toUserId", receiver)
        obj.put("amount", (amount * 100).toLong()) // paise
        obj.put("currency", "INR")
        obj.put("timestamp", System.currentTimeMillis())
        obj.put("nonce", UUID.randomUUID().toString())
        obj.put("expiry", System.currentTimeMillis() + 3600_000)
        // canonical
        val canonical = JSONObject(obj.toString()).toString()
        val sig = hmacSha256(SECRET, canonical)
        obj.put("signature", sig)
        return obj.toString()
    }

    private fun hmacSha256(secret: String, data: String): String {
        val mac = Mac.getInstance("HmacSHA256")
        val key = SecretKeySpec(secret.toByteArray(Charsets.UTF_8), "HmacSHA256")
        mac.init(key)
        return mac.doFinal(data.toByteArray(Charsets.UTF_8)).joinToString("") { "%02x".format(it) }
    }
}
