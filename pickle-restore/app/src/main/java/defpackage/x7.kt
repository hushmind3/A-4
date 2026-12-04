package defpackage

data class x7(
    @JvmField val a: Int?,
    @JvmField val b: Long?,
    @JvmField val c: u7?,
    @JvmField val d: u38,
    @JvmField val e: String?,
    @JvmField val f: String?,
    @JvmField val g: Boolean,
    @JvmField val h: List<*>,
    @JvmField val i: String?,
    @JvmField val j: String?,
    @JvmField val k: String?,
    @JvmField val l: Boolean
) {
    companion object {
        @JvmStatic fun a(
            old: x7, num: Int?, lineage: Long?, entry: u7?, facts: u38?,
            market: String?, room: String?, failed: Boolean, submissions: List<*>?,
            display: String?, birthday: String?, character: String?, mask: Int
        ): x7 = x7(
            if (mask and 1 != 0) old.a else num,
            if (mask and 2 != 0) old.b else lineage,
            if (mask and 4 != 0) old.c else entry,
            if (mask and 8 != 0) old.d else facts!!,
            if (mask and 16 != 0) old.e else market,
            if (mask and 32 != 0) old.f else room,
            if (mask and 64 != 0) old.g else failed,
            if (mask and 128 != 0) old.h else submissions!!,
            if (mask and 256 != 0) old.i else display,
            if (mask and 512 != 0) old.j else birthday,
            if (mask and 1024 != 0) old.k else character,
            if (mask and 2048 != 0) old.l else true
        )
    }
    override fun hashCode(): Int {
        var result = a?.hashCode() ?: 0
        for (value in arrayOf<Any?>(b,c,d,e,f,g,h,i,j,k,l))
            result = 31 * result + (value?.hashCode() ?: 0)
        return result
    }
    override fun toString() =
        "State(accountRev=$a, accountLineage=$b, entry=$c, facts=$d, market=$e, characterRoomId=$f, startReadFailed=$g, submissions=$h, confirmedDisplayName=$i, confirmedBirthday=$j, confirmedCharacterName=$k, ended=$l)"
}
