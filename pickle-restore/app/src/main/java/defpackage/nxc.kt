package defpackage

import java.security.KeyFactory
import java.security.MessageDigest
import java.security.PublicKey
import java.security.interfaces.ECPublicKey
import java.security.spec.ECPoint
import java.security.spec.X509EncodedKeySpec
import java.util.Base64
import java.util.concurrent.ExecutorService

/**
 * Original src/sources/defpackage/nxc.java and apktool/smali_classes2/nxc.smali.
 *
 * Restored plain members: the two static fields, b (friend-map probe),
 * c (P-256 public-key decode), e (SHA-256 hex digest).
 *
 * Omitted Compose wrappers with reasons:
 * - a(ma, Composer, int): compiler-generated wrapper for a @Composable effect.
 *   It calls the unrestored helper mhe.a and writes ma.k/di5; no active call
 *   site reaches it (only a16.java, which is not in the active tree).
 * - d(Composer): compiler-generated remember wrapper around
 *   LocalContext/LocalView and ci5; ci5/ma/di5 are not restored and no active
 *   call site reaches it.
 */
object nxc {
    @JvmField
    val a: Any = Any()

    @JvmField
    var b: ExecutorService? = null

    /** Original nxc.b: true when the compiled bundle declares "friends". */
    @JvmStatic
    fun b(sv2Var: sv2): Boolean = sv2Var.d.containsKey("friends")

    /** Original nxc.c: decode an X.509 EC public key into its W point. */
    @JvmStatic
    fun c(str: String): ECPoint? {
        val point = try {
            val publicKey: PublicKey = KeyFactory.getInstance("EC")
                .generatePublic(X509EncodedKeySpec(Base64.getDecoder().decode(str)))
            (publicKey as ECPublicKey).w
        } catch (th: Throwable) {
            null
        }
        return point
    }

    /** Original nxc.e: lowercase hex SHA-256 digest. */
    @JvmStatic
    fun e(bArr: ByteArray): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(bArr)
        return (digest).joinToString(separator = "", transform = { value -> String.format("%02x", value) })
    }
}
