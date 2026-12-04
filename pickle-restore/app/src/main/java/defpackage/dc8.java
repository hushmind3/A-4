package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class dc8 implements ku {
    public final int a;
    public final int b;
    public final long c;
    public final djb d;
    public final ol8 e;
    public final bp6 f;
    public final int g;
    public final int h;
    public final skb i;

    public dc8(int i, int i2, long j, djb djbVar, ol8 ol8Var, bp6 bp6Var, int i3, int i4, skb skbVar) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = djbVar;
        this.e = ol8Var;
        this.f = bp6Var;
        this.g = i3;
        this.h = i4;
        this.i = skbVar;
        plb[] plbVarArr = olb.b;
        if (olb.a(j, olb.c)) {
            return;
        }
        if (olb.c(j) >= 0.0f) {
            return;
        }
        hu5.c("lineHeight can't be negative (" + olb.c(j) + ')');
    }

    public final dc8 a(dc8 dc8Var) {
        return dc8Var == null ? this : ec8.a(this, dc8Var.a, dc8Var.b, dc8Var.c, dc8Var.d, dc8Var.e, dc8Var.f, dc8Var.g, dc8Var.h, dc8Var.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc8)) {
            return false;
        }
        dc8 dc8Var = (dc8) obj;
        return this.a == dc8Var.a && this.b == dc8Var.b && olb.a(this.c, dc8Var.c) && x16.d(this.d, dc8Var.d) && x16.d(this.e, dc8Var.e) && x16.d(this.f, dc8Var.f) && this.g == dc8Var.g && this.h == dc8Var.h && x16.d(this.i, dc8Var.i);
    }

    public final int hashCode() {
        int iC = qz3.c(this.b, Integer.hashCode(this.a) * 31, 31);
        plb[] plbVarArr = olb.b;
        int iF = je3.f(iC, this.c, 31);
        djb djbVar = this.d;
        int iHashCode = (iF + (djbVar != null ? djbVar.hashCode() : 0)) * 31;
        ol8 ol8Var = this.e;
        int iHashCode2 = (iHashCode + (ol8Var != null ? ol8Var.hashCode() : 0)) * 31;
        bp6 bp6Var = this.f;
        int iC2 = qz3.c(this.h, qz3.c(this.g, (iHashCode2 + (bp6Var != null ? bp6Var.hashCode() : 0)) * 31, 31), 31);
        skb skbVar = this.i;
        return iC2 + (skbVar != null ? skbVar.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) igb.a(this.a)) + ", textDirection=" + ((Object) ohb.a(this.b)) + ", lineHeight=" + ((Object) olb.e(this.c)) + ", textIndent=" + this.d + ", platformStyle=" + this.e + ", lineHeightStyle=" + this.f + ", lineBreak=" + ((Object) uo6.a(this.g)) + ", hyphens=" + ((Object) qm5.a(this.h)) + ", textMotion=" + this.i + ')';
    }

    public dc8(long j, djb djbVar, int i) {
        this(0, 0, (i & 4) != 0 ? olb.c : j, (i & 8) != 0 ? null : djbVar, null, null, 0, 0, null);
    }
}
