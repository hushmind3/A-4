package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class mlb {
    public static final mlb d = new mlb(0, 0, null, null, null, 0, 0, 0, null, null, 0, 16777215);
    public final ywa a;
    public final dc8 b;
    public final bm8 c;

    /* JADX WARN: Illegal instructions before constructor call */
    public mlb(long j, long j2, m35 m35Var, l25 l25Var, String str, long j3, int i, long j4, bm8 bm8Var, bp6 bp6Var, int i2, int i3) {
        long j5 = (i3 & 1) != 0 ? gt2.j : j;
        long j6 = (i3 & 2) != 0 ? olb.c : j2;
        m35 m35Var2 = (i3 & 4) != 0 ? null : m35Var;
        l25 l25Var2 = (i3 & 32) != 0 ? null : l25Var;
        String str2 = (i3 & 64) != 0 ? null : str;
        long j7 = (i3 & 128) != 0 ? olb.c : j3;
        long j8 = gt2.j;
        int i4 = (32768 & i3) != 0 ? 0 : i;
        long j9 = (131072 & i3) != 0 ? olb.c : j4;
        bm8 bm8Var2 = (524288 & i3) != 0 ? null : bm8Var;
        bp6 bp6Var2 = (1048576 & i3) != 0 ? null : bp6Var;
        int i5 = (i3 & 2097152) != 0 ? 0 : i2;
        bm8 bm8Var3 = bm8Var2;
        this(new ywa(j5, j6, m35Var2, (i35) null, (j35) null, l25Var2, str2, j7, (sp0) null, (cjb) null, (l17) null, j8, (mhb) null, (yia) null, bm8Var2 != null ? bm8Var2.a : null), new dc8(i4, 0, j9, null, bm8Var3 != null ? bm8Var3.b : null, bp6Var2, i5, 0, null), bm8Var3);
    }

    public static mlb a(mlb mlbVar, long j, long j2, m35 m35Var, l25 l25Var, String str, long j3, int i, long j4, bm8 bm8Var, bp6 bp6Var, int i2) {
        bjb vt2Var;
        long jA = (i2 & 1) != 0 ? mlbVar.a.a.a() : j;
        long j5 = (i2 & 2) != 0 ? mlbVar.a.b : j2;
        m35 m35Var2 = (i2 & 4) != 0 ? mlbVar.a.c : m35Var;
        ywa ywaVar = mlbVar.a;
        i35 i35Var = ywaVar.d;
        j35 j35Var = ywaVar.e;
        l25 l25Var2 = (i2 & 32) != 0 ? ywaVar.f : l25Var;
        String str2 = (i2 & 64) != 0 ? ywaVar.g : str;
        long j6 = (i2 & 128) != 0 ? ywaVar.h : j3;
        sp0 sp0Var = ywaVar.i;
        cjb cjbVar = ywaVar.j;
        l17 l17Var = ywaVar.k;
        long j7 = ywaVar.l;
        mhb mhbVar = ywaVar.m;
        yia yiaVar = ywaVar.n;
        j94 j94Var = ywaVar.p;
        int i3 = (i2 & 32768) != 0 ? mlbVar.b.a : i;
        dc8 dc8Var = mlbVar.b;
        int i4 = dc8Var.b;
        long j8 = (i2 & 131072) != 0 ? dc8Var.c : j4;
        djb djbVar = dc8Var.d;
        bm8 bm8Var2 = (i2 & 524288) != 0 ? mlbVar.c : bm8Var;
        bp6 bp6Var2 = (i2 & 1048576) != 0 ? dc8Var.f : bp6Var;
        int i5 = dc8Var.g;
        int i6 = dc8Var.h;
        skb skbVar = dc8Var.i;
        long jA2 = ywaVar.a.a();
        int i7 = gt2.k;
        if (pvb.a(jA, jA2)) {
            vt2Var = ywaVar.a;
        } else {
            vt2Var = jA != 16 ? new vt2(jA) : ajb.a;
        }
        return new mlb(new ywa(vt2Var, j5, m35Var2, i35Var, j35Var, l25Var2, str2, j6, sp0Var, cjbVar, l17Var, j7, mhbVar, yiaVar, bm8Var2 != null ? bm8Var2.a : null, j94Var), new dc8(i3, i4, j8, djbVar, bm8Var2 != null ? bm8Var2.b : null, bp6Var2, i5, i6, skbVar), bm8Var2);
    }

    public static mlb e(mlb mlbVar, long j, long j2, m35 m35Var, l25 l25Var, long j3, int i, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? olb.c : j2;
        m35 m35Var2 = (i2 & 4) != 0 ? null : m35Var;
        l25 l25Var2 = (i2 & 32) != 0 ? null : l25Var;
        long j6 = (i2 & 128) != 0 ? olb.c : j3;
        long j7 = gt2.j;
        int i3 = (32768 & i2) != 0 ? 0 : i;
        long j8 = (i2 & 131072) != 0 ? olb.c : j4;
        ywa ywaVarA = zwa.a(mlbVar.a, j, null, Float.NaN, j5, m35Var2, null, null, l25Var2, null, j6, null, null, null, j7, null, null, null, null);
        dc8 dc8VarA = ec8.a(mlbVar.b, i3, 0, j8, null, null, null, 0, 0, null);
        return (mlbVar.a == ywaVarA && mlbVar.b == dc8VarA) ? mlbVar : new mlb(ywaVarA, dc8VarA);
    }

    public final long b() {
        return this.a.a.a();
    }

    public final boolean c(mlb mlbVar) {
        if (this != mlbVar) {
            return x16.d(this.b, mlbVar.b) && this.a.a(mlbVar.a);
        }
        return true;
    }

    public final mlb d(mlb mlbVar) {
        return (mlbVar == null || mlbVar.equals(d)) ? this : new mlb(this.a.c(mlbVar.a), this.b.a(mlbVar.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mlb)) {
            return false;
        }
        mlb mlbVar = (mlb) obj;
        return x16.d(this.a, mlbVar.a) && x16.d(this.b, mlbVar.b) && x16.d(this.c, mlbVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        bm8 bm8Var = this.c;
        return iHashCode + (bm8Var != null ? bm8Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) gt2.i(b()));
        sb.append(", brush=");
        ywa ywaVar = this.a;
        sb.append(ywaVar.a.b());
        sb.append(", alpha=");
        sb.append(ywaVar.a.c());
        sb.append(", fontSize=");
        sb.append((Object) olb.e(ywaVar.b));
        sb.append(", fontWeight=");
        sb.append(ywaVar.c);
        sb.append(", fontStyle=");
        sb.append(ywaVar.d);
        sb.append(", fontSynthesis=");
        sb.append(ywaVar.e);
        sb.append(", fontFamily=");
        sb.append(ywaVar.f);
        sb.append(", fontFeatureSettings=");
        sb.append(ywaVar.g);
        sb.append(", letterSpacing=");
        sb.append((Object) olb.e(ywaVar.h));
        sb.append(", baselineShift=");
        sb.append(ywaVar.i);
        sb.append(", textGeometricTransform=");
        sb.append(ywaVar.j);
        sb.append(", localeList=");
        sb.append(ywaVar.k);
        sb.append(", background=");
        xf6.m(ywaVar.l, ", textDecoration=", sb);
        sb.append(ywaVar.m);
        sb.append(", shadow=");
        sb.append(ywaVar.n);
        sb.append(", drawStyle=");
        sb.append(ywaVar.p);
        sb.append(", textAlign=");
        dc8 dc8Var = this.b;
        sb.append((Object) igb.a(dc8Var.a));
        sb.append(", textDirection=");
        sb.append((Object) ohb.a(dc8Var.b));
        sb.append(", lineHeight=");
        sb.append((Object) olb.e(dc8Var.c));
        sb.append(", textIndent=");
        sb.append(dc8Var.d);
        sb.append(", platformStyle=");
        sb.append(this.c);
        sb.append(", lineHeightStyle=");
        sb.append(dc8Var.f);
        sb.append(", lineBreak=");
        sb.append((Object) uo6.a(dc8Var.g));
        sb.append(", hyphens=");
        sb.append((Object) qm5.a(dc8Var.h));
        sb.append(", textMotion=");
        sb.append(dc8Var.i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public mlb(ywa ywaVar, dc8 dc8Var) {
        wl8 wl8Var = ywaVar.o;
        ol8 ol8Var = dc8Var.e;
        this(ywaVar, dc8Var, (wl8Var == null && ol8Var == null) ? null : new bm8(wl8Var, ol8Var));
    }

    public mlb(ywa ywaVar, dc8 dc8Var, bm8 bm8Var) {
        this.a = ywaVar;
        this.b = dc8Var;
        this.c = bm8Var;
    }
}
