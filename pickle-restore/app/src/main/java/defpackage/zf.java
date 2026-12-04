package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class zf {
    public static final List b = at2.k(new zf(0), new zf(1), new zf(2), new zf(3), new zf(4), new zf(5));
    public final int a;

    public /* synthetic */ zf(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zf) {
            return this.a == ((zf) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return x7b.m(')', this.a, "AfMode(value=");
    }
}
