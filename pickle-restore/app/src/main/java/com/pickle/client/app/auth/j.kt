package com.pickle.client.app.auth

import android.content.Context
import defpackage.*

// Source: src/sources/com/pickle/client/app/auth/j.java
// PARTIAL: LINE login coroutine a(wz2, mc3) requires Smali recovery.
class j(context: Context, environment: mda, @JvmField val a: u47, @JvmField val b: a47) {
    @JvmField val c: Context = context.applicationContext
    @JvmField val d: String?
    @JvmField val e: Boolean
    @JvmField val f: ec3

    init {
        val key = when (environment.ordinal) {
            0 -> "2011952821"
            1 -> "2011952423"
            2 -> "2011952451"
            else -> throw NoWhenBranchMatchedException()
        }
        d = key.ifEmpty { null }
        e = d != null
        f = zye.a(kotlinx.coroutines.SupervisorJob() + kotlinx.coroutines.Dispatchers.IO)
    }
}
