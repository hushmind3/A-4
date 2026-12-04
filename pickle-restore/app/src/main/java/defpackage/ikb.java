package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ikb {
    public final ou a;
    public final mlb b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final jz3 g;
    public final ig6 h;
    public final k25 i;
    public final long j;

    public ikb(ou ouVar, mlb mlbVar, List list, int i, boolean z, int i2, jz3 jz3Var, ig6 ig6Var, k25 k25Var, long j) {
        this.a = ouVar;
        this.b = mlbVar;
        this.c = list;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = jz3Var;
        this.h = ig6Var;
        this.i = k25Var;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ikb)) {
            return false;
        }
        ikb ikbVar = (ikb) obj;
        return x16.d(this.a, ikbVar.a) && x16.d(this.b, ikbVar.b) && x16.d(this.c, ikbVar.c) && this.d == ikbVar.d && this.e == ikbVar.e && this.f == ikbVar.f && x16.d(this.g, ikbVar.g) && this.h == ikbVar.h && x16.d(this.i, ikbVar.i) && fa3.b(this.j, ikbVar.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + qz3.c(this.f, x7b.i((ig0.b(by8.f(this.b, this.a.hashCode() * 31, 31), 31, this.c) + this.d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.a) + ", style=" + this.b + ", placeholders=" + this.c + ", maxLines=" + this.d + ", softWrap=" + this.e + ", overflow=" + ((Object) qme.b(this.f)) + ", density=" + this.g + ", layoutDirection=" + this.h + ", fontFamilyResolver=" + this.i + ", constraints=" + ((Object) fa3.l(this.j)) + ')';
    }
}
