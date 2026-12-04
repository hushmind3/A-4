package defpackage
import kotlinx.serialization.json.JsonElement
class g16(@JvmField val a: ()->JsonElement,@JvmField val b: ((JsonElement)->Unit)?,@JvmField val c: (()->s2c?)?) {
    constructor(a: ()->JsonElement,b: ((JsonElement)->Unit)?,mask: Int): this(a,if(mask and 2!=0) null else b,null)
}
