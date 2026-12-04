package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class djb {
    public static final djb c = new djb(pne.h(0), pne.h(0));
    public final long a;
    public final long b;

    public djb(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djb)) {
            return false;
        }
        djb djbVar = (djb) obj;
        return olb.a(this.a, djbVar.a) && olb.a(this.b, djbVar.b);
    }

    public final int hashCode() {
        plb[] plbVarArr = olb.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) olb.e(this.a)) + ", restLine=" + ((Object) olb.e(this.b)) + ')';
    }
}
