package defpackage

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Original j2b.java / h2b serializer: StoredRecords.
 * Both wire fields are OPTIONAL, nullable, and default to null.
 * A missing field and an explicitly null field have the same restored value.
 */
@Serializable
@SerialName("com.pickle.client.app.auth.StoredRecords")
class j2b(
    @SerialName("keyTicket") @JvmField val a: fc6? = null,
    @SerialName("rejection") @JvmField val b: nm4? = null
) {
    /** R8 Kotlin default-argument constructor preserved for existing call sites. */
    constructor(ticket: fc6?, mask: Int) : this(
        if ((mask and 1) != 0) null else ticket,
        null
    )

    companion object {
        /** Original j2b.a copy-mask semantics; 1 preserves keyTicket, 2 preserves rejection. */
        @JvmStatic
        fun a(original: j2b, ticket: fc6?, rejection: nm4?, mask: Int): j2b = j2b(
            if ((mask and 1) != 0) original.a else ticket,
            if ((mask and 2) != 0) original.b else rejection
        )
    }

    override fun equals(other: Any?): Boolean =
        this === other || (other is j2b && a == other.a && b == other.b)

    override fun hashCode(): Int = (a?.hashCode() ?: 0) * 31 + (b?.hashCode() ?: 0)

    override fun toString(): String = "StoredRecords(keyTicket=$a, rejection=$b)"
}
