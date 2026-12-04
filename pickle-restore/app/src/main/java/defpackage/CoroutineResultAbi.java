package defpackage;

/**
 * JVM interop for the original unboxed Kotlin Result representation.
 * ac5.b/d and ce9 in the extracted Java/Smali are Kotlin ResultKt and Result.Failure.
 * Delegate to the actual stdlib ABI, not a reimplementation of the runtime.
 */
public final class CoroutineResultAbi {
    private CoroutineResultAbi() {}
    public static Object failure(Throwable cause) { return kotlin.ResultKt.createFailure(cause); }
    public static void throwOnFailure(Object value) { kotlin.ResultKt.throwOnFailure(value); }
    public static boolean isFailure(Object value) { return value instanceof kotlin.Result.Failure; }
    public static Throwable exceptionOrNull(Object value) {
        return value instanceof kotlin.Result.Failure ? ((kotlin.Result.Failure) value).exception : null;
    }
}
