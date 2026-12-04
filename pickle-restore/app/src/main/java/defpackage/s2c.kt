package defpackage
import kotlinx.serialization.json.*
import java.util.concurrent.atomic.AtomicLong

class s2c(@JvmField val a: JsonElement,@JvmField val b: ()->Double,@JvmField val c: Long) {
    fun a(target: JsonElement): JsonElement {
        val from=r5f.e(a) ?: return target
        val to=r5f.e(target) ?: return target
        return JsonPrimitive(b()*(to-from)+from)
    }
    companion object { @JvmField val d=AtomicLong(0) }
}
