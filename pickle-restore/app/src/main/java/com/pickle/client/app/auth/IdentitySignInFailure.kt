package com.pickle.client.app.auth

abstract class IdentitySignInFailure(@JvmField val a: String) : Exception(a) {
    class Cancelled private constructor() : IdentitySignInFailure("cancelled") {
        companion object { @JvmField val b = Cancelled() }
        override fun equals(other: Any?) = other is Cancelled
        override fun hashCode() = -1185247216
        override fun toString() = "Cancelled"
    }

    class Failed private constructor() : IdentitySignInFailure("failed") {
        companion object { @JvmField val b = Failed() }
        override fun equals(other: Any?) = other is Failed
        override fun hashCode() = -682574370
        override fun toString() = "Failed"
    }

    class IdentityConflict private constructor() : IdentitySignInFailure("identity_conflict") {
        companion object { @JvmField val b = IdentityConflict() }
        override fun equals(other: Any?) = other is IdentityConflict
        override fun hashCode() = -197544175
        override fun toString() = "IdentityConflict"
    }

    class Unavailable private constructor() : IdentitySignInFailure("unavailable") {
        companion object { @JvmField val b = Unavailable() }
        override fun equals(other: Any?) = other is Unavailable
        override fun hashCode() = 38374223
        override fun toString() = "Unavailable"
    }
}
