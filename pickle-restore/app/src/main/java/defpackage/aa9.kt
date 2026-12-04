package defpackage

import kotlinx.coroutines.CompletableDeferred

/**
 * Original: src/sources/defpackage/aa9.java (classes2.dex) and
 * apktool/smali_classes2/aa9.smali.
 *
 * One in-flight download. The original yy2 field is the Kotlin
 * CompletableDeferred implementation, so the official type is used.
 * Constructor order (deferred, url) matches the Java constructor.
 */
class aa9(
    b: CompletableDeferred<ByteArray?>,
    @JvmField val a: String,
) {
    // Field order follows the original (a then b); the constructor order is
    // (deferred, url) as in the Java constructor.
    @JvmField
    val b: CompletableDeferred<ByteArray?> = b
}
