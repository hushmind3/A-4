package defpackage

import kotlin.Function1
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

/** Direct Kotlin transcription of src/sources/defpackage/ba.java. */
class ba(
    @JvmField val b: s75,
    @JvmField val c: String,
    @JvmField val d: String,
    @JvmField val e: Boolean,
    @JvmField val f: String?,
    @JvmField val g: js0,
    completion: lc3<*>?
) : h9b(1, completion), Function1<Any?, Any?> {

    @JvmField var a: Int = 0

    fun create(next: lc3<*>?): lc3<*> = ba(b, c, d, e, f, g, next)

    override fun invoke(argument: Any?): Any? =
        (create(argument as lc3<*>?) as ba).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        var value = result
        if (a == 0) {
            CoroutineResultAbi.throwOnFailure(value)
            a = 1
            value = b.invoke(c, d, e, this)
            val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
            if (value === suspended) return suspended
        } else {
            if (a != 1) {
                throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                return null
            }
            CoroutineResultAbi.throwOnFailure(value)
        }
        val response = value as zx5
        val key = f
        if (response.a && key != null) {
            val data = response.c ?: emptyMap<String, JsonElement>()
            @Suppress("UNCHECKED_CAST")
            g.h(key, JsonObject(data as Map<String, JsonElement>), null)
        }
        return response
    }
}
