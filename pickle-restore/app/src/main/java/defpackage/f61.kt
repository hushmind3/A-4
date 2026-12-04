package defpackage

import android.net.Uri
import android.telecom.PhoneAccountHandle
import java.util.Objects

/**
 * Android Telecom CallAttributes input for an outgoing audio call.
 */
public final class f61 {
    @JvmField
    public val a: String?

    @JvmField
    public val b: Uri?

    @JvmField
    public var c: PhoneAccountHandle? = null

    public constructor(uri: Uri?, str: String?) {
        this.a = str
        this.b = uri
    }

    override fun equals(other: Any?): Boolean {
        if (other !is f61) {
            return false
        }
        return this.a!!.equals(other.a) && this.b!!.equals(other.b)
    }

    override fun hashCode(): Int = Objects.hash(this.a, this.b, 2, 1, 2)

    override fun toString(): String {
        val out = StringBuilder("CallAttributes(displayName=[")
        out.append(this.a)
        out.append("], address=[")
        out.append(this.b)
        out.append("], direction=[")
        out.append("Outgoing")
        out.append("], callType=[")
        out.append("Audio")
        out.append("], capabilities=[")
        val capabilities = StringBuilder("[")
        // p1c.p(flag, mask) == (mask and flag) == flag in source.
        val mask = 2
        if ((mask and 2) == 2) {
            capabilities.append("SetInactive")
        }
        if ((mask and 4) == 4) {
            capabilities.append(", Stream")
        }
        if ((mask and 8) == 8) {
            capabilities.append(", Transfer")
        }
        capabilities.append("])")
        out.append(capabilities.toString())
        out.append("])")
        return out.toString()
    }
}
