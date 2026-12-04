package defpackage;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jd4 {
    public final ww4 a;
    public l3f b;
    public l3f c;
    public BigInteger d;
    public BigInteger e;
    public int f = 0;
    public v85 g = null;
    public c6f h = null;

    public jd4(ww4 ww4Var) {
        this.a = ww4Var;
    }

    public abstract jd4 a();

    public b6f b(be4[] be4VarArr, int i) {
        int iK = k();
        byte[] bArr = new byte[i * iK * 2];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            be4 be4Var = be4VarArr[i3];
            be4Var.b.r(bArr, i2);
            int i4 = i2 + iK;
            be4Var.c.r(bArr, i4);
            i2 = i4 + iK;
        }
        return new ad4(this, i, iK, bArr);
    }

    public c6f c() {
        v85 v85Var = this.g;
        return v85Var instanceof v85 ? new u85(this, v85Var) : new wx4(1);
    }

    public be4 d(BigInteger bigInteger, BigInteger bigInteger2) {
        return e(j(bigInteger), j(bigInteger2));
    }

    public abstract be4 e(l3f l3fVar, l3f l3fVar2);

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof jd4) && i((jd4) obj);
        }
        return true;
    }

    public abstract be4 f(l3f l3fVar, l3f l3fVar2, l3f[] l3fVarArr);

    /* JADX WARN: Code duplicated, block: B:46:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x00aa  */
    public final be4 g(byte[] bArr) {
        String strConcat;
        be4 be4VarM;
        int iK = k();
        if (bArr != null) {
            if (bArr.length >= 1) {
                byte b = bArr[0];
                if (b != 0) {
                    if (b == 2 || b == 3) {
                        if (bArr.length == iK + 1) {
                            be4VarM = h(b & 1, or0.c(bArr, 1, iK));
                            if (!be4VarM.h(true, true)) {
                                strConcat = "Invalid point";
                            } else {
                                if (b != 0 || !be4VarM.i()) {
                                    return be4VarM;
                                }
                                strConcat = "Invalid infinity encoding";
                            }
                        } else {
                            strConcat = "Incorrect length for compressed encoding";
                        }
                    } else if (b != 4) {
                        if (b != 6 && b != 7) {
                            strConcat = "Invalid point encoding type: 0x".concat(a4b.d(Integer.toHexString((b & 255) | 256).substring(1)));
                        } else if (bArr.length == (iK * 2) + 1) {
                            BigInteger bigIntegerC = or0.c(bArr, 1, iK);
                            BigInteger bigIntegerC2 = or0.c(bArr, iK + 1, iK);
                            if (bigIntegerC2.testBit(0) == (b == 7)) {
                                be4VarM = t(bigIntegerC, bigIntegerC2);
                                if (b != 0) {
                                }
                                return be4VarM;
                            }
                            strConcat = "Inconsistent Y coordinate in hybrid encoding";
                        } else {
                            strConcat = "Incorrect length for hybrid encoding";
                        }
                    } else {
                        if (bArr.length == (iK * 2) + 1) {
                            be4VarM = t(or0.c(bArr, 1, iK), or0.c(bArr, iK + 1, iK));
                            if (b != 0) {
                            }
                            return be4VarM;
                        }
                        strConcat = "Incorrect length for uncompressed encoding";
                    }
                } else {
                    if (bArr.length == 1) {
                        be4VarM = m();
                        if (b != 0) {
                        }
                        return be4VarM;
                    }
                    strConcat = "Incorrect length for infinity encoding";
                }
            } else {
                strConcat = "Invalid point encoding: empty";
            }
        } else {
            strConcat = "Invalid point encoding: empty";
        }
        in3.n(strConcat);
        return null;
    }

    public abstract be4 h(int i, BigInteger bigInteger);

    public final int hashCode() {
        return Integer.rotateLeft(this.c.S().hashCode(), 16) ^ (this.a.hashCode() ^ Integer.rotateLeft(this.b.S().hashCode(), 8));
    }

    public final boolean i(jd4 jd4Var) {
        if (this != jd4Var) {
            return jd4Var != null && this.a.equals(jd4Var.a) && this.b.S().equals(jd4Var.b.S()) && this.c.S().equals(jd4Var.c.S());
        }
        return true;
    }

    public abstract l3f j(BigInteger bigInteger);

    public int k() {
        return (l() + 7) / 8;
    }

    public abstract int l();

    public abstract be4 m();

    public be4 n(be4 be4Var) {
        if (this == be4Var.a) {
            return be4Var;
        }
        if (be4Var.i()) {
            return m();
        }
        be4 be4VarL = be4Var.l();
        return d(be4VarL.b.S(), be4VarL.f().S());
    }

    public abstract boolean o(BigInteger bigInteger);

    public final void p(be4[] be4VarArr, int i, int i2, l3f l3fVar) {
        if (i < 0 || i2 < 0 || i > be4VarArr.length - i2) {
            in3.n("invalid range specified for 'points'");
            return;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            be4 be4Var = be4VarArr[i + i3];
            if (be4Var != null && this != be4Var.a) {
                in3.n("'points' entries must be null or on this curve");
                return;
            }
        }
        int i4 = this.f;
        if (i4 == 0 || i4 == 5) {
            if (l3fVar == null) {
                return;
            }
            in3.n("'iso' not valid for affine coordinates");
            return;
        }
        l3f[] l3fVarArr = new l3f[i2];
        int[] iArr = new int[i2];
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = i + i6;
            be4 be4Var2 = be4VarArr[i7];
            if (be4Var2 != null && (l3fVar != null || !be4Var2.j())) {
                l3fVarArr[i5] = be4Var2.g();
                iArr[i5] = i7;
                i5++;
            }
        }
        if (i5 == 0) {
            return;
        }
        l3f[] l3fVarArr2 = new l3f[i5];
        l3fVarArr2[0] = l3fVarArr[0];
        int i8 = 0;
        while (true) {
            int i9 = i8 + 1;
            if (i9 >= i5) {
                break;
            }
            l3fVarArr2[i9] = l3fVarArr2[i8].B(l3fVarArr[i9]);
            i8 = i9;
        }
        if (l3fVar != null) {
            l3fVarArr2[i8] = l3fVarArr2[i8].B(l3fVar);
        }
        l3f l3fVarV = l3fVarArr2[i8].v();
        while (i8 > 0) {
            int i10 = i8 - 1;
            l3f l3fVar2 = l3fVarArr[i8];
            l3fVarArr[i8] = l3fVarArr2[i10].B(l3fVarV);
            l3fVarV = l3fVarV.B(l3fVar2);
            i8 = i10;
        }
        l3fVarArr[0] = l3fVarV;
        for (int i11 = 0; i11 < i5; i11++) {
            int i12 = iArr[i11];
            be4VarArr[i12] = be4VarArr[i12].m(l3fVarArr[i11]);
        }
    }

    public final hq8 q(be4 be4Var, String str, gq8 gq8Var) {
        Hashtable hashtable;
        hq8 hq8VarE;
        if (be4Var == null || this != be4Var.a) {
            in3.n("'point' must be non-null and on this curve");
            return null;
        }
        synchronized (be4Var) {
            try {
                hashtable = be4Var.e;
                if (hashtable == null) {
                    hashtable = new Hashtable(4);
                    be4Var.e = hashtable;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (hashtable) {
            try {
                hq8 hq8Var = (hq8) hashtable.get(str);
                hq8VarE = gq8Var.e(hq8Var);
                if (hq8VarE != hq8Var) {
                    hashtable.put(str, hq8VarE);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hq8VarE;
    }

    public abstract l3f r(SecureRandom secureRandom);

    public abstract boolean s(int i);

    public final be4 t(BigInteger bigInteger, BigInteger bigInteger2) {
        be4 be4VarD = d(bigInteger, bigInteger2);
        if (be4VarD.h(false, true)) {
            return be4VarD;
        }
        in3.n("Invalid point coordinates");
        return null;
    }
}
