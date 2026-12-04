package com.pickle.client.platform.audio

import android.net.Uri
import defpackage.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.io.File
import java.util.ArrayList
import java.util.HashMap
import java.util.LinkedHashMap
import okhttp3.HttpUrl
import okhttp3.OkHttpClient

// Source: src/sources/com/pickle/client/platform/audio/a.java
// PARTIAL: remote fetch coroutines a/d require Smali/parity restoration.
class a(
    @JvmField val a: HttpUrl,
    @JvmField val b: File,
    @JvmField val c: uy,
    @JvmField val d: dh1,
    @JvmField val e: ec3,
    @JvmField val f: OkHttpClient,
    @JvmField val g: u47
) {
    companion object {
        @JvmField val n: Uri = Uri.parse("asset:///bgm/default.mp3")
    }

    @JvmField val h: v0b = MutableStateFlow<Any?>(cr0(false, emptyMap<String, Any?>(), emptyMap<String, Any?>(), emptySet<String>()))
    @JvmField val i: i59 = h.asStateFlow()
    @JvmField var j: o43? = null
    @JvmField val k: HashMap<Any?, Any?> = HashMap()
    @JvmField val l = kotlinx.coroutines.channels.Channel<ByteArray>(kotlinx.coroutines.channels.Channel.CONFLATED)
    @JvmField val m: kotlinx.coroutines.CoroutineDispatcher = kotlinx.coroutines.Dispatchers.IO.limitedParallelism(1)

    init {
        qce.f(e as ec3, null, null, p1(this, null, 14), 3)
        qce.f(e as ec3, kotlinx.coroutines.Dispatchers.IO, null, p1(this, null, 15), 2)
    }

    fun b(): Map<String, br0> = ((h.value as cr0).b as Map<String, br0>)

    fun c(name: String, sha256: String?): Uri? {
        if (name == "default") return n
        val asset = b()[name] ?: return null
        if (sha256 != null && asset.a != sha256) return null
        return Uri.fromFile(File(b, asset.b))
    }

    fun e() {
        val resources = LinkedHashMap<String, t96>()
        for ((name, entry) in b()) {
            resources[name] = t96(linkedMapOf("sha256" to u96(entry.a), "file" to u96(entry.b)))
        }
        l.trySend(t96(resources).a())
    }

    fun f(): ArrayList<ar0> {
        val keys = b().keys.sorted()
        val result = ArrayList<ar0>(keys.size)
        for (name in keys) {
            result.add(ar0(name, b().getValue(name).a))
        }
        return result
    }
}
