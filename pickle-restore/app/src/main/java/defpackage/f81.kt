package defpackage

/**
 * Captured microphone surface declaration used by call-state checks.
 */
public final class f81 {
    @JvmField
    public val a: e81?

    public constructor(e81Var: e81?) {
        this.a = e81Var
    }

    override fun equals(other: Any?): Boolean =
        this === other || (other is f81 && this.a === other.a)

    override fun hashCode(): Int = this.a!!.hashCode()

    override fun toString(): String = "CallSurfaceDeclaration(mic=$a)"
}
