package defpackage

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

/** Original t8.java: string cache backed by the official Preferences DataStore. */
class t8(@JvmField val d: v8, @JvmField val a: DataStore<Preferences>) {
    companion object {
        @JvmStatic fun e(preferences: Preferences): LinkedHashMap<String, String> =
            LinkedHashMap<String, String>().apply {
                for ((key, value) in preferences.asMap()) {
                    if (value is String) put(key.name, value)
                }
            }
    }

    @JvmField val b = Any()
    @JvmField var c: LinkedHashMap<String, String>? = null

    suspend fun a(changes: Map<String, String?>) {
        synchronized(b) { applyChanges(b(), changes) }
        persist(changes)
    }

    fun b(): MutableMap<String, String> =
        c ?: e(runBlocking { a.data.first() }).also { c = it }

    suspend fun c() {
        if (synchronized(b) { c != null }) return
        val preferences = a.data.first()
        synchronized(b) {
            if (c == null) c = e(preferences)
        }
    }

    fun d(key: String): String? = synchronized(b) { b()[key] }

    fun f(key: String, value: String?) {
        val changes = mapOf(key to value)
        synchronized(b) { applyChanges(b(), changes) }
        d.b.launch { persist(changes) }
    }

    private fun applyChanges(target: MutableMap<String, String>, changes: Map<String, String?>) {
        for ((key, value) in changes) {
            if (value == null) target.remove(key) else target[key] = value
        }
    }

    private suspend fun persist(changes: Map<String, String?>) {
        a.edit { preferences ->
            for ((key, value) in changes) {
                val preference = stringPreferencesKey(key)
                if (value == null) preferences.remove(preference) else preferences[preference] = value
            }
        }
    }
}
