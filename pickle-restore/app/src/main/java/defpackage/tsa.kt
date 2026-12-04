package defpackage

import java.util.ArrayList
import java.util.List

/**
 * Social friends snapshot payload before local cache replacement.
 */
public final class tsa {
    @JvmField
    public val a: ArrayList<*>?

    @JvmField
    public val b: List<*>?

    @JvmField
    public val c: Boolean

    public constructor(arrayList: ArrayList<*>?, list: List<*>?, rewardGranted: Boolean) {
        this.a = arrayList
        this.b = list
        this.c = rewardGranted
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is tsa) {
            return false
        }
        return this.a!!.equals(other.a) &&
            this.b!!.equals(other.b) &&
            this.c == other.c
    }

    override fun hashCode(): Int {
        val usersHash = this.a!!.hashCode() * 31
        val birthdaysHash = (this.b!!.hashCode() + usersHash) * 31
        return (if (this.c) 1231 else 1237) + birthdaysHash
    }

    override fun toString(): String =
        "SocialFriendsSnapshot(users=$a, birthdays=$b, rewardGranted=$c)"
}
