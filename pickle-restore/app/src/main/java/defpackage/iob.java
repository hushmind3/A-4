package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class iob {
    public final hob a;
    public final String b;
    public final hob c;
    public final boolean d;

    public iob(hob hobVar, String str, hob hobVar2, boolean z) {
        this.a = hobVar;
        this.b = str;
        this.c = hobVar2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iob)) {
            return false;
        }
        iob iobVar = (iob) obj;
        return this.a.equals(iobVar.a) && x16.d(this.b, iobVar.b) && this.c.equals(iobVar.c) && this.d == iobVar.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "GlassVariantValues(fill=" + this.a + ", effect=" + this.b + ", foreground=" + this.c + ", interactive=" + this.d + ")";
    }
}
