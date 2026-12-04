package defpackage

/**
 * App data-holder role of the R8-merged n03.
 * o10.smali:9720-9728 allocates n03 and invokes Object.<init> directly,
 * then assigns its app fields. The same fields hold app callbacks in aia/q48.
 * This role has only the seven Object fields, initially null.
 * The merged Firebase/subtitle/Dagger implementations and other constructors
 * remain in reference/library-ports/defpackage/n03.java and the original corpus.
 */
class n03 {
    @JvmField var a: Any? = null
    @JvmField var b: Any? = null
    @JvmField var c: Any? = null
    @JvmField var d: Any? = null
    @JvmField var e: Any? = null
    @JvmField var f: Any? = null
    @JvmField var g: Any? = null
}
