package com.pickle.client.protocol.support

class TransportError(@JvmField val a: String, @JvmField val b: String?, @JvmField val c: Int?) :
    Exception(b ?: a) {
    override val message: String? get() = b
    constructor(code: String, detail: String?, status: Int?, mask: Int) :
        this(code, if (mask and 2 != 0) null else detail, if (mask and 4 != 0) null else status)
}
