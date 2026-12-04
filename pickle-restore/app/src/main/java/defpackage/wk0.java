package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class wk0 {
    public static final List b = at2.k(new wk0(0), new wk0(1), new wk0(6), new wk0(5), new wk0(2), new wk0(3), new wk0(8), new wk0(7));
    public final int a;

    public /* synthetic */ wk0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wk0) {
            return this.a == ((wk0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return x7b.m(')', this.a, "AwbMode(value=");
    }
}
