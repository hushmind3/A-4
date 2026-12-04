package defpackage

/**
 * Mutable live transcript line assembled for phone call transcription.
 * The reverse-traced Java source exposes nullable String fields without value semantics.
 */
public final class zi8 {
    @JvmField
    public val a: String?

    @JvmField
    public val b: String?

    @JvmField
    public var c: String?

    public constructor(str: String?, str2: String?, str3: String?) {
        this.a = str
        this.b = str2
        this.c = str3
    }
}
