package defpackage

import java.security.KeyPairGenerator
import java.security.spec.ECGenParameterSpec

/**
 * Original src/sources/defpackage/b07.java invoke case 6: P-256 ephemeral
 * login-session proof. No token, secret or private-key persistent storage.
 */
internal object AccountProofKeypair {
    fun generate(): fc9 {
        val generator = KeyPairGenerator.getInstance("EC")
        generator.initialize(ECGenParameterSpec("secp256r1"))
        return fc9(generator.generateKeyPair())
    }
}
