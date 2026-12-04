package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class t92 {
    public final List a;
    public final boolean b;
    public final boolean c;

    public t92(List list, boolean z, boolean z2) {
        list.getClass();
        this.a = list;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t92)) {
            return false;
        }
        t92 t92Var = (t92) obj;
        return x16.d(this.a, t92Var.a) && this.b == t92Var.b && this.c == t92Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + x7b.i(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatMirrorWindowSlice(entries=");
        sb.append(this.a);
        sb.append(", hasMoreAbove=");
        sb.append(this.b);
        sb.append(", includesLatest=");
        return je3.m(sb, this.c, ")");
    }
}
