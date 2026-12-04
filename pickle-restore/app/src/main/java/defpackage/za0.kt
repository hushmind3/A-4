package defpackage

import java.io.File
import java.io.IOException
import java.util.HashMap
import java.util.HashSet
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Original src/sources/defpackage/za0.java: the attachment outbox/upload
 * store. Restored members are the constructor, the upload cancellation and
 * removal paths used by the send job (v80), and q(...) used by c73 for the
 * over-long message file. e6d.h (original app file-name helper) is called with
 * its original arguments; hw4.n/hw4.g are mapped to the official Kotlin file
 * APIs they contained (writeBytes / copyTo(overwrite = true)).
 *
 * Omitted: a(la0...), d, f, h, j, k, m, n, o, p, r and the fields those
 * members alone use (d/e/f/h/i/j/k/l/m/n/p/C/D/F), because no active call site
 * reaches them.
 */
class za0(
    @JvmField var b: File,
    @Suppress("UNUSED_PARAMETER") file2: File,
    @JvmField val a: ye3,
) {
    @JvmField
    val c: List<Double> = listOf(1.0, 2.0, 4.0, 8.0, 15.0, 30.0)

    @JvmField
    var g: q75? = null

    @JvmField
    val o: v0b

    @JvmField
    val q: HashMap<String, Any?> = HashMap()

    @JvmField
    val r: HashMap<String, Any?> = HashMap()

    @JvmField
    val s: HashMap<String, cb0> = HashMap()

    @JvmField
    val t: HashMap<String, Any?> = HashMap()

    @JvmField
    val u: HashMap<String, Any?> = HashMap()

    @JvmField
    val v: HashMap<String, Any?> = HashMap()

    @JvmField
    val w: HashMap<String, Any?> = HashMap()

    @JvmField
    val x: HashSet<String> = HashSet()

    @JvmField
    val y: HashSet<String> = HashSet()

    @JvmField
    val z: HashSet<String> = HashSet()

    @JvmField
    val A: HashMap<String, Any?> = HashMap()

    @JvmField
    val F: HashMap<String, Any?> = HashMap()

    @JvmField
    val B: HashMap<String, Any?> = HashMap()

    @JvmField
    val E: HashSet<String> = HashSet()

    init {
        o = MutableStateFlow<Any?>(0L)
        b.mkdirs()
    }

    /** Original za0.b: publish the outbox change counter. */
    fun b() {
        while (true) {
            val value = o.value
            if (o.compareAndSet(value, (value as Number).toLong() + 1L)) {
                return
            }
        }
    }

    /** Original za0.c: cancel an upload and drop the record. */
    fun c(str: String) {
        val job = u[str] as wza?
        job?.cancel(null)
        val rzVar = g
        val cb0Var = s[str]
        if (cb0Var?.g == "workspace" && rzVar != null) {
            qce.f(a, null, null, ta0(rzVar, str, null, 1), 3)
        }
        g(str, true)
    }

    /** Original za0.e: target file for a stored attachment. */
    fun e(cb0Var: cb0): File = File(b, cb0Var.b)

    /** Original za0.g: delete files (optional) and clear every map/set entry. */
    fun g(str: String, removeFiles: Boolean) {
        val cb0Var = s[str]
        if (removeFiles && cb0Var != null) {
            e(cb0Var).delete()
            i(cb0Var).delete()
        }
        u.remove(str)
        (v.remove(str) as wza?)?.cancel(null)
        w.remove(str)
        x.remove(str)
        E.remove(str)
        q.remove(str)
        r.remove(str)
        s.remove(str)
        t.remove(str)
        y.remove(str)
        z.remove(str)
        A.remove(str)
        B.remove(str)
        b()
    }

    /** Original za0.i: temp file for the normalized video. */
    fun i(cb0Var: cb0): File = File(b, cb0Var.a + ".normalized.mp4")

    /** Original za0.l: cancel an upload and drop it after normalization. */
    fun l(str: String) {
        val rzVar = g
        val cb0Var = s[str]
        if (cb0Var?.g == "workspace" && rzVar != null) {
            qce.f(a, null, null, ta0(rzVar, str, null, 2), 3)
        }
        g(str, true)
    }

    /** Original za0.q: persist uploaded bytes and register the outbox item. */
    @Throws(IOException::class)
    fun q(str: String, bArr: ByteArray, ja0Var: ja0, str2: String, str3: String, sa0Var: sa0): cb0 {
        val cb0Var = cb0(str, e6d.h(str, str2), ja0Var.a, str2, str3, bArr.size.toLong(), sa0Var.a, null)
        b.mkdirs()
        val fileE = e(cb0Var)
        val file = File(b, fileE.name + ".tmp")
        file.writeBytes(bArr)
        fileE.delete()
        if (!file.renameTo(fileE)) {
            file.copyTo(fileE, overwrite = true)
            file.delete()
        }
        s[str] = cb0Var
        return cb0Var
    }
    fun a(str: String, str2: String?, arrayList: List<*>): Unit =
        za0_support.a(this, str, str2, arrayList as ArrayList<*>)

}
