package com.pickle.client.platform.location

abstract class LocationHttpClientError : Exception() {
    class NoCredentials private constructor() : LocationHttpClientError() {
        companion object { @JvmField val a = NoCredentials() }
        override fun equals(other: Any?) = other is NoCredentials
        override fun hashCode() = 212716115
        override fun toString() = "NoCredentials"
    }

    class Rejected(@JvmField val a: Int, @JvmField val b: String) : LocationHttpClientError() {
        override fun equals(other: Any?) = other is Rejected && a == other.a && b == other.b
        override fun hashCode() = a * 31 + b.hashCode()
        override fun toString() = "Rejected(status=$a, detail=$b)"
    }

    class TokenRejected(@JvmField val a: String) : LocationHttpClientError() {
        override fun equals(other: Any?) = other is TokenRejected && a == other.a
        override fun hashCode() = a.hashCode()
        override fun toString() = "TokenRejected(detail=$a)"
    }

    class Transport private constructor() : LocationHttpClientError() {
        companion object { @JvmField val a = Transport() }
        override fun equals(other: Any?) = other is Transport
        override fun hashCode() = -1289477375
        override fun toString() = "Transport"
    }
}
