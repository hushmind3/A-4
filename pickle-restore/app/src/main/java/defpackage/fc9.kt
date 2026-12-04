package defpackage

import java.security.KeyPair
import java.util.Base64

// Original: src/sources/defpackage/fc9.java. No synthesized defaults.
class fc9(@JvmField val a: KeyPair?) {
    @JvmField val b: String = Base64.getEncoder().encodeToString(a!!.public.encoded)
}
