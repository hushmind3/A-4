package defpackage

import java.io.Serializable
import java.util.LinkedHashMap
import kotlin.Function1
import kotlin.Function3
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

class ca : h9b, Function1<Any?, Any?> {
    @JvmField val a: Int
    @JvmField var b: Int = 0
    @JvmField val c: String
    @JvmField val d: String?
    @JvmField val e: Any
    @JvmField val f: Serializable?
    @JvmField val g: Any?

    constructor(callback: Function3<*, *, *, *>, str: String, fields: LinkedHashMap<*, *>,
                str2: String?, host: js0, completion: lc3<*>?) : super(1, completion) {
        a = 0
        e = callback
        c = str
        f = fields
        d = str2
        g = host
    }

    constructor(host: tz9, str: String, str2: String?, str3: String?, str4: String?, completion: lc3<*>?) :
        super(1, completion) {
        a = 1
        e = host
        c = str
        d = str2
        f = str3
        g = str4
    }

    fun create(next: lc3<*>?): lc3<*> =
        if (a == 0) ca(e as Function3<*, *, *, *>, c, f as LinkedHashMap<*, *>, d, g as js0, next)
        else ca(e as tz9, c, d, f as String?, g as String?, next)

    override fun invoke(argument: Any?): Any? =
        (create(argument as lc3<*>?) as ca).invokeSuspend(Unit)

    override fun invokeSuspend(result: Any?): Any? {
        var value = result
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        if (a == 0) {
            if (b == 0) {
                CoroutineResultAbi.throwOnFailure(value)
                b = 1
                @Suppress("UNCHECKED_CAST")
                val callback = e as Function3<Any?, Any?, Any?, Any?>
                value = callback.invoke(c, f as LinkedHashMap<*, *>, this)
                if (value === suspended) return suspended
            } else if (b == 1) CoroutineResultAbi.throwOnFailure(value)
            else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
            val response = value as zx5
            val key = d
            if (!response.a || key == null) return response
            val map = response.c ?: emptyMap<String, JsonElement>()
            @Suppress("UNCHECKED_CAST")
            (g as js0).h(key, JsonObject(map as Map<String, JsonElement>), null)
            return response
        }
        if (b == 0) {
            CoroutineResultAbi.throwOnFailure(value)
            val host = e as tz9
            b = 1
            value = tz9.J(host, "command_result", c, null, null, d, f as String?, g as String?, this, 12)
            if (value === suspended) return suspended
        } else if (b == 1) CoroutineResultAbi.throwOnFailure(value)
        else { throw IllegalStateException("call to 'resume' before 'invoke' with coroutine"); return null }
        return Unit
    }
}
