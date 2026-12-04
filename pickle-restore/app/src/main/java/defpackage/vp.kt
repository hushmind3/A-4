package defpackage

import java.security.GeneralSecurityException
import java.security.ProviderException
import java.util.Base64
import javax.crypto.Cipher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import android.content.Context
import android.app.KeyguardManager
import android.hardware.biometrics.BiometricManager
import android.os.Build

/**
 * Original vp.java and vp.smali: shared app fields and location-token storage.
 * o10.smali allocates the notification/biometric holders via Object.<init>.
 * The original database, notification and biometric methods remain in the
 * reference Java/Smali; merged ML Kit/Compose SDK methods are not reimplemented.
 */
class vp() {
    @JvmField var a: Boolean = false
    @JvmField var b: Any? = null
    @JvmField var c: Any? = null
    @JvmField var d: Any? = null
    @JvmField var e: Any? = null

    constructor(settings: t8) : this() {
        b = settings
        c = CoroutineScope(SupervisorJob() + Dispatchers.IO.limitedParallelism(1))
        d = Any()
    }

    /** Original c: Android biometric/device-credential availability check. */
    fun c(): Boolean {
        val context = e as Context
        val biometric = context.getSystemService(BiometricManager::class.java)
        if (Build.VERSION.SDK_INT < 30) {
            val keyguard = context.getSystemService(KeyguardManager::class.java)
            if ((keyguard == null || !keyguard.isDeviceSecure) &&
                (biometric == null || biometric.canAuthenticate() != 0)) return false
        } else if (biometric == null || biometric.canAuthenticate(33023) != 0) {
            return false
        }
        return true
    }

    /** Original e and g6 discriminator 22. */
    fun e() {
        synchronized(d!!) {
            e = null
            a = true
        }
        (c as CoroutineScope).launch {
            (b as t8).f("location.collection_token", null)
        }
    }

    /** Original k and aw3 discriminator 13, including its encryption-failure null write. */
    fun k(token: String) {
        synchronized(d!!) {
            e = token
            a = true
        }
        (c as CoroutineScope).launch {
            val settings = b as t8
            val encrypted = try {
                val cipher = Cipher.getInstance("AES/GCM/NoPadding")
                cipher.init(Cipher.ENCRYPT_MODE, qme.a())
                val iv = cipher.iv!!
                val ciphertext = cipher.doFinal(token.toByteArray(Charsets.UTF_8))!!
                Base64.getEncoder().encodeToString(iv + ciphertext)
            } catch (_: GeneralSecurityException) {
                null
            } catch (_: ProviderException) {
                null
            }
            settings.f("location.collection_token", encrypted)
        }
    }
}
