package defpackage

import android.content.Context
import io.michaelrocks.libphonenumber.android.PhoneNumberUtil
import io.michaelrocks.libphonenumber.android.PhoneNumberUtil.PhoneNumberType

// Direct transcription of fd.java. b1 case 2 calls PhoneNumberUtil.createInstance(applicationContext).
class fd(@JvmField val a: Context?) {
    @JvmField
    val b: Lazy<PhoneNumberUtil> = lazy { PhoneNumberUtil.createInstance(a!!.applicationContext) }

    fun a(str: String?, str2: String?, label: lsa?): vb8 {
        val kind = try {
            val util = b.value
            val parser = b.value
            val region = if (str2!!.isEmpty()) "ZZ" else str2
            util.getNumberType(parser.parse(str, region))
        } catch (_: Throwable) {
            null
        }
        return vb8(
            !(label == lsa.e || label == lsa.f || (kind != null && d.contains(kind))),
            kind == PhoneNumberType.MOBILE,
        )
    }

    companion object {
        @JvmField val c = listOf(
            "vnd.android.cursor.item/phone_v2", "vnd.android.cursor.item/name",
            "vnd.android.cursor.item/nickname", "vnd.android.cursor.item/organization",
            "vnd.android.cursor.item/email_v2", "vnd.android.cursor.item/postal-address_v2",
            "vnd.android.cursor.item/contact_event", "vnd.android.cursor.item/relation",
            "vnd.android.cursor.item/im", "vnd.android.cursor.item/website",
        )
        @JvmField val d = setOf(
            PhoneNumberType.FIXED_LINE, PhoneNumberType.TOLL_FREE, PhoneNumberType.PREMIUM_RATE,
            PhoneNumberType.SHARED_COST, PhoneNumberType.PAGER, PhoneNumberType.VOICEMAIL,
            PhoneNumberType.UAN,
        )
    }
}
