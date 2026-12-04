package defpackage
import kotlinx.serialization.json.JsonElement
import kotlinx.coroutines.flow.MutableStateFlow

// Compose observation is an explicit boundary until the renderer is connected.
class y07(initial: JsonElement) {
    @JvmField val a=MutableStateFlow(initial)
    @JvmField var b: s2c?=null
    @JvmField var c: LocalObservation?=null
    fun a(): JsonElement { c?.read(); return a.value }
    fun b(value: JsonElement)=c(null,value)
    fun c(animation: s2c?,value: JsonElement) {
        if(r5f.h(a.value,value)) return
        b=animation; a.value=value; c?.changed()
    }
}
interface LocalObservation { fun read(); fun changed() }
