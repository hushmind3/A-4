package defpackage

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import java.io.File
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

/** Original v8.java and v8.smali d: separate device/account/no-backup stores. */
@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
class v8(@JvmField val a: File, noBackup: File) {
    companion object {
        @JvmField val g = listOf("push.device_id", "location.pending")
        @JvmField val h = (g + "location.collection_token").toSet()
    }

    @JvmField val b = CoroutineScope(SupervisorJob() + Dispatchers.IO.limitedParallelism(1))
    @JvmField val c = LinkedHashMap<String, t8>()
    @JvmField val d = c(a, "device.preferences")
    @JvmField val e = c(noBackup, "device.no_backup")

    fun a(userId: String): t8 = c(a, "account." + userId)
    fun b(key: String): t8 = if (key in h) e else d
    fun c(directory: File, name: String): t8 = synchronized(c) {
        c.getOrPut(name) {
            val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
            val store = PreferenceDataStoreFactory.create(scope = scope) {
                File(File(directory, "datastore"), name + ".preferences_pb")
            }
            t8(this, store)
        }
    }

    /** v8.smali :cond_f–:cond_12: migrate missing values only for a matching or absent destination device ID. */
    suspend fun d(eligible: () -> Boolean) {
        d.c()
        e.c()
        val oldKeys = h.filter { d.d(it) != null }
        if (oldKeys.isEmpty()) return
        val values = g.filter { e.d(it) == null }.mapNotNull { key ->
            d.d(key)?.let { key to it }
        }.toMap()
        val oldId = d.d("push.device_id")
        val newId = e.d("push.device_id")
        if (values.isNotEmpty() && oldId != null && (newId == null || newId == oldId) && eligible()) {
            e.a(values)
        }
        d.a(oldKeys.associateWith { null })
    }

    // Original synthetic ri9(this, 4) member f remains a caller-mapping task.
}
