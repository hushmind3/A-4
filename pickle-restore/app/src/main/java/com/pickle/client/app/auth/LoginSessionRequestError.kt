package com.pickle.client.app.auth

import defpackage.u10

class LoginSessionRequestError(
    @JvmField val a: String, @JvmField val b: Int?, @JvmField val c: String,
    @JvmField val d: String, @JvmField val e: Long?, @JvmField val f: u10?, @JvmField val g: Boolean
) : Exception(a + (b?.let { " ($it)" } ?: "")) {
    companion object { const val X: Int = 0 }
    fun a(enrollment: u10?, retry: Boolean) = LoginSessionRequestError(a, b, c, d, e, enrollment, retry)
    constructor(code: String, status: Int?, c: String?, d: String?, e: Long?, mask: Int) :
        this(code, status, if (mask and 4 != 0) "" else c!!,
            if (mask and 8 != 0) "" else d!!, if (mask and 16 != 0) null else e, null, false)
}
