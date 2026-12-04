package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class zj2 {
    public final Set a;
    public final Set b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final String f;

    public zj2(Set set, Set set2, boolean z, boolean z2, boolean z3, String str) {
        set.getClass();
        set2.getClass();
        str.getClass();
        this.a = set;
        this.b = set2;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj2)) {
            return false;
        }
        zj2 zj2Var = (zj2) obj;
        return x16.d(this.a, zj2Var.a) && x16.d(this.b, zj2Var.b) && this.c == zj2Var.c && this.d == zj2Var.d && this.e == zj2Var.e && x16.d(this.f, zj2Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + x7b.i(x7b.i(x7b.i((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Context(blockedUserIds=");
        sb.append(this.a);
        sb.append(", expandedBlockedIds=");
        sb.append(this.b);
        sb.append(", directRoom=");
        by8.s(sb, this.c, ", pairRoomMember=", this.d, ", characterPairRoom=");
        sb.append(this.e);
        sb.append(", characterName=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
