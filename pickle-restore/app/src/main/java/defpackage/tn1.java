package defpackage;

import androidx.compose.runtime.j;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class tn1 {
    public static final q69 b = new q69(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public final a78 a = new a78();

    public static androidx.compose.runtime.MutableState<Object> a() {
        return j.e(kxb.a, m7f.X);
    }

    public static final boolean b(q69 q69Var, long j) {
        float f = q69Var.a;
        float f2 = q69Var.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        if (f > fIntBitsToFloat || fIntBitsToFloat > f2) {
            return false;
        }
        float f3 = q69Var.b;
        float f4 = q69Var.d;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return f3 <= fIntBitsToFloat2 && fIntBitsToFloat2 <= f4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [byte[], java.lang.Cloneable] */
    /* JADX WARN: Type inference failed for: r0v19, types: [byte[], java.lang.Cloneable] */
    /* JADX WARN: Type inference failed for: r0v21, types: [byte[], java.lang.Cloneable] */
    /* JADX WARN: Type inference failed for: r0v24, types: [byte[], java.lang.Cloneable] */
    public static cv c(cu8 cu8Var) {
        yh yhVar = cu8Var.b;
        m0 m0Var = yhVar.a;
        if (m0Var.r(ea8.c) || m0Var.r(n26.a)) {
            try {
                hic hicVarL = hic.l(yhVar.b);
                if (hicVarL == null) {
                    throw new IOException("no parameters found in XMSS private key");
                }
                m0 m0Var2 = hicVarL.c.a;
                q0 q0VarO = cu8Var.o();
                xic xicVar = q0VarO != null ? new xic(t0.x(q0VarO)) : null;
                ec4 ec4Var = new ec4(new wic(hicVarL.b, v34.a(m0Var2)));
                int i = xicVar.b;
                byte[] bArr = xicVar.X;
                byte[] bArr2 = xicVar.e;
                ec4Var.a = i;
                ec4Var.d = o2d.d(o2d.d(xicVar.c));
                ec4Var.e = o2d.d(o2d.d(xicVar.d));
                ec4Var.f = o2d.d(o2d.d(bArr2));
                ec4Var.g = o2d.d(o2d.d(xicVar.f));
                if (xicVar.a != 0) {
                    ec4Var.b = xicVar.g;
                }
                if (o2d.d(bArr) != null) {
                    nm0 nm0Var = (nm0) e0f.c(o2d.d(bArr), nm0.class, o2d.d(bArr2));
                    nm0Var.getClass();
                    ec4Var.a(new nm0(nm0Var, m0Var2, -1));
                }
                if (((byte[]) ec4Var.i) == null && (((byte[]) ec4Var.f) == null || ((byte[]) ec4Var.d) == null)) {
                    throw new IllegalStateException("publicSeed or secretKeySeed is null");
                }
                return new ajc(ec4Var);
            } catch (ArithmeticException e) {
                throw v4f.d("malformed XMSS private key: " + e.getMessage(), e);
            } catch (ClassNotFoundException e2) {
                throw v4f.d("ClassNotFoundException processing BDS state: " + e2.getMessage(), e2);
            } catch (IllegalArgumentException e3) {
                throw v4f.d("malformed XMSS private key: " + e3.getMessage(), e3);
            } catch (IllegalStateException e4) {
                throw v4f.d("malformed XMSS private key: " + e4.getMessage(), e4);
            }
        }
        if (m0Var.r(ea8.d) || m0Var.r(n26.b)) {
            try {
                iic iicVarL = iic.l(yhVar.b);
                if (iicVarL == null) {
                    throw new IOException("no parameters found in XMSS^MT private key");
                }
                m0 m0Var3 = iicVarL.d.a;
                q0 q0VarO2 = cu8Var.o();
                lic licVar = q0VarO2 != null ? new lic(t0.x(q0VarO2)) : null;
                nic nicVar = new nic(new kic(iicVarL.b, iicVarL.c, v34.a(m0Var3)));
                long j = licVar.b;
                byte[] bArr3 = licVar.X;
                byte[] bArr4 = licVar.f;
                nicVar.b = j;
                nicVar.d = o2d.d(o2d.d(licVar.d));
                nicVar.e = o2d.d(o2d.d(licVar.e));
                nicVar.f = o2d.d(o2d.d(bArr4));
                nicVar.g = o2d.d(o2d.d(licVar.g));
                if (licVar.a != 0) {
                    nicVar.c = licVar.c;
                }
                if (o2d.d(bArr3) != null) {
                    qm0 qm0Var = (qm0) e0f.c(o2d.d(bArr3), qm0.class, o2d.d(bArr4));
                    nicVar.a(qm0Var.f(qm0Var.b, m0Var3, -1));
                }
                if (nicVar.i == null && (nicVar.f == null || nicVar.d == null)) {
                    throw new IllegalStateException("publicSeed or secretKeySeed is null");
                }
                return new pic(nicVar);
            } catch (ArithmeticException e5) {
                throw v4f.d("malformed XMSS^MT private key: " + e5.getMessage(), e5);
            } catch (ClassNotFoundException e6) {
                throw v4f.d("ClassNotFoundException processing BDS state: " + e6.getMessage(), e6);
            } catch (IllegalArgumentException e7) {
                throw v4f.d("malformed XMSS^MT private key: " + e7.getMessage(), e7);
            } catch (IllegalStateException e8) {
                throw v4f.d("malformed XMSS^MT private key: " + e8.getMessage(), e8);
            }
        }
        if (m0Var.r(rm5.a)) {
            try {
                byte[] bArr5 = n0.v(cu8Var.o()).a;
                if (bArr5.length < 4) {
                    throw new IOException("XMSS private key data too short");
                }
                int iA = r1f.a(bArr5, 0);
                wic wicVar = (wic) wic.h.get(Integer.valueOf(iA));
                if (wicVar == null) {
                    throw new IOException("unknown XMSS private key OID: " + iA);
                }
                ec4 ec4Var2 = new ec4(wicVar);
                byte[] bArrD = o2d.d(o2d.k(bArr5, 4, bArr5.length));
                ec4Var2.i = bArrD;
                if (bArrD == null && (((byte[]) ec4Var2.f) == null || ((byte[]) ec4Var2.d) == null)) {
                    throw new IllegalStateException("publicSeed or secretKeySeed is null");
                }
                return new ajc(ec4Var2);
            } catch (IllegalArgumentException e9) {
                throw v4f.d("malformed XMSS private key: " + e9.getMessage(), e9);
            }
        }
        if (!m0Var.r(rm5.b)) {
            return null;
        }
        try {
            byte[] bArr6 = n0.v(cu8Var.o()).a;
            if (bArr6.length < 4) {
                throw new IOException("XMSS^MT private key data too short");
            }
            int iA2 = r1f.a(bArr6, 0);
            kic kicVar = (kic) kic.e.get(Integer.valueOf(iA2));
            if (kicVar == null) {
                throw new IOException("unknown XMSS^MT private key OID: " + iA2);
            }
            nic nicVar2 = new nic(kicVar);
            byte[] bArrD2 = o2d.d(o2d.k(bArr6, 4, bArr6.length));
            nicVar2.i = bArrD2;
            if (bArrD2 == null && (nicVar2.f == null || nicVar2.d == null)) {
                throw new IllegalStateException("publicSeed or secretKeySeed is null");
            }
            return new pic(nicVar2);
        } catch (IllegalArgumentException e10) {
            throw v4f.d("malformed XMSS^MT private key: " + e10.getMessage(), e10);
        }
    }

    public static final long e(yaa yaaVar, long j, z9a z9aVar) {
        hg6 hg6VarC;
        long jA;
        long j2;
        zo7 zo7Var;
        int iD;
        float fB;
        zo7 zo7Var2;
        int iD2;
        zo7 zo7Var3;
        int iD3;
        float fB2;
        zo7 zo7Var4;
        int iD4;
        kp7 kp7VarC = yaaVar.c(z9aVar);
        if (kp7VarC == null) {
            return 9205357640488583168L;
        }
        iaa iaaVar = kp7VarC.c;
        hg6 hg6Var = yaaVar.l;
        if (hg6Var == null || (hg6VarC = kp7VarC.c()) == null) {
            return 9205357640488583168L;
        }
        int i = z9aVar.b;
        jkb jkbVar = (jkb) iaaVar.invoke();
        if (i > (jkbVar == null ? 0 : kp7VarC.b(jkbVar))) {
            return 9205357640488583168L;
        }
        b28 b28Var = (b28) ((jra) yaaVar.s).getValue();
        b28Var.getClass();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (hg6VarC.H(hg6Var, b28Var.a) >> 32));
        jkb jkbVar2 = (jkb) iaaVar.invoke();
        if (jkbVar2 == null) {
            jA = ukb.b;
        } else {
            zo7 zo7Var5 = jkbVar2.b;
            int iB = kp7VarC.b(jkbVar2);
            if (iB < 1) {
                jA = ukb.b;
            } else {
                int iD5 = zo7Var5.d(h6f.c(i, 0, iB - 1));
                jA = wme.a(jkbVar2.h(iD5), zo7Var5.c(iD5, true));
            }
        }
        if (ukb.c(jA)) {
            jkb jkbVar3 = (jkb) iaaVar.invoke();
            fB = (jkbVar3 != null && (iD4 = (zo7Var4 = jkbVar3.b).d(i)) < zo7Var4.f) ? jkbVar3.f(iD4) : -1.0f;
            j2 = 4294967295L;
        } else {
            j2 = 4294967295L;
            int i2 = (int) (jA >> 32);
            jkb jkbVar4 = (jkb) iaaVar.invoke();
            float f = (jkbVar4 != null && (iD2 = (zo7Var2 = jkbVar4.b).d(i2)) < zo7Var2.f) ? jkbVar4.f(iD2) : -1.0f;
            int i3 = ((int) (jA & 4294967295L)) - 1;
            jkb jkbVar5 = (jkb) iaaVar.invoke();
            float fG = (jkbVar5 != null && (iD = (zo7Var = jkbVar5.b).d(i3)) < zo7Var.f) ? jkbVar5.g(iD) : -1.0f;
            fB = h6f.b(fIntBitsToFloat, Math.min(f, fG), Math.max(f, fG));
        }
        if (fB == -1.0f) {
            return 9205357640488583168L;
        }
        if (!qw5.a(j, 0L) && Math.abs(fIntBitsToFloat - fB) > ((int) (j >> 32)) / 2) {
            return 9205357640488583168L;
        }
        jkb jkbVar6 = (jkb) iaaVar.invoke();
        if (jkbVar6 != null && (iD3 = (zo7Var3 = jkbVar6.b).d(i)) < zo7Var3.f) {
            float f2 = zo7Var3.f(iD3);
            fB2 = ((zo7Var3.b(iD3) - f2) / 2.0f) + f2;
        } else {
            fB2 = -1.0f;
        }
        if (fB2 == -1.0f) {
            return 9205357640488583168L;
        }
        return hg6Var.H(hg6VarC, (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fB2)) & j2));
    }

    public static yh f(String str) {
        if (str.equals("SHA-256")) {
            return new yh(ls7.a);
        }
        if (str.equals("SHA-512")) {
            return new yh(ls7.c);
        }
        if (str.equals("SHAKE128")) {
            return new yh(ls7.k);
        }
        if (str.equals("SHAKE256")) {
            return new yh(ls7.l);
        }
        in3.n("unknown tree digest: ".concat(str));
        return null;
    }

    public static final q69 g(hg6 hg6Var) {
        q69 q69VarC = bge.c(hg6Var, true);
        long jZ = hg6Var.z(q69VarC.f());
        long jZ2 = hg6Var.z(q69VarC.c());
        return new q69(Float.intBitsToFloat((int) (jZ >> 32)), Float.intBitsToFloat((int) (jZ & 4294967295L)), Float.intBitsToFloat((int) (jZ2 >> 32)), Float.intBitsToFloat((int) (jZ2 & 4294967295L)));
    }

    public final void d(z20 z20Var, rpa rpaVar, yk3 yk3Var, z68 z68Var) {
        this.a.f(z20Var, rpaVar, yk3Var, z68Var);
    }
}
