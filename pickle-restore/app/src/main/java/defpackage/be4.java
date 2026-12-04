package defpackage;

import java.math.BigInteger;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class be4 {
    public static final l3f[] f = new l3f[0];
    public final jd4 a;
    public final l3f b;
    public final l3f c;
    public final l3f[] d;
    public Hashtable e;

    /* JADX WARN: Illegal instructions before constructor call */
    public be4(jd4 jd4Var, l3f l3fVar, l3f l3fVar2) {
        l3f[] l3fVarArr;
        int i = jd4Var == null ? 0 : jd4Var.f;
        if (i == 0 || i == 5) {
            l3fVarArr = f;
        } else {
            l3f l3fVarJ = jd4Var.j(zc4.u);
            if (i == 1 || i == 2) {
                l3fVarArr = new l3f[]{l3fVarJ};
            } else if (i == 3) {
                l3fVarArr = new l3f[]{l3fVarJ, l3fVarJ, l3fVarJ};
            } else if (i != 4) {
                if (i != 6) {
                    in3.n("unknown coordinate system");
                    throw null;
                }
                l3fVarArr = new l3f[]{l3fVarJ};
            } else {
                l3fVarArr = new l3f[]{l3fVarJ, jd4Var.b};
            }
        }
        this(jd4Var, l3fVar, l3fVar2, l3fVarArr);
    }

    public abstract be4 a(be4 be4Var);

    public final void b() {
        if (j()) {
            return;
        }
        in3.j("point not in normal form");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0076 A[RETURN] */
    public final boolean c(be4 be4Var) {
        if (be4Var != null) {
            jd4 jd4Var = be4Var.a;
            jd4 jd4Var2 = this.a;
            boolean z = jd4Var2 == null;
            boolean z2 = jd4Var == null;
            boolean zI = i();
            boolean zI2 = be4Var.i();
            if (zI || zI2) {
                if (zI && zI2 && (z || z2 || jd4Var2.i(jd4Var))) {
                    return true;
                }
            } else if (!z || !z2) {
                if (z) {
                    be4Var = be4Var.l();
                } else if (z2) {
                    this = l();
                } else if (jd4Var2.i(jd4Var)) {
                    be4[] be4VarArr = {this, jd4Var2.n(be4Var)};
                    jd4Var2.p(be4VarArr, 0, 2, null);
                    be4 be4Var2 = be4VarArr[0];
                    be4Var = be4VarArr[1];
                    this = be4Var2;
                }
                if (!this.b.equals(be4Var.b) && this.f().equals(be4Var.f())) {
                    return true;
                }
            } else if (!this.b.equals(be4Var.b)) {
            }
        }
        return false;
    }

    public final int d() {
        jd4 jd4Var = this.a;
        if (jd4Var == null) {
            return 0;
        }
        return jd4Var.f;
    }

    public final byte[] e() {
        int iS;
        if (i()) {
            return new byte[1];
        }
        if (i()) {
            iS = 1;
        } else {
            iS = f().s() + this.b.s() + 1;
        }
        byte[] bArr = new byte[iS];
        if (i()) {
            bArr[0] = 0;
            return bArr;
        }
        be4 be4VarL = l();
        l3f l3fVar = be4VarL.b;
        l3f l3fVarF = be4VarL.f();
        bArr[0] = 4;
        l3fVar.r(bArr, 1);
        l3fVarF.r(bArr, l3fVar.s() + 1);
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof be4) {
            return c((be4) obj);
        }
        return false;
    }

    public l3f f() {
        return this.c;
    }

    public l3f g() {
        l3f[] l3fVarArr = this.d;
        if (l3fVarArr.length <= 0) {
            return null;
        }
        return l3fVarArr[0];
    }

    public final boolean h(boolean z, boolean z2) {
        if (i()) {
            return true;
        }
        xd4 xd4Var = new xd4();
        xd4Var.a = z;
        xd4Var.b = z2;
        xd4Var.c = this;
        return !((n2c) this.a.q(this, "bc_validity", xd4Var)).a;
    }

    public final int hashCode() {
        jd4 jd4Var = this.a;
        int i = jd4Var == null ? 0 : ~jd4Var.hashCode();
        if (i()) {
            return i;
        }
        be4 be4VarL = l();
        return (be4VarL.f().hashCode() * 257) ^ (i ^ (be4VarL.b.hashCode() * 17));
    }

    public final boolean i() {
        if (this.b == null || this.c == null) {
            return true;
        }
        l3f[] l3fVarArr = this.d;
        return l3fVarArr.length > 0 && l3fVarArr[0].y();
    }

    public final boolean j() {
        int iD = d();
        return iD == 0 || iD == 5 || i() || this.d[0].w();
    }

    public abstract be4 k();

    public final be4 l() {
        int iD;
        if (i() || (iD = d()) == 0 || iD == 5) {
            return this;
        }
        l3f l3fVarG = g();
        if (l3fVarG.w()) {
            return this;
        }
        jd4 jd4Var = this.a;
        if (jd4Var != null) {
            l3f l3fVarR = jd4Var.r(lh3.b());
            return m(l3fVarG.B(l3fVarR).v().B(l3fVarR));
        }
        in3.j("Detached points must be in affine coordinates");
        return null;
    }

    public final be4 m(l3f l3fVar) {
        int iD = d();
        l3f l3fVar2 = this.c;
        l3f l3fVar3 = this.b;
        jd4 jd4Var = this.a;
        if (iD != 1) {
            if (iD == 2 || iD == 3 || iD == 4) {
                l3f l3fVarM = l3fVar.M();
                return jd4Var.e(l3fVar3.B(l3fVarM), l3fVar2.B(l3fVarM.B(l3fVar)));
            }
            if (iD != 6) {
                in3.j("not a projective coordinate system");
                return null;
            }
        }
        return jd4Var.e(l3fVar3.B(l3fVar), l3fVar2.B(l3fVar));
    }

    public abstract boolean n();

    public boolean o() {
        BigInteger bigInteger;
        BigInteger bigInteger2 = zc4.u;
        jd4 jd4Var = this.a;
        if (!bigInteger2.equals(jd4Var.e) && (bigInteger = jd4Var.d) != null) {
            BigInteger bigIntegerAbs = bigInteger.abs();
            be4 be4VarM = jd4Var.m();
            int iBitLength = bigIntegerAbs.bitLength();
            if (iBitLength > 0) {
                if (bigIntegerAbs.testBit(0)) {
                    be4VarM = this;
                }
                for (int i = 1; i < iBitLength; i++) {
                    this = this.u();
                    if (bigIntegerAbs.testBit(i)) {
                        be4VarM = be4VarM.a(this);
                    }
                }
            }
            if (bigInteger.signum() < 0) {
                be4VarM = be4VarM.k();
            }
            if (!be4VarM.i()) {
                return false;
            }
        }
        return true;
    }

    public be4 p(l3f l3fVar) {
        if (i()) {
            return this;
        }
        return this.a.f(this.b.B(l3fVar), this.c, this.d);
    }

    public be4 q(l3f l3fVar) {
        if (i()) {
            return this;
        }
        return this.a.f(this.b, this.c.B(l3fVar), this.d);
    }

    public abstract be4 r(be4 be4Var);

    public be4 s() {
        return v(this);
    }

    public be4 t(int i) {
        if (i < 0) {
            in3.n("'e' cannot be negative");
            return null;
        }
        while (true) {
            i--;
            if (i < 0) {
                return this;
            }
            this = this.u();
        }
    }

    public final String toString() {
        if (i()) {
            return "INF";
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.b);
        sb.append(',');
        sb.append(this.c);
        int i = 0;
        while (true) {
            l3f[] l3fVarArr = this.d;
            if (i >= l3fVarArr.length) {
                sb.append(')');
                return sb.toString();
            }
            sb.append(',');
            sb.append(l3fVarArr[i]);
            i++;
        }
    }

    public abstract be4 u();

    public abstract be4 v(be4 be4Var);

    public be4(jd4 jd4Var, l3f l3fVar, l3f l3fVar2, l3f[] l3fVarArr) {
        this.e = null;
        this.a = jd4Var;
        this.b = l3fVar;
        this.c = l3fVar2;
        this.d = l3fVarArr;
    }
}
