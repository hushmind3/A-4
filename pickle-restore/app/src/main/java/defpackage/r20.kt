package defpackage

/**
 * Localized text values for Telecom call status labels.
 */
public final class r20 {
    @JvmField
    public val a: String?

    @JvmField
    public val b: String?

    @JvmField
    public val c: String?

    public constructor(str: String?, str2: String?, str3: String?) {
        this.a = str
        this.b = str2
        this.c = str3
    }

    public fun a(): String? = b(y10.c)

    public fun b(y10Var: y10?): String? {
        val language = y10Var!!.a!!
        if (language.equals("ko")) {
            return this.b
        }
        return if (language.equals("ja")) this.c else this.a
    }
}
