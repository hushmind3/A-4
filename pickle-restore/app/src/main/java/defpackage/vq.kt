package defpackage

/** Original vq(4): app room-data replay-window state used by ah9.
 * The original application reads/resets these fields directly. SDK personalities
 * such as extractor wrappers and bitsets remain in the original reference.
 */
class vq(@JvmField val a: Int) {
    @JvmField var b = 0L
    @JvmField var c: Any? = LongArray(64)
}
