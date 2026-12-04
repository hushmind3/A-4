package defpackage

import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.serializer

// Source: src/sources/defpackage/w3b.java; delegate to the actual Kotlin String serializer.
class w3b : KSerializer<String> by String.serializer() {
    companion object {
        @JvmField val a = w3b()
        @JvmField val b = a.descriptor
    }
}
