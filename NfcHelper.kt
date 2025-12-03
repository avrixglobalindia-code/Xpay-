package com.xpay.app.nfc

import android.content.Intent
import android.nfc.NdefMessage
import android.nfc.NdefRecord
import android.nfc.NfcAdapter

object NfcHelper {
    private const val MIME = "application/x-xpay-token"

    fun buildNdefMessage(tokenJson: String): NdefMessage {
        val rec = NdefRecord.createMime(MIME, tokenJson.toByteArray(Charsets.UTF_8))
        return NdefMessage(arrayOf(rec))
    }

    fun parseNdefIntent(intent: Intent?): String? {
        if (intent == null) return null
        val action = intent.action
        if (action != NfcAdapter.ACTION_NDEF_DISCOVERED) return null
        val raw = intent.getParcelableArrayExtra(NfcAdapter.EXTRA_NDEF_MESSAGES) ?: return null
        val msgs = raw.map { it as NdefMessage }
        if (msgs.isEmpty()) return null
        val payload = msgs[0].records[0].payload
        return String(payload, Charsets.UTF_8)
    }
}
