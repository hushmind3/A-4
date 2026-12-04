package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ywa implements ku {
    public final bjb a;
    public final long b;
    public final m35 c;
    public final i35 d;
    public final j35 e;
    public final l25 f;
    public final String g;
    public final long h;
    public final sp0 i;
    public final cjb j;
    public final l17 k;
    public final long l;
    public final mhb m;
    public final yia n;
    public final wl8 o;
    public final j94 p;

    public ywa(long j, long j2, m35 m35Var, i35 i35Var, j35 j35Var, l25 l25Var, String str, long j3, sp0 sp0Var, cjb cjbVar, l17 l17Var, long j4, mhb mhbVar, yia yiaVar, int i) {
        this((i & 1) != 0 ? gt2.j : j, (i & 2) != 0 ? olb.c : j2, (i & 4) != 0 ? null : m35Var, (i & 8) != 0 ? null : i35Var, (i & 16) != 0 ? null : j35Var, (i & 32) != 0 ? null : l25Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? olb.c : j3, (i & 256) != 0 ? null : sp0Var, (i & 512) != 0 ? null : cjbVar, (i & 1024) != 0 ? null : l17Var, (i & 2048) != 0 ? gt2.j : j4, (i & 4096) != 0 ? null : mhbVar, (i & 8192) != 0 ? null : yiaVar, (wl8) null);
    }

    public final boolean a(ywa ywaVar) {
        if (this == ywaVar) {
            return true;
        }
        if (!olb.a(this.b, ywaVar.b) || !x16.d(this.c, ywaVar.c) || !x16.d(this.d, ywaVar.d) || !x16.d(this.e, ywaVar.e) || !x16.d(this.f, ywaVar.f) || !x16.d(this.g, ywaVar.g) || !olb.a(this.h, ywaVar.h) || !x16.d(this.i, ywaVar.i) || !x16.d(this.j, ywaVar.j) || !x16.d(this.k, ywaVar.k)) {
            return false;
        }
        long j = ywaVar.l;
        int i = gt2.k;
        return pvb.a(this.l, j) && x16.d(this.o, ywaVar.o);
    }

    public final boolean b(ywa ywaVar) {
        return x16.d(this.a, ywaVar.a) && x16.d(this.m, ywaVar.m) && x16.d(this.n, ywaVar.n) && x16.d(this.p, ywaVar.p);
    }

    public final ywa c(ywa ywaVar) {
        if (ywaVar == null) {
            return this;
        }
        bjb bjbVar = ywaVar.a;
        return zwa.a(this, bjbVar.a(), bjbVar.b(), bjbVar.c(), ywaVar.b, ywaVar.c, ywaVar.d, ywaVar.e, ywaVar.f, ywaVar.g, ywaVar.h, ywaVar.i, ywaVar.j, ywaVar.k, ywaVar.l, ywaVar.m, ywaVar.n, ywaVar.o, ywaVar.p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ywa)) {
            return false;
        }
        ywa ywaVar = (ywa) obj;
        return a(ywaVar) && b(ywaVar);
    }

    public final int hashCode() {
        bjb bjbVar = this.a;
        long jA = bjbVar.a();
        int i = gt2.k;
        int iHashCode = Long.hashCode(jA) * 31;
        m01 m01VarB = bjbVar.b();
        int iHashCode2 = (Float.hashCode(bjbVar.c()) + ((iHashCode + (m01VarB != null ? m01VarB.hashCode() : 0)) * 31)) * 31;
        plb[] plbVarArr = olb.b;
        int iF = je3.f(iHashCode2, this.b, 31);
        m35 m35Var = this.c;
        int i2 = (iF + (m35Var != null ? m35Var.a : 0)) * 31;
        i35 i35Var = this.d;
        int iHashCode3 = (i2 + (i35Var != null ? Integer.hashCode(i35Var.a) : 0)) * 31;
        j35 j35Var = this.e;
        int iHashCode4 = (iHashCode3 + (j35Var != null ? Integer.hashCode(j35Var.a) : 0)) * 31;
        l25 l25Var = this.f;
        int iHashCode5 = (iHashCode4 + (l25Var != null ? l25Var.hashCode() : 0)) * 31;
        String str = this.g;
        int iF2 = je3.f((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, this.h, 31);
        sp0 sp0Var = this.i;
        int iHashCode6 = (iF2 + (sp0Var != null ? Float.hashCode(sp0Var.a) : 0)) * 31;
        cjb cjbVar = this.j;
        int iHashCode7 = (iHashCode6 + (cjbVar != null ? cjbVar.hashCode() : 0)) * 31;
        l17 l17Var = this.k;
        int iF3 = je3.f((iHashCode7 + (l17Var != null ? l17Var.a.hashCode() : 0)) * 31, this.l, 31);
        mhb mhbVar = this.m;
        int i3 = (iF3 + (mhbVar != null ? mhbVar.a : 0)) * 31;
        yia yiaVar = this.n;
        int iHashCode8 = (i3 + (yiaVar != null ? yiaVar.hashCode() : 0)) * 31;
        wl8 wl8Var = this.o;
        int iHashCode9 = (iHashCode8 + (wl8Var != null ? wl8Var.hashCode() : 0)) * 31;
        j94 j94Var = this.p;
        return iHashCode9 + (j94Var != null ? j94Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        bjb bjbVar = this.a;
        sb.append((Object) gt2.i(bjbVar.a()));
        sb.append(", brush=");
        sb.append(bjbVar.b());
        sb.append(", alpha=");
        sb.append(bjbVar.c());
        sb.append(", fontSize=");
        sb.append((Object) olb.e(this.b));
        sb.append(", fontWeight=");
        sb.append(this.c);
        sb.append(", fontStyle=");
        sb.append(this.d);
        sb.append(", fontSynthesis=");
        sb.append(this.e);
        sb.append(", fontFamily=");
        sb.append(this.f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.g);
        sb.append(", letterSpacing=");
        sb.append((Object) olb.e(this.h));
        sb.append(", baselineShift=");
        sb.append(this.i);
        sb.append(", textGeometricTransform=");
        sb.append(this.j);
        sb.append(", localeList=");
        sb.append(this.k);
        sb.append(", background=");
        xf6.m(this.l, ", textDecoration=", sb);
        sb.append(this.m);
        sb.append(", shadow=");
        sb.append(this.n);
        sb.append(", platformStyle=");
        sb.append(this.o);
        sb.append(", drawStyle=");
        sb.append(this.p);
        sb.append(')');
        return sb.toString();
    }

    public ywa(bjb bjbVar, long j, m35 m35Var, i35 i35Var, j35 j35Var, l25 l25Var, String str, long j2, sp0 sp0Var, cjb cjbVar, l17 l17Var, long j3, mhb mhbVar, yia yiaVar, wl8 wl8Var, j94 j94Var) {
        this.a = bjbVar;
        this.b = j;
        this.c = m35Var;
        this.d = i35Var;
        this.e = j35Var;
        this.f = l25Var;
        this.g = str;
        this.h = j2;
        this.i = sp0Var;
        this.j = cjbVar;
        this.k = l17Var;
        this.l = j3;
        this.m = mhbVar;
        this.n = yiaVar;
        this.o = wl8Var;
        this.p = j94Var;
    }

    public ywa(long j, long j2, m35 m35Var, i35 i35Var, j35 j35Var, l25 l25Var, String str, long j3, sp0 sp0Var, cjb cjbVar, l17 l17Var, long j4, mhb mhbVar, yia yiaVar, wl8 wl8Var) {
        bjb vt2Var;
        if (j != 16) {
            vt2Var = new vt2(j);
        } else {
            vt2Var = ajb.a;
        }
        this(vt2Var, j2, m35Var, i35Var, j35Var, l25Var, str, j3, sp0Var, cjbVar, l17Var, j4, mhbVar, yiaVar, wl8Var, null);
    }
}
