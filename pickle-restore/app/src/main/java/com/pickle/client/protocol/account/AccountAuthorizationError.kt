package com.pickle.client.protocol.account

abstract class AccountAuthorizationError protected constructor(message: String) : Exception(message) {
    class AppKeyUnavailable private constructor() : AccountAuthorizationError("app key unavailable") {
        companion object { @JvmField val a = AppKeyUnavailable() }
        override fun equals(other: Any?) = other is AppKeyUnavailable
        override fun hashCode() = -204345851
        override fun toString() = "AppKeyUnavailable"
    }

    class SessionEnded private constructor() : AccountAuthorizationError("session ended") {
        companion object { @JvmField val a = SessionEnded() }
        override fun equals(other: Any?) = other is SessionEnded
        override fun hashCode() = 858681553
        override fun toString() = "SessionEnded"
    }
}
