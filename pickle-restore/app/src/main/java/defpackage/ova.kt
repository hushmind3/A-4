package defpackage

// Original src/sources/defpackage/ova.java: enum names, ordinals and optimized field aliases.
// The R8-visible fields a/b/c are the source entries QUERIED/EMPTY_HANDLE/TRANSPORT.
enum class ova {
    QUERIED,
    EMPTY_HANDLE,
    TRANSPORT;

    companion object {
        @JvmField val a: ova = QUERIED
        @JvmField val b: ova = EMPTY_HANDLE
        @JvmField val c: ova = TRANSPORT
        @JvmField val d: Array<ova> = arrayOf(QUERIED, EMPTY_HANDLE, TRANSPORT)
    }
}
