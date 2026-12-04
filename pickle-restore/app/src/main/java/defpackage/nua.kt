package defpackage

import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.nullable
import kotlinx.serialization.builtins.serializer

/**
 * Original nua is the generated serializer for pua. Delegate to the actual
 * serialization compiler output, preserving the original-name access point.
 * The wire fields, default values and encoding are defined once, in pua.
 */
class nua : KSerializer<pua> by pua.serializer() {
    companion object {
        @JvmField val a = nua()
    }

    fun childSerializers(): Array<KSerializer<*>> {
        val str = String.serializer()
        return arrayOf(str, str, str, str, str.nullable, str.nullable,
            Int.serializer().nullable, str.nullable, str.nullable, str.nullable, str.nullable)
    }

    fun typeParametersSerializers(): Array<KSerializer<*>> = emptyArray()
}
