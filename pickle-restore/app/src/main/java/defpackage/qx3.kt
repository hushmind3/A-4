package defpackage
import kotlinx.serialization.json.JsonElement
interface qx3 {
    fun a(name: String)
    fun b(name: String): a03?
    fun c()
    fun d(): Set<String>
    fun e(name: String)
    fun f(): Set<String>
    fun g(): Set<String>
    fun h(name: String): JsonElement?
    fun i(): ey3
    fun j(): xx3
    fun k()
}
internal fun qx3.cache(screenCompiler: (String, JsonElement) -> my2, componentCompiler: (String) -> yw2): m81 =
    m81(::h, { name -> b(name)?.a?.values?.map { it.c } },
        { name, json -> screenCompiler(name, json as JsonElement) }, componentCompiler, { name -> name in g() })
