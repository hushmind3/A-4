package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class r43 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public r43(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r43)) {
            return false;
        }
        r43 r43Var = (r43) obj;
        return this.a == r43Var.a && this.b == r43Var.b && this.c == r43Var.c && this.d == r43Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + x7b.i(x7b.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "FirstReplyInputs(replied=" + this.a + ", typingVisible=" + this.b + ", announcedRowsPending=" + this.c + ", firstMeeting=" + this.d + ")";
    }
}
