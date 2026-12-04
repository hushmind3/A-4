package defpackage

// Original src/sources/defpackage/kva.java: SocialProfileState.
data class kva(
    @JvmField val a: String,
    @JvmField val b: qd2?,
    @JvmField val c: String,
    @JvmField val d: String,
    @JvmField val e: String,
    @JvmField val f: String,
    @JvmField val g: String,
    @JvmField val h: Boolean,
    @JvmField val i: Boolean
) {
    override fun toString(): String =
        "SocialProfileState(userId=$a, profile=$b, fetchedRelationship=$c, fetchedCharacterChat=$d, fetchedChatState=$e, fetchedChatRoomId=$f, fetchedChatRole=$g, loaded=$h, missing=$i)"

    companion object {
        /**
         * Original R8-visible copy ABI: `a(Lkva;Lqd2;String;String;String;String;String;ZI)Lkva;`.
         * Mask bit 0x1 belonged to the removed `a` argument; 0x80 folds `loaded` to true.
         */
        @JvmStatic
        fun a(
            self: kva,
            profile: qd2?,
            fetchedRelationship: String?,
            fetchedCharacterChat: String?,
            fetchedChatState: String?,
            fetchedChatRoomId: String?,
            fetchedChatRole: String?,
            missing: Boolean,
            mask: Int
        ): kva {
            val first = self.a
            val second = if ((mask and 0x2) != 0) self.b else profile
            val third = if ((mask and 0x4) != 0) self.c else fetchedRelationship
            val fourth = if ((mask and 0x8) != 0) self.d else fetchedCharacterChat
            val fifth = if ((mask and 0x10) != 0) self.e else fetchedChatState
            val sixth = if ((mask and 0x20) != 0) self.f else fetchedChatRoomId
            val seventh = if ((mask and 0x40) != 0) self.g else fetchedChatRole
            val eighth = if ((mask and 0x80) != 0) self.h else true
            val ninth = if ((mask and 0x100) != 0) self.i else missing
            return kva(first, second, third!!, fourth!!, fifth!!, sixth!!, seventh!!, eighth, ninth)
        }
    }
}
