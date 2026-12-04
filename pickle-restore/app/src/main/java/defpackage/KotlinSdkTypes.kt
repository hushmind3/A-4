package defpackage

// Source-only names for the official Kotlin/JVM types identified in the APK.
// These are compiler aliases, not replacement SDK classes, runtime proxies,
// or fabricated coroutine implementations. No defpackage SDK class is emitted.
// The extracted Java/Smali remains the evidence for the old obfuscated names.
public typealias b75 = () -> Any?
public typealias q75 = (Any?, Any?) -> Any?
public typealias s75 = (Any?, Any?, Any?, Any?) -> Any?
public typealias lc3<T> = kotlin.coroutines.Continuation<T>
public typealias ne3 = kotlin.coroutines.CoroutineContext
public typealias ye3 = kotlinx.coroutines.CoroutineScope

// wza is the launch result; the official public return contract is Job.
public typealias wza = kotlinx.coroutines.Job

// ec3 wraps CoroutineContext; v0b/i59 are the mutable/read-only StateFlow SDK contracts.
public typealias ec3 = kotlinx.coroutines.CoroutineScope
public typealias v0b = kotlinx.coroutines.flow.MutableStateFlow<Any?>
public typealias i59 = kotlinx.coroutines.flow.StateFlow<Any?>

// Original i59 is a readonly wrapper whose a field is the delegate StateFlow; job is unused.
public val i59.a: i59 get() = this

// Original i59.getValue() was a Java method; ported call sites call it explicitly.
public fun i59.getValue(): Any? = value
