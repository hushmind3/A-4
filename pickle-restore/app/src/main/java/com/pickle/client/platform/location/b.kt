package com.pickle.client.platform.location

import android.app.Application
import android.os.Looper
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import defpackage.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.format.DateTimeFormatter
import java.time.ZoneOffset
import java.util.ArrayList

// Source: src/sources/com/pickle/client/platform/location/b.java
// PARTIAL: fetch/sync suspend a/b/c/d/j/k await original Smali recovery.
class b(
    @JvmField val a: Application,
    @JvmField val b: ft7,
    @JvmField val c: a,
    @JvmField val d: uy,
    @JvmField val e: jz,
    @JvmField val f: ye3
) {
    companion object {
        @JvmField val v: List<Double> = listOf(1.0, 2.0, 4.0, 8.0, 15.0, 30.0)

        @JvmStatic fun h(fix: s17): h27 {
            val observedAt = DateTimeFormatter.ISO_INSTANT.format(
                fix.e.atOffset(ZoneOffset.UTC).withNano(0)
            )
            return h27(java.util.UUID.randomUUID().toString(), "fix", fix.a, fix.b, fix.c, fix.d, observedAt)
        }
    }

    @JvmField val g: FusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(a)
    @JvmField val h: v0b = MutableStateFlow<Any?>(
        e.a.d.b("location.enabled").d("location.enabled") == "1"
    )
    @JvmField val i: i59 = h.asStateFlow()
    @JvmField var j: s17? = null
    @JvmField var k: Boolean = false
    @JvmField var l: Boolean = false
    @JvmField var m: Boolean = true
    @JvmField var n: s17? = null
    @JvmField var o: Long? = null
    @JvmField val p: ArrayList<h27> = restorePending()
    @JvmField var q: wza? = null
    @JvmField var r: Boolean = false
    @JvmField var s: wza? = null
    @JvmField var t: Boolean = false
    @JvmField val u: y17 = y17(this)

    private fun restorePending(): ArrayList<h27> {
        val saved = e.a.d.b("location.pending").d("location.pending") ?: return arrayListOf()
        val items = q96.b(saved)?.b() ?: return arrayListOf()
        val out = ArrayList<h27>()
        for (json in items) {
            val id = json.h("observation_id")?.e() ?: continue
            val kind = json.h("kind")?.e() ?: continue
            val latitude = json.h("latitude")?.c() ?: continue
            val longitude = json.h("longitude")?.c() ?: continue
            val accuracy = json.h("accuracy_m")?.c() ?: continue
            val precise = json.h("precise")?.f() ?: continue
            val timestamp = json.h("observed_at")?.e() ?: continue
            out.add(h27(id, kind, latitude, longitude, accuracy, precise, timestamp))
        }
        return out
    }

    fun e(): Boolean = f("android.permission.ACCESS_FINE_LOCATION") ||
        f("android.permission.ACCESS_COARSE_LOCATION")

    fun f(permission: String): Boolean = ContextCompat.checkSelfPermission(a, permission) == 0

    fun g() {
        if (p.isEmpty()) return
        if (q != null) {
            r = true
            return
        }
        q = qce.f(f, null, null, q25(this, null, 10), 3)
    }

    fun i() {
        val serialized = if (p.isEmpty()) null
            else o96(ArrayList(p.map { it.a() })).i()
        e.a.d.b("location.pending").f("location.pending", serialized)
    }

    fun l(allowed: Boolean) {
        if (m == allowed) return
        m = allowed
        if (allowed) {
            if (l && !k && e()) n()
            return
        }
        if (k) {
            k = false
            g.removeLocationUpdates(u)
        }
        if (j != null) {
            j = null
            b.e = null
            (b.b as v0b).value = null
        }
    }

    fun m(enabled: Boolean) {
        h.value = enabled
        e.a.d.b("location.enabled").f("location.enabled", if (enabled) "1" else null)
    }

    fun n() {
        l = true
        if (!e()) {
            if (j != null) {
                j = null
                k = false
                b.e = null
                (b.b as v0b).value = null
            }
            return
        }
        if (k || !m) return
        k = true
        val precise = f("android.permission.ACCESS_FINE_LOCATION")
        try {
            if (j == null) {
                // Original nn0 case 9, invoked by the default main-thread success listener.
                g.lastLocation.addOnSuccessListener { location ->
                    if (location != null && j == null && m) {
                        var fix = ome.b(location, precise)
                        j = fix
                        val holder = b
                        holder.e = fix
                        val override = holder.d as i27?
                        if (override != null) {
                            fix = s17(override.a, override.b, fix.c, fix.d, fix.e)
                        }
                        (holder.b as v0b).value = fix
                    }
                }
            }
            n = null
            o = null
            g.requestLocationUpdates(
                LocationRequest.Builder(Priority.PRIORITY_BALANCED_POWER_ACCURACY, 60000L)
                    .setMinUpdateDistanceMeters(250.0f)
                    .build(),
                u, Looper.getMainLooper()
            )
        } catch (_: SecurityException) {
            k = false
        }
    }

    fun o() {
        g()
        if (c.d.invoke() as Boolean && s == null) {
            if ((i.value as Boolean) || !t) {
                s = qce.f(f, null, null, em6(this, null, 3), 3)
            }
        }
    }

    fun p() {
        m(false)
        c.c.e()
        p.clear()
        i()
    }
}
