package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ui2 {
    public final j72 a;
    public final cz1 b;
    public final int c;

    public ui2(j72 j72Var, cz1 cz1Var, int i) {
        this.a = j72Var;
        this.b = cz1Var;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ui2)) {
            return false;
        }
        ui2 ui2Var = (ui2) obj;
        return this.a.equals(ui2Var.a) && x16.d(this.b, ui2Var.b) && this.c == ui2Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cz1 cz1Var = this.b;
        return Integer.hashCode(this.c) + ((iHashCode + (cz1Var == null ? 0 : cz1Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatRoomListEntry(info=");
        sb.append(this.a);
        sb.append(", lastEntry=");
        sb.append(this.b);
        sb.append(", unreadCount=");
        return ig0.h(this.c, ")", sb);
    }
}
