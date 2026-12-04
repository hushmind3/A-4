package defpackage

// The original ee9 is a boxed Kotlin Result; these preserve success/null and throwable identity.
internal fun boxCoroutineResult(value: Any?): Result<Any?> {
    val cause = CoroutineResultAbi.exceptionOrNull(value)
    return if (cause == null) Result.success(value) else Result.failure(cause)
}

internal fun unboxCoroutineResult(result: Result<*>): Any? {
    val cause = result.exceptionOrNull()
    return if (cause == null) result.getOrNull() else CoroutineResultAbi.failure(cause)
}
