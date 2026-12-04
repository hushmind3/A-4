package defpackage

import kotlinx.coroutines.CompletableDeferred as yy2

import java.util.HashSet
import java.util.UUID
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Original src/sources/defpackage/x80.java: the outgoing attachment queue for
 * one chat surface.
 *
 * Restored members are the ones reached from the active tree: construction,
 * the static outbox key, the upload-cancel job, clear-all, emptiness checks and
 * the composing lock flow. m1f.a/vj4.a map to the official
 * MutableStateFlow/emptyList APIs; xn0.b maps to asStateFlow.
 *
 * Omitted: a(byte[],...), b(es5), h(db0,h9b), i(UUID), k/l/m/n/o, because no
 * active call site reaches them (they are the media pick/upload pipeline).
 */
class x80(@JvmField val a: Int, @JvmField val b: ye3) {
    @JvmField
    val c: v0b = MutableStateFlow<Any?>(emptyList<Any?>())

    @JvmField
    val d: i59 = c.asStateFlow()

    @JvmField
    val e: v0b = MutableStateFlow<Any?>(null)

    @JvmField
    val f: i59 = e.asStateFlow()

    @JvmField
    var g: wza? = null

    @JvmField
    val h: v0b = MutableStateFlow<Any?>(u80(false, false))

    @JvmField
    val i: i59 = h.asStateFlow()

    @JvmField
    val j: v0b = MutableStateFlow<Any?>(false)

    @JvmField
    val k: i59 = j.asStateFlow()

    @JvmField
    var l: Boolean = false

    @JvmField
    var m: Boolean = false

    @JvmField
    var n: Boolean = false

    @JvmField
    var o: yy2<Any?>? = null

    @JvmField
    var p: Boolean = false

    @JvmField
    var q: za0? = null

    @JvmField
    var r: sa0 = sa0.WORKSPACE

    @JvmField
    val s: HashSet<UUID> = HashSet()

    @JvmField
    var t: Int = 0

    /** Original x80.j: stable outbox key, explicit ref or "outbox:" + uploadId. */
    companion object {
        @JvmStatic
        fun j(ga0Var: ga0): String {
            val ref = ga0Var.f
            return ref ?: "outbox:${ga0Var.g}"
        }
    }

    /** Original x80.c: remember the attachment, drop the upload, then remove it. */
    fun c(uuid: UUID) {
        var found: ga0? = null
        val iterator = (c.value as Iterable<*>).iterator()
        while (true) {
            if (!iterator.hasNext()) {
                found = null
                break
            }
            val next = iterator.next()
            if ((next as ga0).a == uuid) {
                found = next
                break
            }
        }
        val item = found ?: return
        s.add(uuid)
        q?.c(item.g)
        qce.f(b, Dispatchers.Main, null, m6(this, uuid, null, 10), 2)
    }

    /** Original x80.d: remove every queued attachment. */
    fun d() {
        t++
        for (obj in (c.value as Iterable<*>).toList()) {
            c((obj as ga0).a)
        }
    }

    /** Original x80.e: true when nothing is still preparing/uploading/failed. */
    fun e(): Boolean {
        if (g()) {
            return false
        }
        val iterable = c.value as Iterable<*>
        if (iterable is Collection<*> && iterable.isEmpty()) {
            return true
        }
        for (obj in iterable) {
            val item = obj as ga0
            if (!s.contains(item.a) && item.e == ib0.FAILED) {
                return false
            }
        }
        return true
    }

    /** Original x80.g: the send lock. */
    fun g(): Boolean = j.value as Boolean
}
