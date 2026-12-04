package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class shc extends i0 {
    public static final BigInteger f = BigInteger.valueOf(1);
    public xhc a;
    public qhc b;
    public vhc c;
    public BigInteger d;
    public BigInteger e;

    public shc(jd4 jd4Var, vhc vhcVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        xhc xhcVar;
        qhc qhcVar = new qhc();
        qhcVar.c = null;
        qhcVar.a = jd4Var;
        qhcVar.b = o2d.d(bArr);
        ww4 ww4Var = jd4Var.a;
        int iA = ww4Var.a();
        m0 m0Var = zhc.T0;
        if (iA == 1) {
            qhcVar.c = m0Var;
        } else {
            if (ww4Var.a() <= 1 || !ww4Var.b().equals(zc4.v) || !(ww4Var instanceof ia5)) {
                in3.n("This type of ECCurve is not implemented");
                throw null;
            }
            qhcVar.c = zhc.U0;
        }
        this.b = qhcVar;
        this.c = vhcVar;
        this.d = bigInteger;
        this.e = bigInteger2;
        if (ww4Var.a() == 1) {
            BigInteger bigIntegerB = ww4Var.b();
            xhcVar = new xhc();
            xhcVar.a = m0Var;
            xhcVar.b = new g0(bigIntegerB);
        } else {
            if (ww4Var.a() <= 1 || !ww4Var.b().equals(zc4.v) || !(ww4Var instanceof ia5)) {
                in3.n("'curve' is of an unsupported type");
                throw null;
            }
            int[] iArr = ((ia5) ww4Var).b.a;
            int[] iArr2 = iArr == null ? null : (int[]) iArr.clone();
            if (iArr2.length == 3) {
                xhcVar = new xhc(iArr2[2], iArr2[1], 0, 0);
            } else {
                if (iArr2.length != 5) {
                    in3.n("Only trinomial and pentomial curves are supported");
                    throw null;
                }
                xhcVar = new xhc(iArr2[4], iArr2[1], iArr2[2], iArr2[3]);
            }
        }
        this.a = xhcVar;
    }

    public static shc l(q0 q0Var) {
        xhc xhcVar;
        int iB;
        int iB2;
        int i;
        jd4 gd4Var;
        if (q0Var != null) {
            t0 t0VarX = t0.x(q0Var);
            shc shcVar = new shc();
            if ((t0VarX.y(0) instanceof g0) && ((g0) t0VarX.y(0)).y(1)) {
                BigInteger bigIntegerX = ((g0) t0VarX.y(4)).x();
                shcVar.d = bigIntegerX;
                if (t0VarX.size() == 6) {
                    shcVar.e = ((g0) t0VarX.y(5)).x();
                }
                a0 a0VarY = t0VarX.y(1);
                if (a0VarY instanceof xhc) {
                    xhcVar = (xhc) a0VarY;
                } else if (a0VarY != null) {
                    t0 t0VarX2 = t0.x(a0VarY);
                    xhc xhcVar2 = new xhc();
                    xhcVar2.a = m0.y(t0VarX2.y(0));
                    xhcVar2.b = t0VarX2.y(1).c();
                    xhcVar = xhcVar2;
                } else {
                    xhcVar = null;
                }
                shcVar.a = xhcVar;
                BigInteger bigInteger = shcVar.e;
                t0 t0VarX3 = t0.x(t0VarX.y(2));
                qhc qhcVar = new qhc();
                qhcVar.c = null;
                m0 m0Var = xhcVar.a;
                q0 q0Var2 = xhcVar.b;
                qhcVar.c = m0Var;
                if (m0Var.r(zhc.T0)) {
                    gd4Var = new id4(((g0) q0Var2).x(), new BigInteger(1, n0.v(t0VarX3.y(0)).a), new BigInteger(1, n0.v(t0VarX3.y(1)).a), bigIntegerX, bigInteger, false);
                    qhcVar.a = gd4Var;
                } else {
                    if (!qhcVar.c.r(zhc.U0)) {
                        in3.n("This type of ECCurve is not implemented");
                        return null;
                    }
                    t0 t0VarX4 = t0.x(q0Var2);
                    int iB3 = ((g0) t0VarX4.y(0)).B();
                    m0 m0Var2 = (m0) t0VarX4.y(1);
                    if (m0Var2.r(zhc.V0)) {
                        iB2 = g0.v(t0VarX4.y(2)).B();
                        iB = 0;
                        i = 0;
                    } else {
                        if (!m0Var2.r(zhc.W0)) {
                            in3.n("This type of EC basis is not implemented");
                            return null;
                        }
                        t0 t0VarX5 = t0.x(t0VarX4.y(2));
                        int iB4 = g0.v(t0VarX5.y(0)).B();
                        int iB5 = g0.v(t0VarX5.y(1)).B();
                        iB = g0.v(t0VarX5.y(2)).B();
                        iB2 = iB4;
                        i = iB5;
                    }
                    gd4Var = new gd4(iB3, iB2, i, iB, new BigInteger(1, n0.v(t0VarX3.y(0)).a), new BigInteger(1, n0.v(t0VarX3.y(1)).a), bigIntegerX, bigInteger);
                    qhcVar.a = gd4Var;
                }
                if (t0VarX3.size() == 3) {
                    qhcVar.b = ((ej3) t0VarX3.y(2)).w();
                }
                shcVar.b = qhcVar;
                a0 a0VarY2 = t0VarX.y(3);
                if (a0VarY2 instanceof vhc) {
                    shcVar.c = (vhc) a0VarY2;
                    return shcVar;
                }
                shcVar.c = new vhc(gd4Var, ((n0) a0VarY2).a);
                return shcVar;
            }
            in3.n("bad version in X9ECParameters");
        }
        return null;
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        b0 b0Var = new b0(6);
        b0Var.d(new g0(f));
        b0Var.d(this.a);
        b0Var.d(this.b);
        b0Var.d(this.c);
        b0Var.d(new g0(this.d));
        BigInteger bigInteger = this.e;
        if (bigInteger != null) {
            b0Var.d(new g0(bigInteger));
        }
        sj3 sj3Var = new sj3(b0Var, 0);
        sj3Var.d = -1;
        return sj3Var;
    }
}
