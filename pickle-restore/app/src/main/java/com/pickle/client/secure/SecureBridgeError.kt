package com.pickle.client.secure

class SecureBridgeError(@JvmField val a: String, @JvmField val b: String?) : Exception(b) {
    companion object { const val c: Int = 0 }
    override val message: String? get() = b
}
