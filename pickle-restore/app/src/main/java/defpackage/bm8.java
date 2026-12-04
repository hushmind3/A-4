package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class bm8 {
    public final wl8 a;
    public final ol8 b;

    public bm8() {
        this(null, new ol8());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bm8)) {
            return false;
        }
        bm8 bm8Var = (bm8) obj;
        return x16.d(this.b, bm8Var.b) && x16.d(this.a, bm8Var.a);
    }

    public final int hashCode() {
        wl8 wl8Var = this.a;
        int iHashCode = (wl8Var != null ? wl8Var.hashCode() : 0) * 31;
        ol8 ol8Var = this.b;
        return iHashCode + (ol8Var != null ? ol8Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.a + ", paragraphSyle=" + this.b + ')';
    }

    public bm8(wl8 wl8Var, ol8 ol8Var) {
        this.a = wl8Var;
        this.b = ol8Var;
    }
}
