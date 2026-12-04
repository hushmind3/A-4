package com.pickle.client.protocol.account

class AccountApiRequestError(@JvmField val a: String, @JvmField val b: Int?) :
    Exception(a + (b?.let { " ($it)" } ?: "")) {
    fun a(): Boolean = b != null && b in 400..499 && b != 429
}
