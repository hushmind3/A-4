package com.pickle.client.protocol.session

abstract class SessionBootstrapError protected constructor(message: String) : Exception(message) {
    class HttpStatus(status: Int, @JvmField val a: Double) : SessionBootstrapError("http $status")

    class OnboardingRequired private constructor() : SessionBootstrapError("onboarding_required") {
        companion object { @JvmField val a = OnboardingRequired() }
        override fun equals(other: Any?) = other is OnboardingRequired
        override fun hashCode() = -2018232182
        override fun toString() = "OnboardingRequired"
    }
}
