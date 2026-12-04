package defpackage

import android.security.keystore.KeyGenParameterSpec
import java.io.IOException
import java.security.InvalidAlgorithmParameterException
import java.security.KeyStore
import java.security.KeyStoreException
import java.security.NoSuchAlgorithmException
import java.security.NoSuchProviderException
import java.security.UnrecoverableEntryException
import java.security.cert.CertificateException
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey

// App location key method a from src/sources/defpackage/qme.java.
abstract class qme {
    companion object {
        @JvmStatic
        @Throws(NoSuchAlgorithmException::class, IOException::class, KeyStoreException::class,
            CertificateException::class, NoSuchProviderException::class,
            UnrecoverableEntryException::class, InvalidAlgorithmParameterException::class)
        fun a(): SecretKey {
            val store = KeyStore.getInstance("AndroidKeyStore")
            store.load(null)
            val entry = store.getEntry("pickle.location.wrap", null)
            val secretEntry = entry as? KeyStore.SecretKeyEntry
            if (secretEntry != null) {
                val key = secretEntry.secretKey
                if (key != null) return key
            }
            val generator = KeyGenerator.getInstance("AES", "AndroidKeyStore")
            generator.init(KeyGenParameterSpec.Builder("pickle.location.wrap", 3)
                .setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build())
            return generator.generateKey()!!
        }
    }
}
