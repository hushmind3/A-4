package defpackage

import java.util.WeakHashMap

// Source: src/sources/defpackage/nb.java — per-Activity persisted record ID.
abstract class nb {
    companion object {
        @JvmField val a: WeakHashMap<wz2, String> = WeakHashMap()

        @JvmStatic fun a(activity: wz2): String {
            a[activity]?.let { return it }
            val registry = activity.savedStateRegistry
            val saved = registry.consumeRestoredStateForKey("pickle.activity_record_id")
            val id = saved?.getString("pickle.activity_record_id") ?: java.util.UUID.randomUUID().toString()
            registry.registerSavedStateProvider("pickle.activity_record_id") {
                android.os.Bundle().apply { putString("pickle.activity_record_id", id) }
            }
            a[activity] = id
            return id
        }
    }
}
