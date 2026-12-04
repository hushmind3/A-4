package defpackage

/**
 * Original src/sources/defpackage/cv5.java, app-owned part only.
 *
 * The original is an R8 dispatcher with CameraX/Media3/Glide/LiveKit/Compose
 * cases. Only the synthetic holder constructor used by app code is restored:
 * PickleApplication stores itself with case 11, PickleMessagingService reads
 * field b, and tea/dha use the same holder with other case numbers.
 */
class cv5(
    obj: Any?,
    @JvmField
    val a: Int,
) {
    @JvmField
    var b: Any? = obj
}
