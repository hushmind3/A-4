package defpackage

import java.net.URI
import kotlin.NoWhenBranchMatchedException

/**
 * Original src/sources/defpackage/zq1.java: the parsed deep-link target carried
 * into c73.u. Kotlin default arguments reproduce the original synthetic
 * constructor mask for id/revision/anchor.
 *
 * equals/hashCode/toString are the original data-class implementations. The
 * original R8 output had copy/componentN removed; they are not re-added.
 */
class zq1(
    @JvmField val a: yq1,
    @JvmField val b: String,
    @JvmField val c: String? = null,
    @JvmField val d: Integer? = null,
    @JvmField val e: Integer? = null,
) {
    companion object {
        /** Original zq1.f: UUID regex (pha.l0 / kotlin.text.Regex). */
        @JvmField
        val f: Regex = pha.l0
    }

    /** Original zq1.a: user-facing label for this reference kind. */
    fun a(): String = when (a) {
        yq1.PROFILE_DRAFT -> "Profile draft"
        yq1.USER -> "Profile"
        yq1.WORLD -> "World"
        yq1.CHAT -> "Conversation"
        yq1.FRIENDS -> {
            val rawPath = try {
                URI(b).rawPath ?: ""
            } catch (t: Throwable) {
                ""
            }
            if (rawPath == "/requests") "See requests" else "Add friends"
        }
        yq1.SHARING -> "Sharing settings"
        yq1.CALL -> "Let's talk"
        else -> throw NoWhenBranchMatchedException()
    }

    /** Original zq1.b: whether the reference denotes an app-owned surface. */
    fun b(): Boolean {
        return a == yq1.CHAT || a == yq1.WORLD || (a == yq1.SHARING && c != null)
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is zq1) {
            return false
        }
        return a == other.a && b == other.b && c == other.c && d == other.d && e == other.e
    }

    override fun hashCode(): Int {
        var result = (b.hashCode() + a.hashCode() * 31) * 31
        result = (result + (c?.hashCode() ?: 0)) * 31
        result = (result + (d?.hashCode() ?: 0)) * 31
        return result + (e?.hashCode() ?: 0)
    }

    override fun toString(): String =
        "ChatAppReference(kind=$a, url=$b, id=$c, revision=$d, anchor=$e)"
}
