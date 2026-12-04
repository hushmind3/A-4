package defpackage

/**
 * Server grant describing one chat dictation session.
 */
public final class h24 {
    @JvmField
    public val a: String?

    @JvmField
    public val b: g24?

    @JvmField
    public val c: Int

    @JvmField
    public val d: String?

    @JvmField
    public val e: Int

    @JvmField
    public val f: n24?

    public constructor(
        str: String?,
        g24Var: g24?,
        i: Int,
        str2: String?,
        i2: Int,
        n24Var: n24?,
    ) {
        this.a = str
        this.b = g24Var
        this.c = i
        this.d = str2
        this.e = i2
        this.f = n24Var
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is h24) {
            return false
        }
        return this.a!!.equals(other.a) &&
            this.b === other.b &&
            this.c == other.c &&
            this.d!!.equals(other.d) &&
            this.e == other.e &&
            this.f == other.f
    }

    override fun hashCode(): Int {
        val first = (this.a!!.hashCode() * 31 + this.b!!.hashCode()) * 31
        val second = (this.c + first) * 31
        val third = (this.d!!.hashCode() + second) * 31
        val fourth = (this.e + third) * 31
        return fourth + (this.f?.hashCode() ?: 0)
    }

    override fun toString(): String =
        "DictationSessionGrant(sessionId=$a, provider=$b, maxSeconds=$c, sessionToken=$d, sampleRate=$e, connection=$f)"
}
