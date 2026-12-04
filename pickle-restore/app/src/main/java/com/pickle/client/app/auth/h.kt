package com.pickle.client.app.auth

import defpackage.mda

/** Market-specific identity provider client identifiers from app/auth/h.java. */
abstract class h {
    companion object {
        @JvmStatic fun a(market: mda): String? {
            val clientId = when (market.ordinal) {
                0 -> "41aae57a320049f89503212f8452b399"
                1 -> "28ae56710c867db3f382d1cb0fd40b3f"
                2 -> "aefdeeb62200a21a1f4ed8d2c2c0ccef"
                else -> throw IllegalArgumentException("Unsupported market ordinal")
            }
            return clientId.ifEmpty { null }
        }
    }
}
