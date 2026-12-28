package com.ssriteshdev.rbuds.ui

import android.content.Context
import org.json.JSONObject

/**
 * Counts active installs: at most once a day the app tells the report Worker its platform, its version and its random install ID
 * (see docs/PRIVACY.md). A failed send is tried again on the next start.
 */
object UsagePing {
    private const val KEY_ID = "appId"

    /**
     * The install ID: a random UUID made on the first start and kept in the app's settings. It ties to no device, account
     * or address, and it goes away with the app's data. Sent with the daily ping and with a problem report.
     */
    fun appId(c: Context): String {
        val prefs = c.getSharedPreferences(ThemeRes.PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_ID, null) ?: java.util.UUID.randomUUID().toString().also { prefs.edit().putString(KEY_ID, it).apply() }
    }

    /** Forgets the install ID: the next ping or report makes a new one. */
    fun resetId(c: Context) {
        c.getSharedPreferences(ThemeRes.PREFS_NAME, Context.MODE_PRIVATE).edit().remove(KEY_ID).apply()
    }

    private const val KEY_DAY = "usagePingDay"
    private const val KEY_REPLY = "pendingReply"
    private const val KEY_REPLY_ID = "pendingReplyId"

    /** The developer's reply that the last ping brought, taken once; null when there is none. */
    fun takeReply(c: Context): String? {
        val prefs = c.getSharedPreferences(ThemeRes.PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_REPLY, null)?.also { prefs.edit().remove(KEY_REPLY).apply() }
    }

    /** The body of one ping. `ack` is the id of the last reply the app stored; 0 when it stored none. */
    internal fun pingBody(version: String, id: String, ack: Long): String =
        JSONObject().put("platform", "Android").put("version", version).put("id", id).put("ack", ack).toString()

    /** True when the app must store the reply in the answer. It keeps one reply until the user sees it. */
    internal fun shouldStoreReply(text: String, replyId: Long, storedReplyId: Long, waiting: Boolean): Boolean =
        text.isNotBlank() && replyId > 0 && replyId != storedReplyId && !waiting

    /** Settings and the setup guide: the daily count is on unless the user turns it off. */
    const val KEY_ENABLED = "usagePingEnabled"

    fun send(c: Context) = Unit
}
