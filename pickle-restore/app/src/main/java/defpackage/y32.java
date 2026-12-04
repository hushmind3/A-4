package defpackage;

import android.view.View;
import com.google.android.libraries.places.internal.zzbtb;
import com.google.android.libraries.places.internal.zzbtc;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class y32 implements tz8 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public Object e;

    public y32(m0 m0Var, int i) {
        this.a = 7;
        if (m0Var == null) {
            mn5.u("treeDigest == null");
            throw null;
        }
        this.e = m0Var;
        this.b = i;
        int i2 = 16;
        this.c = 16;
        double d = i * 8;
        int i3 = 0;
        int i4 = 16;
        int i5 = 0;
        while (true) {
            i4 >>= 1;
            if (i4 == 0) {
                break;
            } else {
                i5++;
            }
        }
        int iCeil = (int) Math.ceil(d / ((double) i5));
        int i6 = 15 * iCeil;
        int i7 = 0;
        while (true) {
            i6 >>= 1;
            if (i6 == 0) {
                break;
            } else {
                i7++;
            }
        }
        while (true) {
            i2 >>= 1;
            if (i2 == 0) {
                break;
            } else {
                i3++;
            }
        }
        int iFloor = ((int) Math.floor(i7 / i3)) + 1 + iCeil;
        this.d = iFloor;
        String strB = w34.b(m0Var);
        if (((qac) qac.b.get(qac.a(i, iFloor, strB))) != null) {
            return;
        }
        in3.n("cannot find OID for digest algorithm: ".concat(strB));
        throw null;
    }

    public static final void I(int i) throws zzbtc {
        if ((i & 3) == 0) {
            return;
        }
        o1c.i("Failed to parse the message.");
    }

    public static final void J(int i) throws zzbtc {
        if ((i & 7) == 0) {
            return;
        }
        o1c.i("Failed to parse the message.");
    }

    public void A(jdd jddVar) throws zzbtc {
        int iK;
        int iK2;
        x87 x87Var = (x87) this.e;
        boolean z = jddVar instanceof edd;
        int i = this.b;
        if (z) {
            edd eddVar = (edd) jddVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    o1c.a();
                    return;
                }
                int iF = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF) {
                    eddVar.zzh(x87Var.C());
                }
                H(iF);
                return;
            }
            do {
                eddVar.zzh(x87Var.C());
                if (x87Var.e()) {
                    return;
                } else {
                    iK2 = x87Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    o1c.a();
                    return;
                }
                int iF2 = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF2) {
                    jddVar.add(Integer.valueOf(x87Var.C()));
                }
                H(iF2);
                return;
            }
            do {
                jddVar.add(Integer.valueOf(x87Var.C()));
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void B(jdd jddVar) throws zzbtc {
        int iK;
        int iK2;
        x87 x87Var = (x87) this.e;
        boolean z = jddVar instanceof rdd;
        int i = this.b;
        if (z) {
            rdd rddVar = (rdd) jddVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    o1c.a();
                    return;
                }
                int iF = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF) {
                    rddVar.f(x87Var.D());
                }
                H(iF);
                return;
            }
            do {
                rddVar.f(x87Var.D());
                if (x87Var.e()) {
                    return;
                } else {
                    iK2 = x87Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    o1c.a();
                    return;
                }
                int iF2 = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF2) {
                    jddVar.add(Long.valueOf(x87Var.D()));
                }
                H(iF2);
                return;
            }
            do {
                jddVar.add(Long.valueOf(x87Var.D()));
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void C(tdd tddVar, dxb dxbVar, tcd tcdVar) {
        D(2);
        x87 x87Var = (x87) this.e;
        int iF = x87Var.F(x87Var.y());
        Long l = 0L;
        Object objG = l;
        Object objG2 = objG;
        while (true) {
            try {
                int iK = K();
                if (iK == Integer.MAX_VALUE || x87Var.e()) {
                    break;
                }
                if (iK == 1) {
                    objG = G((red) dxbVar.b, null, null);
                } else if (iK != 2) {
                    try {
                        if (!L()) {
                            throw new zzbtc("Unable to parse map entry.");
                        }
                    } catch (zzbtb e) {
                        if (!L()) {
                            throw new zzbtc("Unable to parse map entry.", e);
                        }
                    }
                } else {
                    objG2 = G((red) dxbVar.c, l.getClass(), tcdVar);
                }
            } catch (Throwable th) {
                x87Var.G(iF);
                throw th;
            }
        }
        tddVar.put(objG, objG2);
        if (x87Var.d() != 0) {
            throw new zzbtc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        x87Var.G(iF);
    }

    public void D(int i) {
        if ((this.b & 7) == i) {
            return;
        }
        o1c.a();
    }

    public void E(Object obj, eed eedVar, tcd tcdVar) throws zzbtc {
        x87 x87Var = (x87) this.e;
        int iE = x87Var.E();
        x87Var.h();
        int iF = x87Var.F(iE);
        x87Var.a++;
        eedVar.f(obj, this, tcdVar);
        x87Var.l(0);
        x87Var.a--;
        if (x87Var.d() == 0) {
            x87Var.G(iF);
        } else {
            o1c.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public void F(Object obj, eed eedVar, tcd tcdVar) throws zzbtc {
        x87 x87Var = (x87) this.e;
        x87Var.h();
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        x87Var.b++;
        try {
            eedVar.f(obj, this, tcdVar);
            if (this.b != this.c) {
                throw new zzbtc("Failed to parse the message.");
            }
            x87Var.b--;
            this.c = i;
        } catch (Throwable th) {
            x87Var.b--;
            this.c = i;
            throw th;
        }
    }

    public Object G(red redVar, Class cls, tcd tcdVar) throws zzbtc {
        x87 x87Var = (x87) this.e;
        red redVar2 = red.c;
        switch (redVar.ordinal()) {
            case 0:
                D(1);
                return Double.valueOf(x87Var.n());
            case 1:
                D(5);
                return Float.valueOf(x87Var.o());
            case 2:
                D(0);
                return Long.valueOf(x87Var.q());
            case 3:
                D(0);
                return Long.valueOf(x87Var.p());
            case 4:
                D(0);
                return Integer.valueOf(x87Var.r());
            case 5:
                D(1);
                return Long.valueOf(x87Var.s());
            case 6:
                D(5);
                return Integer.valueOf(x87Var.t());
            case 7:
                D(0);
                return Boolean.valueOf(x87Var.u());
            case 8:
                D(2);
                return x87Var.w();
            case 9:
            default:
                in3.n("unsupported field type.");
                return null;
            case 10:
                D(2);
                eed eedVarA = ydd.b.a(cls);
                Object objZza = eedVarA.zza();
                E(objZza, eedVarA, tcdVar);
                eedVarA.a(objZza);
                return objZza;
            case 11:
                return M();
            case 12:
                D(0);
                return Integer.valueOf(x87Var.y());
            case 13:
                D(0);
                return Integer.valueOf(x87Var.z());
            case 14:
                D(5);
                return Integer.valueOf(x87Var.A());
            case 15:
                D(1);
                return Long.valueOf(x87Var.B());
            case 16:
                D(0);
                return Integer.valueOf(x87Var.C());
            case 17:
                D(0);
                return Long.valueOf(x87Var.D());
        }
    }

    public void H(int i) throws zzbtc {
        if (((x87) this.e).f() == i) {
            return;
        }
        o1c.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public int K() {
        int iK = this.d;
        if (iK != 0) {
            this.b = iK;
            this.d = 0;
        } else {
            iK = ((x87) this.e).k();
            this.b = iK;
        }
        if (iK == 0 || iK == this.c) {
            return Integer.MAX_VALUE;
        }
        return iK >>> 3;
    }

    public boolean L() {
        int i;
        x87 x87Var = (x87) this.e;
        if (x87Var.e() || (i = this.b) == this.c) {
            return false;
        }
        return x87Var.m(i);
    }

    public mcd M() {
        D(2);
        return ((x87) this.e).x();
    }

    public void a(wp6 wp6Var) {
        wp6Var.c = null;
        wp6Var.a = null;
        wp6Var.b = null;
        wp6Var.Y = 1;
        int i = this.b;
        if (i > 0) {
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                this.d = i2 + 1;
                i--;
                this.b = i;
                this.c++;
            }
        }
        wp6Var.a = (wp6) this.e;
        this.e = wp6Var;
        int i3 = this.d;
        int i4 = i3 + 1;
        this.d = i4;
        if (i > 0 && (i4 & 1) == 0) {
            this.d = i3 + 2;
            this.b = i - 1;
            this.c++;
        }
        int i5 = 4;
        while (true) {
            int i6 = i5 - 1;
            if ((this.d & i6) != i6) {
                return;
            }
            int i7 = this.c;
            if (i7 == 0) {
                wp6 wp6Var2 = (wp6) this.e;
                wp6 wp6Var3 = wp6Var2.a;
                wp6 wp6Var4 = wp6Var3.a;
                wp6Var3.a = wp6Var4.a;
                this.e = wp6Var3;
                wp6Var3.b = wp6Var4;
                wp6Var3.c = wp6Var2;
                wp6Var3.Y = wp6Var2.Y + 1;
                wp6Var4.a = wp6Var3;
                wp6Var2.a = wp6Var3;
            } else if (i7 == 1) {
                wp6 wp6Var5 = (wp6) this.e;
                wp6 wp6Var6 = wp6Var5.a;
                this.e = wp6Var6;
                wp6Var6.c = wp6Var5;
                wp6Var6.Y = wp6Var5.Y + 1;
                wp6Var5.a = wp6Var6;
                this.c = 0;
            } else if (i7 == 2) {
                this.c = 0;
            }
            i5 *= 2;
        }
    }

    public synchronized ji b() {
        ji jiVar;
        try {
            int i = this.c + 1;
            this.c = i;
            int i2 = this.d;
            if (i2 > 0) {
                ji[] jiVarArr = (ji[]) this.e;
                int i3 = i2 - 1;
                this.d = i3;
                jiVar = jiVarArr[i3];
                jiVar.getClass();
                ((ji[]) this.e)[this.d] = null;
            } else {
                ji jiVar2 = new ji(new byte[65536], 0);
                ji[] jiVarArr2 = (ji[]) this.e;
                if (i > jiVarArr2.length) {
                    this.e = (ji[]) Arrays.copyOf(jiVarArr2, jiVarArr2.length * 2);
                }
                jiVar = jiVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return jiVar;
    }

    public void c() {
        View view = (View) this.e;
        int top = this.d - (view.getTop() - this.b);
        WeakHashMap weakHashMap = s7c.a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.c));
    }

    public int d() {
        return this.d - this.c;
    }

    public int e(int i) {
        return ((a78) this.e).d[this.c + i];
    }

    public Object f(int i) {
        return ((a78) this.e).f[this.d + i];
    }

    public synchronized void g(yx0 yx0Var) {
        while (yx0Var != null) {
            ji[] jiVarArr = (ji[]) this.e;
            int i = this.d;
            this.d = i + 1;
            ji jiVar = (ji) yx0Var.c;
            jiVar.getClass();
            jiVarArr[i] = jiVar;
            this.c--;
            yx0Var = (yx0) yx0Var.d;
            if (yx0Var == null || ((ji) yx0Var.c) == null) {
                yx0Var = null;
            }
        }
    }

    public synchronized void h(int i) {
        boolean z = i < this.b;
        this.b = i;
        if (z) {
            i();
        }
    }

    public synchronized void i() {
        int iMax = Math.max(0, m1c.e(this.b, 65536) - this.c);
        int i = this.d;
        if (iMax >= i) {
            return;
        }
        Arrays.fill((ji[]) this.e, iMax, i, (Object) null);
        this.d = iMax;
    }

    public void j(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        RSAPublicKey rSAPublicKey = (RSAPublicKey) this.e;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int iBitLength = (modulus.bitLength() + 7) / 8;
        int iBitLength2 = (modulus.bitLength() + 6) / 8;
        if (iBitLength != bArr.length) {
            mn5.m("invalid signature's length");
            return;
        }
        BigInteger bigIntegerD = t9e.d(bArr);
        if (bigIntegerD.compareTo(modulus) >= 0) {
            mn5.m("signature out of range");
            return;
        }
        byte[] bArrF = t9e.f(iBitLength2, bigIntegerD.modPow(publicExponent, modulus));
        byte b = 1;
        int iBitLength3 = modulus.bitLength() - 1;
        int i = this.b;
        m2c.e(i);
        MessageDigest messageDigest = (MessageDigest) xl4.e.a.C(ohe.d(i));
        byte[] bArrDigest = messageDigest.digest(bArr2);
        int digestLength = messageDigest.getDigestLength();
        int length = bArrF.length;
        int i2 = this.d;
        if (length < digestLength + i2 + 2) {
            mn5.m("inconsistent");
            return;
        }
        if (bArrF[bArrF.length - 1] != -68) {
            mn5.m("inconsistent");
            return;
        }
        int i3 = length - digestLength;
        int i4 = i3 - 1;
        byte[] bArrCopyOf = Arrays.copyOf(bArrF, i4);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrF, bArrCopyOf.length, bArrCopyOf.length + digestLength);
        int i5 = 0;
        while (true) {
            int i6 = i5;
            byte b2 = b;
            long j = (((long) length) * 8) - ((long) iBitLength3);
            if (i5 < j) {
                if (((bArrCopyOf[i6 / 8] >> (7 - (i6 % 8))) & 1) != 0) {
                    mn5.m("inconsistent");
                    return;
                } else {
                    i5 = i6 + 1;
                    b = b2;
                }
            } else {
                byte[] bArrC = ohe.c(bArrCopyOfRange, i4, this.c);
                int length2 = bArrC.length;
                byte[] bArr3 = new byte[length2];
                for (int i7 = 0; i7 < length2; i7++) {
                    bArr3[i7] = (byte) (bArrC[i7] ^ bArrCopyOf[i7]);
                }
                for (int i8 = 0; i8 <= j; i8++) {
                    int i9 = i8 / 8;
                    bArr3[i9] = (byte) ((~(b2 << (7 - (i8 % 8)))) & bArr3[i9]);
                }
                int i10 = 0;
                while (true) {
                    int i11 = (i3 - i2) - 2;
                    if (i10 >= i11) {
                        if (bArr3[i11] != b2) {
                            mn5.m("inconsistent");
                            return;
                        }
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr3, length2 - i2, length2);
                        int i12 = digestLength + 8;
                        byte[] bArr4 = new byte[i2 + i12];
                        System.arraycopy(bArrDigest, 0, bArr4, 8, bArrDigest.length);
                        System.arraycopy(bArrCopyOfRange2, 0, bArr4, i12, bArrCopyOfRange2.length);
                        if (MessageDigest.isEqual(messageDigest.digest(bArr4), bArrCopyOfRange)) {
                            return;
                        }
                        mn5.m("inconsistent");
                        return;
                    }
                    if (bArr3[i10] != 0) {
                        mn5.m("inconsistent");
                        return;
                    }
                    i10++;
                }
            }
        }
    }

    public void k(jdd jddVar) throws zzbtc {
        int iK;
        x87 x87Var = (x87) this.e;
        int i = this.b & 7;
        if (i == 1) {
            do {
                jddVar.add(Double.valueOf(x87Var.n()));
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
            this.d = iK;
            return;
        }
        if (i != 2) {
            o1c.a();
            return;
        }
        int iY = x87Var.y();
        J(iY);
        int iF = x87Var.f() + iY;
        while (x87Var.f() < iF) {
            jddVar.add(Double.valueOf(x87Var.n()));
        }
        H(iF);
    }

    public void l(jdd jddVar) throws zzbtc {
        int iK;
        x87 x87Var = (x87) this.e;
        int i = this.b & 7;
        if (i == 2) {
            int iY = x87Var.y();
            I(iY);
            int iF = x87Var.f() + iY;
            while (x87Var.f() < iF) {
                jddVar.add(Float.valueOf(x87Var.o()));
            }
            H(iF);
            return;
        }
        if (i != 5) {
            o1c.a();
            return;
        }
        do {
            jddVar.add(Float.valueOf(x87Var.o()));
            if (x87Var.e()) {
                return;
            } else {
                iK = x87Var.k();
            }
        } while (iK == this.b);
        this.d = iK;
    }

    public void m(jdd jddVar) throws zzbtc {
        int iK;
        int iK2;
        x87 x87Var = (x87) this.e;
        boolean z = jddVar instanceof rdd;
        int i = this.b;
        if (z) {
            rdd rddVar = (rdd) jddVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    o1c.a();
                    return;
                }
                int iF = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF) {
                    rddVar.f(x87Var.p());
                }
                H(iF);
                return;
            }
            do {
                rddVar.f(x87Var.p());
                if (x87Var.e()) {
                    return;
                } else {
                    iK2 = x87Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    o1c.a();
                    return;
                }
                int iF2 = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF2) {
                    jddVar.add(Long.valueOf(x87Var.p()));
                }
                H(iF2);
                return;
            }
            do {
                jddVar.add(Long.valueOf(x87Var.p()));
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void n(jdd jddVar) throws zzbtc {
        int iK;
        int iK2;
        x87 x87Var = (x87) this.e;
        boolean z = jddVar instanceof rdd;
        int i = this.b;
        if (z) {
            rdd rddVar = (rdd) jddVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    o1c.a();
                    return;
                }
                int iF = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF) {
                    rddVar.f(x87Var.q());
                }
                H(iF);
                return;
            }
            do {
                rddVar.f(x87Var.q());
                if (x87Var.e()) {
                    return;
                } else {
                    iK2 = x87Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    o1c.a();
                    return;
                }
                int iF2 = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF2) {
                    jddVar.add(Long.valueOf(x87Var.q()));
                }
                H(iF2);
                return;
            }
            do {
                jddVar.add(Long.valueOf(x87Var.q()));
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void o(jdd jddVar) throws zzbtc {
        int iK;
        int iK2;
        x87 x87Var = (x87) this.e;
        boolean z = jddVar instanceof edd;
        int i = this.b;
        if (z) {
            edd eddVar = (edd) jddVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    o1c.a();
                    return;
                }
                int iF = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF) {
                    eddVar.zzh(x87Var.r());
                }
                H(iF);
                return;
            }
            do {
                eddVar.zzh(x87Var.r());
                if (x87Var.e()) {
                    return;
                } else {
                    iK2 = x87Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    o1c.a();
                    return;
                }
                int iF2 = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF2) {
                    jddVar.add(Integer.valueOf(x87Var.r()));
                }
                H(iF2);
                return;
            }
            do {
                jddVar.add(Integer.valueOf(x87Var.r()));
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void p(jdd jddVar) throws zzbtc {
        int iK;
        int iK2;
        x87 x87Var = (x87) this.e;
        boolean z = jddVar instanceof rdd;
        int i = this.b;
        if (z) {
            rdd rddVar = (rdd) jddVar;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    o1c.a();
                    return;
                }
                int iY = x87Var.y();
                J(iY);
                int iF = x87Var.f() + iY;
                while (x87Var.f() < iF) {
                    rddVar.f(x87Var.s());
                }
                H(iF);
                return;
            }
            do {
                rddVar.f(x87Var.s());
                if (x87Var.e()) {
                    return;
                } else {
                    iK2 = x87Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    o1c.a();
                    return;
                }
                int iY2 = x87Var.y();
                J(iY2);
                int iF2 = x87Var.f() + iY2;
                while (x87Var.f() < iF2) {
                    jddVar.add(Long.valueOf(x87Var.s()));
                }
                H(iF2);
                return;
            }
            do {
                jddVar.add(Long.valueOf(x87Var.s()));
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void q(jdd jddVar) throws zzbtc {
        int iK;
        x87 x87Var = (x87) this.e;
        boolean z = jddVar instanceof edd;
        int i = this.b;
        if (z) {
            edd eddVar = (edd) jddVar;
            int i2 = i & 7;
            if (i2 == 2) {
                int iY = x87Var.y();
                I(iY);
                int iF = x87Var.f() + iY;
                while (x87Var.f() < iF) {
                    eddVar.zzh(x87Var.t());
                }
                H(iF);
                return;
            }
            if (i2 != 5) {
                o1c.a();
                return;
            }
            do {
                eddVar.zzh(x87Var.t());
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iY2 = x87Var.y();
                I(iY2);
                int iF2 = x87Var.f() + iY2;
                while (x87Var.f() < iF2) {
                    jddVar.add(Integer.valueOf(x87Var.t()));
                }
                H(iF2);
                return;
            }
            if (i3 != 5) {
                o1c.a();
                return;
            }
            do {
                jddVar.add(Integer.valueOf(x87Var.t()));
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
        }
        this.d = iK;
    }

    public void r(jdd jddVar) throws zzbtc {
        int iK;
        x87 x87Var = (x87) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                jddVar.add(Boolean.valueOf(x87Var.u()));
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
            this.d = iK;
            return;
        }
        if (i != 2) {
            o1c.a();
            return;
        }
        int iF = x87Var.f() + x87Var.y();
        while (x87Var.f() < iF) {
            jddVar.add(Boolean.valueOf(x87Var.u()));
        }
        H(iF);
    }

    public void s(jdd jddVar, boolean z) throws zzbtb {
        String strV;
        int iK;
        x87 x87Var = (x87) this.e;
        if ((this.b & 7) != 2) {
            o1c.a();
            return;
        }
        do {
            if (z) {
                D(2);
                strV = x87Var.w();
            } else {
                D(2);
                strV = x87Var.v();
            }
            jddVar.add(strV);
            if (x87Var.e()) {
                return;
            } else {
                iK = x87Var.k();
            }
        } while (iK == this.b);
        this.d = iK;
    }

    public void t(jdd jddVar, eed eedVar, tcd tcdVar) throws zzbtc {
        int iK;
        int i = this.b;
        if ((i & 7) != 2) {
            o1c.a();
            return;
        }
        do {
            Object objZza = eedVar.zza();
            E(objZza, eedVar, tcdVar);
            eedVar.a(objZza);
            jddVar.add(objZza);
            x87 x87Var = (x87) this.e;
            if (x87Var.e() || this.d != 0) {
                return;
            } else {
                iK = x87Var.k();
            }
        } while (iK == i);
        this.d = iK;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "";
            default:
                return super.toString();
        }
    }

    public void u(jdd jddVar, eed eedVar, tcd tcdVar) throws zzbtc {
        int iK;
        int i = this.b;
        if ((i & 7) != 3) {
            o1c.a();
            return;
        }
        do {
            Object objZza = eedVar.zza();
            F(objZza, eedVar, tcdVar);
            eedVar.a(objZza);
            jddVar.add(objZza);
            x87 x87Var = (x87) this.e;
            if (x87Var.e() || this.d != 0) {
                return;
            } else {
                iK = x87Var.k();
            }
        } while (iK == i);
        this.d = iK;
    }

    public void v(jdd jddVar) throws zzbtb {
        int iK;
        if ((this.b & 7) != 2) {
            o1c.a();
            return;
        }
        do {
            jddVar.add(M());
            x87 x87Var = (x87) this.e;
            if (x87Var.e()) {
                return;
            } else {
                iK = x87Var.k();
            }
        } while (iK == this.b);
        this.d = iK;
    }

    public void w(jdd jddVar) throws zzbtc {
        int iK;
        int iK2;
        x87 x87Var = (x87) this.e;
        boolean z = jddVar instanceof edd;
        int i = this.b;
        if (z) {
            edd eddVar = (edd) jddVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    o1c.a();
                    return;
                }
                int iF = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF) {
                    eddVar.zzh(x87Var.y());
                }
                H(iF);
                return;
            }
            do {
                eddVar.zzh(x87Var.y());
                if (x87Var.e()) {
                    return;
                } else {
                    iK2 = x87Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    o1c.a();
                    return;
                }
                int iF2 = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF2) {
                    jddVar.add(Integer.valueOf(x87Var.y()));
                }
                H(iF2);
                return;
            }
            do {
                jddVar.add(Integer.valueOf(x87Var.y()));
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void x(jdd jddVar) throws zzbtc {
        int iK;
        int iK2;
        x87 x87Var = (x87) this.e;
        boolean z = jddVar instanceof edd;
        int i = this.b;
        if (z) {
            edd eddVar = (edd) jddVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    o1c.a();
                    return;
                }
                int iF = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF) {
                    eddVar.zzh(x87Var.z());
                }
                H(iF);
                return;
            }
            do {
                eddVar.zzh(x87Var.z());
                if (x87Var.e()) {
                    return;
                } else {
                    iK2 = x87Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    o1c.a();
                    return;
                }
                int iF2 = x87Var.f() + x87Var.y();
                while (x87Var.f() < iF2) {
                    jddVar.add(Integer.valueOf(x87Var.z()));
                }
                H(iF2);
                return;
            }
            do {
                jddVar.add(Integer.valueOf(x87Var.z()));
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void y(jdd jddVar) throws zzbtc {
        int iK;
        x87 x87Var = (x87) this.e;
        boolean z = jddVar instanceof edd;
        int i = this.b;
        if (z) {
            edd eddVar = (edd) jddVar;
            int i2 = i & 7;
            if (i2 == 2) {
                int iY = x87Var.y();
                I(iY);
                int iF = x87Var.f() + iY;
                while (x87Var.f() < iF) {
                    eddVar.zzh(x87Var.A());
                }
                H(iF);
                return;
            }
            if (i2 != 5) {
                o1c.a();
                return;
            }
            do {
                eddVar.zzh(x87Var.A());
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iY2 = x87Var.y();
                I(iY2);
                int iF2 = x87Var.f() + iY2;
                while (x87Var.f() < iF2) {
                    jddVar.add(Integer.valueOf(x87Var.A()));
                }
                H(iF2);
                return;
            }
            if (i3 != 5) {
                o1c.a();
                return;
            }
            do {
                jddVar.add(Integer.valueOf(x87Var.A()));
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
        }
        this.d = iK;
    }

    public void z(jdd jddVar) throws zzbtc {
        int iK;
        int iK2;
        x87 x87Var = (x87) this.e;
        boolean z = jddVar instanceof rdd;
        int i = this.b;
        if (z) {
            rdd rddVar = (rdd) jddVar;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    o1c.a();
                    return;
                }
                int iY = x87Var.y();
                J(iY);
                int iF = x87Var.f() + iY;
                while (x87Var.f() < iF) {
                    rddVar.f(x87Var.B());
                }
                H(iF);
                return;
            }
            do {
                rddVar.f(x87Var.B());
                if (x87Var.e()) {
                    return;
                } else {
                    iK2 = x87Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    o1c.a();
                    return;
                }
                int iY2 = x87Var.y();
                J(iY2);
                int iF2 = x87Var.f() + iY2;
                while (x87Var.f() < iF2) {
                    jddVar.add(Long.valueOf(x87Var.B()));
                }
                H(iF2);
                return;
            }
            do {
                jddVar.add(Long.valueOf(x87Var.B()));
                if (x87Var.e()) {
                    return;
                } else {
                    iK = x87Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public y32(m0 m0Var) {
        this.a = 7;
        s34 s34VarA = w34.a(m0Var);
        String algorithmName = s34VarA.getAlgorithmName();
        this(m0Var, algorithmName.equals("SHAKE128") ? 32 : algorithmName.equals("SHAKE256") ? 64 : s34VarA.f());
    }

    public /* synthetic */ y32(int i) {
        this.a = i;
    }

    public /* synthetic */ y32(Object obj, int i) {
        this.a = i;
        this.e = obj;
    }

    public y32(x87 x87Var) {
        this.a = 8;
        this.d = 0;
        this.e = x87Var;
        x87Var.d = this;
    }

    public y32(RSAPublicKey rSAPublicKey, int i, int i2, int i3) throws GeneralSecurityException {
        this.a = 5;
        if (x7b.c(2)) {
            m2c.e(i);
            m2c.c(rSAPublicKey.getModulus().bitLength());
            m2c.d(rSAPublicKey.getPublicExponent());
            this.e = rSAPublicKey;
            this.b = i;
            this.c = i2;
            this.d = i3;
            return;
        }
        mn5.m("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        throw null;
    }

    public y32(int i, int i2, int i3, String str) {
        this.a = 0;
        this.b = i;
        this.c = i2;
        this.e = str;
        this.d = i3;
    }
}
