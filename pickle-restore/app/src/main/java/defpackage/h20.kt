package defpackage

/** AppProofChallenge: challenge and expiry returned by a47.g. Original h20.java. */
class h20(@JvmField val a: String, @JvmField val b: Int) {
    override fun equals(other: Any?): Boolean =
        this === other || (other is h20 && a == other.a && b == other.b)

    override fun hashCode(): Int = a.hashCode() * 31 + b

    override fun toString(): String = "AppProofChallenge(challenge=$a, expiresIn=$b)"
}
