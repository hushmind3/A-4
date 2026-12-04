package defpackage

import java.io.File
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Original: src/sources/defpackage/fo5.java (classes.dex) and
 * apktool/smali/fo5.smali.
 *
 * R8 merged several unrelated classes into fo5. Only the app-owned portrait
 * disk store is restored here; the rest of the merged class (RecyclerView
 * observers, BouncyCastle Dilithium/RSA, Firebase NotificationParams, CameraX
 * PreviewView, LiveKit encoder, Coil StreamEncoder, AutofillManager) is
 * library code and is not ported.
 *
 * The [a] field is a File at runtime; o10 creates the instances as
 * `new fo5(new File(cacheDir, "remote-images"))`. It stays erased to Any
 * because aia.java reuses the same merged class as a callback holder and
 * assigns a mz9 to this field.
 *
 * Restored members: `fo5(Object)`, `J`, `M`, `S`, `T`, `U`, `o` and `a`.
 * Java bodies: all present. `J`/`U`/`o` declare NoSuchAlgorithmException in
 * the original; `M`/`S`/`T` are the suspend variants that ran on pq3.c
 * (Dispatchers.IO) through qce.g.
 */
class fo5(
    @JvmField var a: Any,
) {
    /** Original o: SHA-256 of the UTF-8 key, hex-encoded, under the root dir. */
    @Throws(NoSuchAlgorithmException::class)
    fun o(str: String): File {
        val root = a as File
        val digest = MessageDigest.getInstance("SHA-256")
        val hash = digest.digest(str.toByteArray(Charsets.UTF_8))
        val name = hash.joinToString(separator = "") { String.format("%02x", it) }
        return File(root, name)
    }

    /** Original J: read the cached bytes and touch the file; any error -> null. */
    @Throws(NoSuchAlgorithmException::class)
    fun J(str: String): ByteArray? {
        val file = o(str)
        val bytes = try {
            file.readBytes()
        } catch (th: Throwable) {
            null
        }
        if (bytes == null) return null
        file.setLastModified(System.currentTimeMillis())
        return bytes
    }

    /** Original M: delete one cached file on Dispatchers.IO. */
    suspend fun M(str: String) {
        withContext(Dispatchers.IO) {
            o(str).delete()
        }
    }

    /** Original S: delete the whole cache directory on Dispatchers.IO. */
    suspend fun S() {
        withContext(Dispatchers.IO) {
            (a as File).deleteRecursively()
        }
    }

    /** Original T: write bytes through the IO dispatcher. */
    suspend fun T(str: String, bArr: ByteArray) {
        withContext(Dispatchers.IO) {
            U(bArr, str)
        }
    }

    /** Original U: write to a .tmp sibling, then rename over the target. */
    @Throws(NoSuchAlgorithmException::class)
    fun U(bArr: ByteArray, str: String) {
        val root = a as File
        root.mkdirs()
        val target = o(str)
        val tmp = File(root, target.name + ".tmp")
        try {
            tmp.writeBytes(bArr)
            if (!tmp.renameTo(target)) {
                target.delete()
                tmp.renameTo(target)
            }
        } catch (_: Throwable) {
        }
        tmp.delete()
    }
}
