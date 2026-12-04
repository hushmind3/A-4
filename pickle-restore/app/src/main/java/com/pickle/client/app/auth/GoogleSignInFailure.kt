package com.pickle.client.app.auth

abstract class GoogleSignInFailure(@JvmField val a: String) : Exception(a) {
    class Cancelled private constructor() : GoogleSignInFailure("cancelled") {
        companion object { @JvmField val b = Cancelled() }
        override fun equals(other: Any?) = other is Cancelled
        override fun hashCode() = -1328943883
        override fun toString() = "Cancelled"
    }

    class Failed private constructor() : GoogleSignInFailure("failed") {
        companion object { @JvmField val b = Failed() }
        override fun equals(other: Any?) = other is Failed
        override fun hashCode() = 742396697
        override fun toString() = "Failed"
    }

    class Unavailable private constructor() : GoogleSignInFailure("unavailable") {
        companion object { @JvmField val b = Unavailable() }
        override fun equals(other: Any?) = other is Unavailable
        override fun hashCode() = -615169292
        override fun toString() = "Unavailable"
    }
}
