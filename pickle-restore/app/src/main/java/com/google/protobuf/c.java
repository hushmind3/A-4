package com.google.protobuf;

import defpackage.aw5;
import defpackage.az4;
import defpackage.d57;
import defpackage.f41;
import defpackage.fw0;
import defpackage.i41;
import defpackage.in3;
import defpackage.jgc;
import defpackage.lx5;
import defpackage.o64;
import defpackage.rl6;
import defpackage.tr2;
import defpackage.tt9;
import defpackage.yr4;
import defpackage.zx8;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final b a;
    public int b;
    public int c;
    public int d = 0;

    public c(b bVar) {
        Charset charset = lx5.a;
        this.a = bVar;
        bVar.c = this;
    }

    public static void B(int i) throws InvalidProtocolBufferException {
        if ((i & 3) != 0) {
            throw InvalidProtocolBufferException.d();
        }
    }

    public static void C(int i) throws InvalidProtocolBufferException {
        if ((i & 7) != 0) {
            throw InvalidProtocolBufferException.d();
        }
    }

    public final boolean A() {
        int i;
        b bVar = this.a;
        if (bVar.l() || (i = this.b) == this.c) {
            return false;
        }
        return bVar.O(i);
    }

    public final int a() throws InvalidProtocolBufferException {
        int iL = this.d;
        if (iL != 0) {
            this.b = iL;
            this.d = 0;
        } else {
            iL = this.a.L();
            this.b = iL;
        }
        if (iL == 0 || iL == this.c) {
            return Integer.MAX_VALUE;
        }
        return iL >>> 3;
    }

    public final void b(a aVar, tt9 tt9Var, yr4 yr4Var) throws InvalidProtocolBufferException.InvalidWireTypeException {
        z(3);
        c(aVar, tt9Var, yr4Var);
    }

    public final void c(Object obj, tt9 tt9Var, yr4 yr4Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            tt9Var.e(obj, this, yr4Var);
            if (this.b != this.c) {
                throw InvalidProtocolBufferException.d();
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public final void d(Object obj, tt9 tt9Var, yr4 yr4Var) throws InvalidProtocolBufferException {
        b bVar = this.a;
        int iS = bVar.S();
        if (bVar.b >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iU = bVar.u(iS);
        bVar.b++;
        tt9Var.e(obj, this, yr4Var);
        if (bVar.Y != 0) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
        bVar.b--;
        bVar.Z = iU;
        bVar.V();
    }

    public final void e(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof fw0;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Boolean.valueOf(bVar.v()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Boolean.valueOf(bVar.v()));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        fw0 fw0Var = (fw0) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                fw0Var.c(bVar.v());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            fw0Var.c(bVar.v());
        } while (bVar.k() < iK2);
        y(iK2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    public final f41 f() throws InvalidProtocolBufferException {
        byte[] bArrCopyOfRange;
        z(2);
        b bVar = this.a;
        byte[] bArr = bVar.d;
        int iS = bVar.S();
        if (iS > 0) {
            int i = bVar.e;
            int i2 = bVar.g;
            if (iS <= i - i2) {
                f41 f41VarF = i41.f(bArr, i2, iS);
                bVar.g += iS;
                return f41VarF;
            }
        }
        if (iS == 0) {
            return i41.b;
        }
        if (iS > 0) {
            int i3 = bVar.e;
            int i4 = bVar.g;
            if (iS <= i3 - i4) {
                int i5 = iS + i4;
                bVar.g = i5;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
            } else {
                if (iS <= 0) {
                    throw InvalidProtocolBufferException.e();
                }
                if (iS == 0) {
                    throw InvalidProtocolBufferException.c();
                }
                bArrCopyOfRange = lx5.b;
            }
        } else {
            if (iS <= 0) {
                throw InvalidProtocolBufferException.e();
            }
            if (iS == 0) {
                throw InvalidProtocolBufferException.c();
            }
            bArrCopyOfRange = lx5.b;
        }
        f41 f41Var = i41.b;
        return new f41(bArrCopyOfRange);
    }

    public final void g(List list) throws InvalidProtocolBufferException {
        int iL;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(f());
            b bVar = this.a;
            if (bVar.l()) {
                return;
            } else {
                iL = bVar.L();
            }
        } while (iL == this.b);
        this.d = iL;
    }

    public final void h(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof o64;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Double.valueOf(Double.longBitsToDouble(bVar.R())));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iS = bVar.S();
            C(iS);
            int iK = bVar.k() + iS;
            do {
                list.add(Double.valueOf(Double.longBitsToDouble(bVar.R())));
            } while (bVar.k() < iK);
            return;
        }
        o64 o64Var = (o64) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                o64Var.c(Double.longBitsToDouble(bVar.R()));
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iS2 = bVar.S();
        C(iS2);
        int iK2 = bVar.k() + iS2;
        do {
            o64Var.c(Double.longBitsToDouble(bVar.R()));
        } while (bVar.k() < iK2);
    }

    public final void i(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof aw5;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(bVar.S()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Integer.valueOf(bVar.S()));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        aw5 aw5Var = (aw5) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                aw5Var.c(bVar.S());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            aw5Var.c(bVar.S());
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final Object j(jgc jgcVar, Class cls, yr4 yr4Var) throws InvalidProtocolBufferException {
        int iOrdinal = jgcVar.ordinal();
        b bVar = this.a;
        switch (iOrdinal) {
            case 0:
                z(1);
                return Double.valueOf(Double.longBitsToDouble(bVar.R()));
            case 1:
                z(5);
                return Float.valueOf(Float.intBitsToFloat(bVar.Q()));
            case 2:
                z(0);
                return Long.valueOf(bVar.T());
            case 3:
                z(0);
                return Long.valueOf(bVar.T());
            case 4:
                z(0);
                return Integer.valueOf(bVar.S());
            case 5:
                z(1);
                return Long.valueOf(bVar.R());
            case 6:
                z(5);
                return Integer.valueOf(bVar.Q());
            case 7:
                z(0);
                return Boolean.valueOf(bVar.v());
            case 8:
                return v();
            case 9:
            default:
                in3.n("unsupported field type.");
                return null;
            case 10:
                z(2);
                tt9 tt9VarA = zx8.c.a(cls);
                e eVarD = tt9VarA.d();
                d(eVarD, tt9VarA, yr4Var);
                tt9VarA.b(eVarD);
                return eVarD;
            case 11:
                return f();
            case 12:
                z(0);
                return Integer.valueOf(bVar.S());
            case 13:
                z(0);
                return Integer.valueOf(bVar.S());
            case 14:
                z(5);
                return Integer.valueOf(bVar.Q());
            case 15:
                z(1);
                return Long.valueOf(bVar.R());
            case 16:
                z(0);
                return Integer.valueOf(tr2.h(bVar.S()));
            case 17:
                z(0);
                return Long.valueOf(tr2.j(bVar.T()));
        }
    }

    public final void k(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof aw5;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iS = bVar.S();
                B(iS);
                int iK = bVar.k() + iS;
                do {
                    list.add(Integer.valueOf(bVar.Q()));
                } while (bVar.k() < iK);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            do {
                list.add(Integer.valueOf(bVar.Q()));
                if (bVar.l()) {
                    return;
                } else {
                    iL = bVar.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        aw5 aw5Var = (aw5) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iS2 = bVar.S();
            B(iS2);
            int iK2 = bVar.k() + iS2;
            do {
                aw5Var.c(bVar.Q());
            } while (bVar.k() < iK2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            aw5Var.c(bVar.Q());
            if (bVar.l()) {
                return;
            } else {
                iL2 = bVar.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public final void l(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof d57;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(bVar.R()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iS = bVar.S();
            C(iS);
            int iK = bVar.k() + iS;
            do {
                list.add(Long.valueOf(bVar.R()));
            } while (bVar.k() < iK);
            return;
        }
        d57 d57Var = (d57) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                d57Var.c(bVar.R());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iS2 = bVar.S();
        C(iS2);
        int iK2 = bVar.k() + iS2;
        do {
            d57Var.c(bVar.R());
        } while (bVar.k() < iK2);
    }

    public final void m(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof az4;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iS = bVar.S();
                B(iS);
                int iK = bVar.k() + iS;
                do {
                    list.add(Float.valueOf(Float.intBitsToFloat(bVar.Q())));
                } while (bVar.k() < iK);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            do {
                list.add(Float.valueOf(Float.intBitsToFloat(bVar.Q())));
                if (bVar.l()) {
                    return;
                } else {
                    iL = bVar.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        az4 az4Var = (az4) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iS2 = bVar.S();
            B(iS2);
            int iK2 = bVar.k() + iS2;
            do {
                az4Var.c(Float.intBitsToFloat(bVar.Q()));
            } while (bVar.k() < iK2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            az4Var.c(Float.intBitsToFloat(bVar.Q()));
            if (bVar.l()) {
                return;
            } else {
                iL2 = bVar.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public final void n(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof aw5;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(bVar.S()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Integer.valueOf(bVar.S()));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        aw5 aw5Var = (aw5) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                aw5Var.c(bVar.S());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            aw5Var.c(bVar.S());
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final void o(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof d57;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(bVar.T()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Long.valueOf(bVar.T()));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        d57 d57Var = (d57) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                d57Var.c(bVar.T());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            d57Var.c(bVar.T());
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final void p(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof aw5;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iS = bVar.S();
                B(iS);
                int iK = bVar.k() + iS;
                do {
                    list.add(Integer.valueOf(bVar.Q()));
                } while (bVar.k() < iK);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            do {
                list.add(Integer.valueOf(bVar.Q()));
                if (bVar.l()) {
                    return;
                } else {
                    iL = bVar.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        aw5 aw5Var = (aw5) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iS2 = bVar.S();
            B(iS2);
            int iK2 = bVar.k() + iS2;
            do {
                aw5Var.c(bVar.Q());
            } while (bVar.k() < iK2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            aw5Var.c(bVar.Q());
            if (bVar.l()) {
                return;
            } else {
                iL2 = bVar.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public final void q(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof d57;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(bVar.R()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iS = bVar.S();
            C(iS);
            int iK = bVar.k() + iS;
            do {
                list.add(Long.valueOf(bVar.R()));
            } while (bVar.k() < iK);
            return;
        }
        d57 d57Var = (d57) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                d57Var.c(bVar.R());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iS2 = bVar.S();
        C(iS2);
        int iK2 = bVar.k() + iS2;
        do {
            d57Var.c(bVar.R());
        } while (bVar.k() < iK2);
    }

    public final void r(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof aw5;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(tr2.h(bVar.S())));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Integer.valueOf(tr2.h(bVar.S())));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        aw5 aw5Var = (aw5) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                aw5Var.c(tr2.h(bVar.S()));
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            aw5Var.c(tr2.h(bVar.S()));
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final void s(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof d57;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(tr2.j(bVar.T())));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Long.valueOf(tr2.j(bVar.T())));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        d57 d57Var = (d57) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                d57Var.c(tr2.j(bVar.T()));
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            d57Var.c(tr2.j(bVar.T()));
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final String t() throws InvalidProtocolBufferException {
        z(2);
        b bVar = this.a;
        int iS = bVar.S();
        if (iS > 0) {
            int i = bVar.e;
            int i2 = bVar.g;
            if (iS <= i - i2) {
                String str = new String(bVar.d, i2, iS, lx5.a);
                bVar.g += iS;
                return str;
            }
        }
        if (iS == 0) {
            return "";
        }
        if (iS < 0) {
            throw InvalidProtocolBufferException.c();
        }
        throw InvalidProtocolBufferException.e();
    }

    public final void u(List list, boolean z) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        boolean z2 = list instanceof rl6;
        b bVar = this.a;
        if (!z2 || z) {
            do {
                list.add(z ? v() : t());
                if (bVar.l()) {
                    return;
                } else {
                    iL = bVar.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        rl6 rl6Var = (rl6) list;
        do {
            rl6Var.m(f());
            if (bVar.l()) {
                return;
            } else {
                iL2 = bVar.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public final String v() throws InvalidProtocolBufferException {
        z(2);
        b bVar = this.a;
        int iS = bVar.S();
        if (iS > 0) {
            int i = bVar.e;
            int i2 = bVar.g;
            if (iS <= i - i2) {
                String strC = o.a.c(bVar.d, i2, iS);
                bVar.g += iS;
                return strC;
            }
        }
        if (iS == 0) {
            return "";
        }
        if (iS <= 0) {
            throw InvalidProtocolBufferException.c();
        }
        throw InvalidProtocolBufferException.e();
    }

    public final void w(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof aw5;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(bVar.S()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Integer.valueOf(bVar.S()));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        aw5 aw5Var = (aw5) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                aw5Var.c(bVar.S());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            aw5Var.c(bVar.S());
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final void x(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof d57;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(bVar.T()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Long.valueOf(bVar.T()));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        d57 d57Var = (d57) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                d57Var.c(bVar.T());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            d57Var.c(bVar.T());
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final void y(int i) throws InvalidProtocolBufferException {
        if (this.a.k() != i) {
            throw InvalidProtocolBufferException.e();
        }
    }

    public final void z(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.b & 7) != i) {
            throw InvalidProtocolBufferException.b();
        }
    }
}
