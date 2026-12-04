package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class pd {
    public static final List b = at2.k(new pd(0), new pd(1), new pd(2), new pd(3), new pd(4), new pd(5), new pd(6));
    public final int a;

    public /* synthetic */ pd(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pd) {
            return this.a == ((pd) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return x7b.m(')', this.a, "AeMode(value=");
    }
}
