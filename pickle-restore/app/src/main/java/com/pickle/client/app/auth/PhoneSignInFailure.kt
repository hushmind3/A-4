package com.pickle.client.app.auth

abstract class PhoneSignInFailure(@JvmField val a: String) : Exception(a) {
    class InvalidInput private constructor() : PhoneSignInFailure("invalid_input") {
        companion object { @JvmField val c = InvalidInput() }
        override fun equals(other: Any?) = other is InvalidInput
        override fun hashCode() = -1929490038
        override fun toString() = "InvalidInput"
    }

    class UnsupportedCountry private constructor() : PhoneSignInFailure("unsupported_country") {
        companion object { @JvmField val c = UnsupportedCountry() }
        override fun equals(other: Any?) = other is UnsupportedCountry
        override fun hashCode() = -1648436264
        override fun toString() = "UnsupportedCountry"
    }

    class Unavailable private constructor() : PhoneSignInFailure("unavailable") {
        companion object { @JvmField val c = Unavailable() }
        override fun equals(other: Any?) = other is Unavailable
        override fun hashCode() = 87233529
        override fun toString() = "Unavailable"
    }

    class TooManyRequests private constructor() : PhoneSignInFailure("too_many_requests") {
        companion object { @JvmField val c = TooManyRequests() }
        override fun equals(other: Any?) = other is TooManyRequests
        override fun hashCode() = -2082278944
        override fun toString() = "TooManyRequests"
    }

    class InvalidCode private constructor() : PhoneSignInFailure("invalid_code") {
        companion object { @JvmField val c = InvalidCode() }
        override fun equals(other: Any?) = other is InvalidCode
        override fun hashCode() = -200967123
        override fun toString() = "InvalidCode"
    }

    class CodeExpired private constructor() : PhoneSignInFailure("code_expired") {
        companion object { @JvmField val c = CodeExpired() }
        override fun equals(other: Any?) = other is CodeExpired
        override fun hashCode() = -1461209055
        override fun toString() = "CodeExpired"
    }

    class TooManyAttempts private constructor() : PhoneSignInFailure("too_many_attempts") {
        companion object { @JvmField val c = TooManyAttempts() }
        override fun equals(other: Any?) = other is TooManyAttempts
        override fun hashCode() = -1146283678
        override fun toString() = "TooManyAttempts"
    }

    class IdentityConflict private constructor() : PhoneSignInFailure("identity_conflict") {
        companion object { @JvmField val c = IdentityConflict() }
        override fun equals(other: Any?) = other is IdentityConflict
        override fun hashCode() = -1877145433
        override fun toString() = "IdentityConflict"
    }

    class PhoneConflict private constructor() : PhoneSignInFailure("phone_conflict") {
        companion object { @JvmField val c = PhoneConflict() }
        override fun equals(other: Any?) = other is PhoneConflict
        override fun hashCode() = -889555767
        override fun toString() = "PhoneConflict"
    }

    class PhoneTaken private constructor() : PhoneSignInFailure("phone_taken") {
        companion object { @JvmField val c = PhoneTaken() }
        override fun equals(other: Any?) = other is PhoneTaken
        override fun hashCode() = 1791856432
        override fun toString() = "PhoneTaken"
    }

    class Failed private constructor() : PhoneSignInFailure("failed") {
        companion object { @JvmField val c = Failed() }
        override fun equals(other: Any?) = other is Failed
        override fun hashCode() = 789246708
        override fun toString() = "Failed"
    }

    companion object {
        @JvmField val b: List<PhoneSignInFailure> = listOf(InvalidInput.c, UnsupportedCountry.c, Unavailable.c, TooManyRequests.c, InvalidCode.c, CodeExpired.c, TooManyAttempts.c, IdentityConflict.c, PhoneConflict.c, PhoneTaken.c, Failed.c)
    }
}
