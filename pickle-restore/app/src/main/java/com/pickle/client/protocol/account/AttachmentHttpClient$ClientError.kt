package com.pickle.client.protocol.account

abstract class `AttachmentHttpClient$ClientError` : Exception() {
    class Http(@JvmField val a: Int) : `AttachmentHttpClient$ClientError`() {
        override fun equals(other: Any?) = other is Http && a == other.a
        override fun hashCode() = a
        override fun toString() = "Http(status=$a)"
    }

    class InvalidResponse private constructor() : `AttachmentHttpClient$ClientError`() {
        companion object { @JvmField val a = InvalidResponse() }
        override fun equals(other: Any?) = other is InvalidResponse
        override fun hashCode() = 1636969674
        override fun toString() = "InvalidResponse"
    }

    class NoToken private constructor() : `AttachmentHttpClient$ClientError`() {
        companion object { @JvmField val a = NoToken() }
        override fun equals(other: Any?) = other is NoToken
        override fun hashCode() = -825792470
        override fun toString() = "NoToken"
    }

    class TooLarge private constructor() : `AttachmentHttpClient$ClientError`() {
        companion object { @JvmField val a = TooLarge() }
        override fun equals(other: Any?) = other is TooLarge
        override fun hashCode() = -1517424363
        override fun toString() = "TooLarge"
    }

    class Transport private constructor() : `AttachmentHttpClient$ClientError`() {
        companion object { @JvmField val a = Transport() }
        override fun equals(other: Any?) = other is Transport
        override fun hashCode() = -1707205093
        override fun toString() = "Transport"
    }

    fun a(): Boolean = this is Http && this.a == 422
}
