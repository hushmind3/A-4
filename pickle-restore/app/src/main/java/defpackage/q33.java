package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class q33 implements k33 {
    public final dr7 A1;
    public dr7 B1;
    public boolean C1;
    public ela D1;
    public bg8 E1;
    public q33 F1;
    public int G1;
    public final jc5 H1;
    public final yk3 I1;
    public final f95 J1;
    public int K1;
    public final er7 X;
    public final er7 Y;
    public final dr7 Z;
    public final l33 a;
    public final g1 b;
    public final AtomicReference c = new AtomicReference(null);
    public final Object d = new Object();
    public final hr7 e;
    public final opa f;
    public final dr7 g;
    public final tn1 y1;
    public final tn1 z1;

    public q33(l33 l33Var, g1 g1Var) {
        this.a = l33Var;
        this.b = g1Var;
        hr7 hr7Var = new hr7(new er7());
        this.e = hr7Var;
        opa opaVar = new opa();
        if (l33Var.d()) {
            opaVar.y1 = new bq7();
        }
        if (l33Var.f()) {
            opaVar.c();
        }
        this.f = opaVar;
        this.g = plc.c();
        this.X = new er7();
        this.Y = new er7();
        this.Z = plc.c();
        tn1 tn1Var = new tn1();
        this.y1 = tn1Var;
        tn1 tn1Var2 = new tn1();
        this.z1 = tn1Var2;
        this.A1 = plc.c();
        this.B1 = plc.c();
        jc5 jc5Var = new jc5(l33Var, 18);
        this.H1 = jc5Var;
        this.I1 = new yk3(2);
        f95 f95Var = new f95(g1Var, l33Var, qpa.a(opaVar), hr7Var, tn1Var, tn1Var2, jc5Var, this);
        l33Var.p(f95Var);
        this.J1 = f95Var;
    }

    public final void A(kotlin.jvm.functions.Function2<Object, Object, Object> q75Var) {
        boolean zJ = j();
        q();
        l33 l33Var = this.a;
        if (!zJ) {
            l33Var.a(this, q75Var);
            return;
        }
        f95 f95Var = this.J1;
        f95Var.z = 0;
        f95Var.y = true;
        l33Var.a(this, q75Var);
        f95Var.v();
    }

    @Override // defpackage.k33
    public final void a() {
        synchronized (this.d) {
            try {
                if (this.J1.F) {
                    kq8.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.K1 != 3) {
                    this.K1 = 3;
                    tn1 tn1Var = this.J1.L;
                    if (tn1Var != null) {
                        f(tn1Var);
                    }
                    boolean z = this.f.b == 0;
                    if (!z || !this.e.a.g()) {
                        yk3 yk3Var = this.I1;
                        try {
                            yk3Var.i(this.e, this.J1.E());
                            if (!z) {
                                opa opaVar = this.f;
                                yk3 yk3Var2 = this.I1;
                                rpa rpaVarH = opaVar.h();
                                try {
                                    rpaVarH.m(rpaVarH.t, new zn(yk3Var2, 18));
                                    rpaVarH.G();
                                    rpaVarH.e(true);
                                    this.b.a();
                                    this.b.m();
                                    yk3Var.d();
                                } catch (Throwable th) {
                                    rpaVarH.e(false);
                                    throw th;
                                }
                            }
                            yk3Var.c();
                            yk3Var.b();
                        } catch (Throwable th2) {
                            yk3Var.b();
                            throw th2;
                        }
                    }
                    f95 f95Var = this.J1;
                    f95Var.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        f95Var.b.u(f95Var);
                        f95Var.E.clear();
                        f95Var.s.clear();
                        f95Var.e.a.e();
                        f95Var.v = null;
                        f95Var.a.a();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.a.v(this);
    }

    public final void b() {
        this.c.set(null);
        this.y1.a.e();
        this.z1.a.e();
        hr7 hr7Var = this.e;
        if (hr7Var.a.g()) {
            return;
        }
        yk3 yk3Var = this.I1;
        try {
            yk3Var.i(hr7Var, this.J1.E());
            yk3Var.c();
        } finally {
            yk3Var.b();
        }
    }

    public final void c(Object obj, boolean z) {
        Object objG = this.g.g(obj);
        if (objG == null) {
            return;
        }
        boolean z2 = objG instanceof er7;
        h26 h26Var = h26.a;
        er7 er7Var = this.X;
        er7 er7Var2 = this.Y;
        dr7 dr7Var = this.A1;
        if (!z2) {
            c69 c69Var = (c69) objG;
            if (plc.d(dr7Var, obj, c69Var) || c69Var.b(obj) == h26Var) {
                return;
            }
            if (c69Var.g == null || z) {
                er7Var.a(c69Var);
                return;
            } else {
                er7Var2.a(c69Var);
                return;
            }
        }
        er7 er7Var3 = (er7) objG;
        Object[] objArr = er7Var3.b;
        long[] jArr = er7Var3.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        c69 c69Var2 = (c69) objArr[(i << 3) + i3];
                        if (!plc.d(dr7Var, obj, c69Var2) && c69Var2.b(obj) != h26Var) {
                            if (c69Var2.g == null || z) {
                                er7Var.a(c69Var2);
                            } else {
                                er7Var2.a(c69Var2);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:220:0x0122 A[EDGE_INSN: B:220:0x0122->B:215:0x0122 BREAK  A[LOOP:13: B:63:0x0151->B:74:0x0185], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0185 A[LOOP:13: B:63:0x0151->B:74:0x0185, LOOP_END] */
    public final void d(Set set, boolean z) {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        boolean zC;
        long[] jArr3;
        long j5;
        long[] jArr4;
        long[] jArr5;
        long j6;
        boolean zG;
        long[] jArr6;
        long j7;
        long[] jArr7;
        long[] jArr8;
        char c2;
        long j8;
        int i;
        int i2;
        boolean z2 = set instanceof ot9;
        dr7 dr7Var = this.Z;
        Object obj = null;
        int i3 = 8;
        if (z2) {
            er7 er7Var = ((ot9) set).a;
            Object[] objArr = er7Var.b;
            long[] jArr9 = er7Var.a;
            int length = jArr9.length - 2;
            if (length >= 0) {
                int i4 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr9[i4];
                    char c3 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i4 << 3) + i6];
                                c2 = c3;
                                if (obj2 instanceof c69) {
                                    ((c69) obj2).b(obj);
                                } else {
                                    c(obj2, z);
                                    Object objG = dr7Var.g(obj2);
                                    if (objG != null) {
                                        if (objG instanceof er7) {
                                            er7 er7Var2 = (er7) objG;
                                            Object[] objArr2 = er7Var2.b;
                                            long[] jArr10 = er7Var2.a;
                                            int length2 = jArr10.length - 2;
                                            if (length2 >= 0) {
                                                int i7 = i3;
                                                i = length;
                                                int i8 = 0;
                                                while (true) {
                                                    long j10 = jArr10[i8];
                                                    j8 = j9;
                                                    long[] jArr11 = jArr10;
                                                    if ((((~j10) << c2) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                                        int i10 = 0;
                                                        while (i10 < i9) {
                                                            if ((j10 & 255) < 128) {
                                                                c((xz3) objArr2[(i8 << 3) + i10], z);
                                                            }
                                                            j10 >>= i7;
                                                            i10++;
                                                            jArr9 = jArr9;
                                                        }
                                                        jArr8 = jArr9;
                                                        if (i9 != i7) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr8 = jArr9;
                                                    }
                                                    if (i8 == length2) {
                                                        break;
                                                    }
                                                    i8++;
                                                    jArr10 = jArr11;
                                                    j9 = j8;
                                                    jArr9 = jArr8;
                                                    i7 = 8;
                                                }
                                            }
                                        } else {
                                            jArr8 = jArr9;
                                            j8 = j9;
                                            i = length;
                                            c((xz3) objG, z);
                                        }
                                    }
                                    i2 = 8;
                                }
                                jArr8 = jArr9;
                                j8 = j9;
                                i = length;
                                i2 = 8;
                            } else {
                                jArr8 = jArr9;
                                c2 = c3;
                                j8 = j9;
                                i = length;
                                i2 = i3;
                            }
                            j9 = j8 >> i2;
                            i6++;
                            length = i;
                            i3 = i2;
                            c3 = c2;
                            jArr9 = jArr8;
                            obj = null;
                        }
                        jArr7 = jArr9;
                        c = c3;
                        int i11 = length;
                        if (i5 != i3) {
                            break;
                        } else {
                            length = i11;
                        }
                    } else {
                        jArr7 = jArr9;
                        c = 7;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr9 = jArr7;
                    obj = null;
                    i3 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof c69) {
                    ((c69) obj3).b(null);
                } else {
                    c(obj3, z);
                    Object objG2 = dr7Var.g(obj3);
                    if (objG2 != null) {
                        if (objG2 instanceof er7) {
                            er7 er7Var3 = (er7) objG2;
                            Object[] objArr3 = er7Var3.b;
                            long[] jArr12 = er7Var3.a;
                            int length3 = jArr12.length - 2;
                            if (length3 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j11 = jArr12[i12];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length3) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length3)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j11 & 255) < 128) {
                                                c((xz3) objArr3[(i12 << 3) + i14], z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        } else if (i12 != length3) {
                                            break;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            }
                        } else {
                            c((xz3) objG2, z);
                        }
                    }
                }
            }
        }
        dr7 dr7Var2 = this.g;
        er7 er7Var4 = this.X;
        if (z) {
            er7 er7Var5 = this.Y;
            if (er7Var5.h()) {
                long[] jArr13 = dr7Var2.a;
                int length4 = jArr13.length - 2;
                if (length4 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j12 = jArr13[i15];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i16 = 8 - ((~(i15 - length4)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j12 & j2) < j) {
                                    int i18 = (i15 << 3) + i17;
                                    Object obj4 = dr7Var2.b[i18];
                                    Object obj5 = dr7Var2.c[i18];
                                    if (obj5 instanceof er7) {
                                        er7 er7Var6 = (er7) obj5;
                                        Object[] objArr4 = er7Var6.b;
                                        long[] jArr14 = er7Var6.a;
                                        int length5 = jArr14.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i19 = 0;
                                            while (true) {
                                                long j13 = jArr14[i19];
                                                Object[] objArr5 = objArr4;
                                                long[] jArr15 = jArr14;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                                    int i21 = 0;
                                                    while (i21 < i20) {
                                                        if ((j13 & j2) < j) {
                                                            jArr6 = jArr13;
                                                            int i22 = (i19 << 3) + i21;
                                                            j7 = j13;
                                                            c69 c69Var = (c69) objArr5[i22];
                                                            if (er7Var5.c(c69Var) || er7Var4.c(c69Var)) {
                                                                er7Var6.m(i22);
                                                            }
                                                        } else {
                                                            jArr6 = jArr13;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                        i21++;
                                                        jArr13 = jArr6;
                                                    }
                                                    jArr5 = jArr13;
                                                    if (i20 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr13;
                                                }
                                                if (i19 == length5) {
                                                    break;
                                                }
                                                i19++;
                                                objArr4 = objArr5;
                                                jArr14 = jArr15;
                                                jArr13 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr13;
                                            j6 = j12;
                                        }
                                        zG = er7Var6.g();
                                    } else {
                                        jArr5 = jArr13;
                                        j6 = j12;
                                        obj5.getClass();
                                        c69 c69Var2 = (c69) obj5;
                                        zG = er7Var5.c(c69Var2) || er7Var4.c(c69Var2);
                                    }
                                    if (zG) {
                                        dr7Var2.l(i18);
                                    }
                                } else {
                                    jArr5 = jArr13;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i17++;
                                jArr13 = jArr5;
                            }
                            jArr4 = jArr13;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            jArr4 = jArr13;
                        }
                        if (i15 == length4) {
                            break;
                        }
                        i15++;
                        jArr13 = jArr4;
                    }
                }
                er7Var5.b();
                i();
                return;
            }
        }
        if (er7Var4.h()) {
            long[] jArr16 = dr7Var2.a;
            int length6 = jArr16.length - 2;
            if (length6 >= 0) {
                int i23 = 0;
                while (true) {
                    long j14 = jArr16[i23];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i24 = 8 - ((~(i23 - length6)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j14 & j2) < j) {
                                int i26 = (i23 << 3) + i25;
                                Object obj6 = dr7Var2.b[i26];
                                Object obj7 = dr7Var2.c[i26];
                                if (obj7 instanceof er7) {
                                    er7 er7Var7 = (er7) obj7;
                                    Object[] objArr6 = er7Var7.b;
                                    long[] jArr17 = er7Var7.a;
                                    int length7 = jArr17.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i27 = 0;
                                        while (true) {
                                            long j15 = jArr17[i27];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr18 = jArr17;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i28 = 8 - ((~(i27 - length7)) >>> 31);
                                                int i29 = 0;
                                                while (i29 < i28) {
                                                    if ((j15 & j2) < j) {
                                                        jArr3 = jArr16;
                                                        int i30 = (i27 << 3) + i29;
                                                        j5 = j15;
                                                        if (er7Var4.c((c69) objArr7[i30])) {
                                                            er7Var7.m(i30);
                                                        }
                                                    } else {
                                                        jArr3 = jArr16;
                                                        j5 = j15;
                                                    }
                                                    j15 = j5 >> 8;
                                                    i29++;
                                                    jArr16 = jArr3;
                                                }
                                                jArr2 = jArr16;
                                                if (i28 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr16;
                                            }
                                            if (i27 == length7) {
                                                break;
                                            }
                                            i27++;
                                            objArr6 = objArr7;
                                            jArr17 = jArr18;
                                            jArr16 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr16;
                                        j4 = j14;
                                    }
                                    zC = er7Var7.g();
                                } else {
                                    jArr2 = jArr16;
                                    j4 = j14;
                                    obj7.getClass();
                                    zC = er7Var4.c((c69) obj7);
                                }
                                if (zC) {
                                    dr7Var2.l(i26);
                                }
                            } else {
                                jArr2 = jArr16;
                                j4 = j14;
                            }
                            j14 = j4 >> 8;
                            i25++;
                            jArr16 = jArr2;
                        }
                        jArr = jArr16;
                        if (i24 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr16;
                    }
                    if (i23 == length6) {
                        break;
                    }
                    i23++;
                    jArr16 = jArr;
                }
            }
            i();
            er7Var4.b();
        }
    }

    public final void e() {
        synchronized (this.d) {
            try {
                f(this.y1);
                o();
            } catch (Throwable th) {
                try {
                    if (!this.e.a.g()) {
                        yk3 yk3Var = this.I1;
                        try {
                            yk3Var.i(this.e, this.J1.E());
                            yk3Var.c();
                        } finally {
                            yk3Var.b();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    b();
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0136 A[EDGE_INSN: B:160:0x0136->B:78:0x0136 BREAK  A[LOOP:2: B:146:0x00e9->B:76:0x012c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x012c A[Catch: all -> 0x011c, LOOP:2: B:146:0x00e9->B:76:0x012c, LOOP_END, TryCatch #6 {all -> 0x011c, blocks: (B:60:0x00e9, B:62:0x00f8, B:64:0x0102, B:66:0x0108, B:68:0x0118, B:72:0x0121, B:78:0x0136, B:86:0x0158, B:89:0x016b, B:76:0x012c, B:81:0x0140, B:95:0x0189, B:97:0x0195), top: B:146:0x00e9 }] */
    public final void f(tn1 tn1Var) throws Throwable {
        yk3 yk3Var;
        long[] jArr;
        int i;
        long[] jArr2;
        yk3 yk3Var2;
        long j;
        char c;
        long j2;
        int i2;
        boolean zG;
        long j3;
        tn1 tn1Var2 = this.z1;
        f95 f95Var = this.J1;
        o33 o33VarE = f95Var.E();
        yk3 yk3Var3 = this.I1;
        yk3Var3.i(this.e, o33VarE);
        try {
            if (tn1Var.a.g()) {
                try {
                    if (tn1Var2.a.g() && this.E1 == null) {
                        yk3Var3.c();
                    }
                    return;
                } finally {
                    yk3Var3.b();
                }
            }
            bg8 bg8Var = this.E1;
            z20 z20Var = bg8Var != null ? bg8Var.l : this.b;
            try {
                Trace.beginSection(z20Var.equals(bg8Var != null ? bg8Var.l : null) ? "Compose:recordChanges" : "Compose:applyChanges");
                try {
                    bg8 bg8Var2 = this.E1;
                    yk3 yk3Var4 = bg8Var2 != null ? bg8Var2.k : yk3Var3;
                    opa opaVar = this.f;
                    o33 o33VarE2 = f95Var.E();
                    rpa rpaVarH = qpa.a(opaVar).h();
                    int i3 = 0;
                    try {
                        tn1Var.d(z20Var, rpaVarH, yk3Var4, o33VarE2);
                        rpaVarH.e(true);
                        z20Var.m();
                        Trace.endSection();
                        yk3Var3.d();
                        yk3Var3.e();
                        if (this.C1) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.C1 = false;
                                dr7 dr7Var = this.g;
                                long[] jArr3 = dr7Var.a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i4 = 0;
                                    while (true) {
                                        long j4 = jArr3[i4];
                                        char c2 = 7;
                                        long j5 = -9187201950435737472L;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i5 = 8;
                                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                                            int i7 = i3;
                                            while (i7 < i6) {
                                                if ((j4 & 255) < 128) {
                                                    c = c2;
                                                    int i8 = (i4 << 3) + i7;
                                                    j2 = j5;
                                                    Object obj = dr7Var.b[i8];
                                                    Object obj2 = dr7Var.c[i8];
                                                    if (obj2 instanceof er7) {
                                                        er7 er7Var = (er7) obj2;
                                                        Object[] objArr = er7Var.b;
                                                        long[] jArr4 = er7Var.a;
                                                        int i9 = i5;
                                                        int length2 = jArr4.length - 2;
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        yk3Var2 = yk3Var3;
                                                        if (length2 >= 0) {
                                                            int i10 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j6 = jArr4[i10];
                                                                    j = j4;
                                                                    long[] jArr5 = jArr4;
                                                                    if ((((~j6) << c) & j6 & j2) == j2) {
                                                                        if (i10 != length2) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i10++;
                                                                        jArr4 = jArr5;
                                                                        j4 = j;
                                                                        i9 = 8;
                                                                    } else {
                                                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                                        for (int i12 = 0; i12 < i11; i12++) {
                                                                            if ((j6 & 255) < 128) {
                                                                                j3 = j6;
                                                                                int i13 = (i10 << 3) + i12;
                                                                                if (!((c69) objArr[i13]).a()) {
                                                                                    er7Var.m(i13);
                                                                                }
                                                                            } else {
                                                                                j3 = j6;
                                                                            }
                                                                            j6 = j3 >> i9;
                                                                        }
                                                                        if (i11 != i9) {
                                                                            break;
                                                                        }
                                                                        if (i10 != length2) {
                                                                            break;
                                                                        }
                                                                        i10++;
                                                                        jArr4 = jArr5;
                                                                        j4 = j;
                                                                        i9 = 8;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            j = j4;
                                                        }
                                                        zG = er7Var.g();
                                                    } else {
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        yk3Var2 = yk3Var3;
                                                        j = j4;
                                                        obj2.getClass();
                                                        zG = !((c69) obj2).a();
                                                    }
                                                    if (zG) {
                                                        dr7Var.l(i8);
                                                    }
                                                    i2 = 8;
                                                } else {
                                                    i = i7;
                                                    jArr2 = jArr3;
                                                    yk3Var2 = yk3Var3;
                                                    j = j4;
                                                    c = c2;
                                                    j2 = j5;
                                                    i2 = i5;
                                                }
                                                j4 = j >> i2;
                                                i7 = i + 1;
                                                i5 = i2;
                                                c2 = c;
                                                j5 = j2;
                                                yk3Var3 = yk3Var2;
                                                jArr3 = jArr2;
                                            }
                                            jArr = jArr3;
                                            yk3Var = yk3Var3;
                                            if (i6 != i5) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr3;
                                            yk3Var = yk3Var3;
                                        }
                                        if (i4 == length) {
                                            break;
                                        }
                                        i4++;
                                        yk3Var3 = yk3Var;
                                        jArr3 = jArr;
                                        i3 = 0;
                                    }
                                } else {
                                    yk3Var = yk3Var3;
                                }
                                i();
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            yk3Var = yk3Var3;
                        }
                        try {
                            if (tn1Var2.a.g() && this.E1 == null) {
                                yk3Var.c();
                            }
                            return;
                        } finally {
                            yk3Var.b();
                        }
                    } catch (Throwable th3) {
                        try {
                            rpaVarH.e(false);
                            throw th3;
                        } catch (Throwable th4) {
                            th = th4;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        try {
            if (tn1Var2.a.g() && this.E1 == null) {
                yk3Var3.c();
            }
            throw th;
        } finally {
            yk3Var3.b();
        }
    }

    public final void g() {
        synchronized (this.d) {
            try {
                tn1 tn1Var = this.z1;
                tn1Var.getClass();
                if (!tn1Var.a.g()) {
                    f(this.z1);
                }
            } catch (Throwable th) {
                try {
                    if (!this.e.a.g()) {
                        yk3 yk3Var = this.I1;
                        try {
                            yk3Var.i(this.e, this.J1.E());
                            yk3Var.c();
                        } finally {
                            yk3Var.b();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    b();
                    throw th2;
                }
            }
        }
    }

    public final void h() {
        synchronized (this.d) {
            try {
                this.J1.v = null;
                if (!this.e.a.g()) {
                    yk3 yk3Var = this.I1;
                    try {
                        yk3Var.i(this.e, this.J1.E());
                        yk3Var.c();
                        yk3Var.b();
                    } catch (Throwable th) {
                        yk3Var.b();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    if (!this.e.a.g()) {
                        yk3 yk3Var2 = this.I1;
                        try {
                            yk3Var2.i(this.e, this.J1.E());
                            yk3Var2.c();
                        } finally {
                            yk3Var2.b();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    b();
                    throw th3;
                }
            }
        }
    }

    public final void i() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        long j4;
        char c2;
        long j5;
        long j6;
        int i3;
        boolean zG;
        int i4;
        int i5;
        dr7 dr7Var = this.Z;
        long[] jArr3 = dr7Var.a;
        int length = jArr3.length - 2;
        long j7 = 255;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j9 = jArr3[i7];
                j3 = 128;
                if ((((~j9) << c3) & j9 & j8) != j8) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j9 & j7) < 128) {
                            j4 = j7;
                            int i10 = (i7 << 3) + i9;
                            Object obj = dr7Var.b[i10];
                            Object obj2 = dr7Var.c[i10];
                            c2 = c3;
                            boolean z = obj2 instanceof er7;
                            j5 = j8;
                            dr7 dr7Var2 = this.g;
                            if (z) {
                                er7 er7Var = (er7) obj2;
                                Object[] objArr = er7Var.b;
                                long[] jArr4 = er7Var.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i11 = i6;
                                    j6 = j9;
                                    int i12 = 0;
                                    while (true) {
                                        long j10 = jArr4[i12];
                                        jArr2 = jArr3;
                                        i = length;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j10 & j4) < 128) {
                                                    i4 = i14;
                                                    int i15 = (i12 << 3) + i4;
                                                    i5 = i9;
                                                    if (!dr7Var2.c((xz3) objArr[i15])) {
                                                        er7Var.m(i15);
                                                    }
                                                } else {
                                                    i4 = i14;
                                                    i5 = i9;
                                                }
                                                j10 >>= i11;
                                                i14 = i4 + 1;
                                                i9 = i5;
                                            }
                                            i2 = i9;
                                            if (i13 != i11) {
                                                break;
                                            }
                                        } else {
                                            i2 = i9;
                                        }
                                        if (i12 == length2) {
                                            break;
                                        }
                                        i12++;
                                        jArr3 = jArr2;
                                        length = i;
                                        i9 = i2;
                                        i11 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i = length;
                                    i2 = i9;
                                    j6 = j9;
                                }
                                zG = er7Var.g();
                            } else {
                                jArr2 = jArr3;
                                i = length;
                                i2 = i9;
                                j6 = j9;
                                obj2.getClass();
                                zG = !dr7Var2.c((xz3) obj2);
                            }
                            if (zG) {
                                dr7Var.l(i10);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr3;
                            i = length;
                            i2 = i9;
                            j4 = j7;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i3 = i6;
                        }
                        j9 = j6 >> i3;
                        i9 = i2 + 1;
                        i6 = i3;
                        c3 = c2;
                        j7 = j4;
                        j8 = j5;
                        jArr3 = jArr2;
                        length = i;
                    }
                    jArr = jArr3;
                    int i16 = length;
                    j = j7;
                    c = c3;
                    j2 = j8;
                    if (i8 != i6) {
                        break;
                    } else {
                        length = i16;
                    }
                } else {
                    jArr = jArr3;
                    j = j7;
                    c = c3;
                    j2 = j8;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c3 = c;
                j7 = j;
                j8 = j2;
                jArr3 = jArr;
                i6 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        er7 er7Var2 = this.Y;
        if (!er7Var2.h()) {
            return;
        }
        Object[] objArr2 = er7Var2.b;
        long[] jArr5 = er7Var2.a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j11 = jArr5[i17];
            if ((((~j11) << c) & j11 & j2) != j2) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j11 & j) < j3) {
                        int i20 = (i17 << 3) + i19;
                        if (((c69) objArr2[i20]).g == null) {
                            er7Var2.m(i20);
                        }
                    }
                    j11 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    public final boolean j() {
        boolean z;
        synchronized (this.d) {
            z = true;
            if (this.K1 != 1) {
                z = false;
            }
            if (z) {
                this.K1 = 0;
            }
        }
        return z;
    }

    public final void k(kotlin.jvm.functions.Function2<Object, Object, Object> q75Var) {
        try {
            synchronized (this.d) {
                n();
                dr7 dr7Var = this.B1;
                this.B1 = plc.c();
                try {
                    f95 f95Var = this.J1;
                    ela elaVar = this.D1;
                    if (!f95Var.e.a.g()) {
                        p23.a("Expected applyChanges() to have been called");
                    }
                    f95Var.P = elaVar;
                    try {
                        f95Var.o(dr7Var, q75Var);
                        f95Var.P = null;
                    } catch (Throwable th) {
                        f95Var.P = null;
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.B1 = dr7Var;
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                if (!this.e.a.g()) {
                    yk3 yk3Var = this.I1;
                    try {
                        yk3Var.i(this.e, this.J1.E());
                        yk3Var.c();
                    } finally {
                        yk3Var.b();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                b();
                throw th4;
            }
        }
    }

    public final bg8 l(boolean z, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var) {
        if (this.E1 != null) {
            kq8.b("A pausable composition is in progress");
        }
        bg8 bg8Var = new bg8(this, this.a, this.J1, this.e, q75Var, z, this.b, this.d);
        this.E1 = bg8Var;
        return bg8Var;
    }

    public final void m() {
        synchronized (this.d) {
            try {
                if (this.E1 != null) {
                    kq8.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z = this.f.b == 0;
                if (!z || !this.e.a.g()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        yk3 yk3Var = this.I1;
                        try {
                            yk3Var.i(this.e, this.J1.E());
                            if (!z) {
                                opa opaVar = this.f;
                                yk3 yk3Var2 = this.I1;
                                rpa rpaVarH = opaVar.h();
                                try {
                                    rpaVarH.m(rpaVarH.t, new el1(29, yk3Var2, rpaVarH));
                                    rpaVarH.e(true);
                                    this.b.m();
                                    yk3Var.d();
                                } catch (Throwable th) {
                                    rpaVarH.e(false);
                                    throw th;
                                }
                            }
                            yk3Var.c();
                            yk3Var.b();
                            Trace.endSection();
                        } catch (Throwable th2) {
                            yk3Var.b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                this.g.a();
                this.Z.a();
                this.B1.a();
                this.y1.a.e();
                this.z1.a.e();
                f95 f95Var = this.J1;
                f95Var.E.clear();
                f95Var.s.clear();
                f95Var.e.a.e();
                f95Var.v = null;
                this.K1 = 1;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void n() {
        AtomicReference atomicReference = this.c;
        Object obj = lae.a;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                p23.b("pending composition has not been applied");
                lo3.c();
                return;
            }
            if (andSet instanceof Set) {
                d((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                p23.b("corrupt pendingModifications drain: " + atomicReference);
                lo3.c();
                return;
            }
            for (Set set : (Set[]) andSet) {
                d(set, true);
            }
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.c;
        Object andSet = atomicReference.getAndSet(null);
        if (x16.d(andSet, lae.a)) {
            return;
        }
        if (andSet instanceof Set) {
            d((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                d(set, false);
            }
            return;
        }
        if (andSet == null) {
            if (this.E1 == null) {
                p23.a("calling recordModificationsOf and applyChanges concurrently is not supported");
            }
        } else {
            p23.b("corrupt pendingModifications drain: " + atomicReference);
            lo3.c();
        }
    }

    public final void p() {
        zj4 zj4Var = zj4.a;
        AtomicReference atomicReference = this.c;
        Object andSet = atomicReference.getAndSet(zj4Var);
        if (x16.d(andSet, lae.a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            d((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            p23.b("corrupt pendingModifications drain: " + atomicReference);
            lo3.c();
            return;
        }
        for (Set set : (Set[]) andSet) {
            d(set, false);
        }
    }

    public final void q() {
        String str;
        int i = this.K1;
        if (i != 0) {
            if (i == 1) {
                str = "The composition should be activated before setting content.";
            } else if (i != 2) {
                str = i != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            kq8.b(str);
        }
        if (this.E1 == null) {
            return;
        }
        kq8.b("A pausable composition is in progress");
    }

    public final void r(ArrayList arrayList) {
        hr7 hr7Var = this.e;
        f95 f95Var = this.J1;
        if (arrayList.size() > 0) {
            ((wn7) ((vb8) arrayList.get(0)).a).getClass();
            p23.a("Check failed");
        }
        try {
            f95Var.getClass();
            Trace.beginSection("Compose:insertMovableContent");
            try {
                try {
                    f95Var.H(arrayList);
                    f95Var.j();
                    Trace.endSection();
                } catch (Throwable th) {
                    f95Var.a();
                    throw th;
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                if (!hr7Var.a.g()) {
                    yk3 yk3Var = this.I1;
                    try {
                        yk3Var.i(hr7Var, f95Var.E());
                        yk3Var.c();
                    } finally {
                        yk3Var.b();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                b();
                throw th4;
            }
        }
    }

    public final h26 s(c69 c69Var, Object obj) {
        q33 q33Var;
        int i = c69Var.b;
        if ((i & 2) != 0) {
            c69Var.b = i | 4;
        }
        b95 b95Var = c69Var.c;
        if (b95Var == null || !b95Var.a()) {
            return h26.a;
        }
        opa opaVar = this.f;
        opaVar.getClass();
        b95 b95Var2 = c69Var.c;
        if (b95Var2 != null && opaVar.i(es7.a(b95Var2))) {
            if (c69Var.d == null) {
                return h26.a;
            }
            h26 h26VarT = t(c69Var, b95Var, obj);
            if (h26VarT != h26.a) {
                this.H1.o();
            }
            return h26VarT;
        }
        synchronized (this.d) {
            q33Var = this.F1;
        }
        if (q33Var != null) {
            f95 f95Var = q33Var.J1;
            if (f95Var.F && f95Var.k0(c69Var, obj)) {
                return h26.d;
            }
        }
        return h26.a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1 A[Catch: all -> 0x0044, LOOP:0: B:48:0x008a->B:60:0x00c1, LOOP_END, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:14:0x0027, B:16:0x0031, B:13:0x0022, B:25:0x0049, B:27:0x004f, B:32:0x005a, B:36:0x0060, B:37:0x0068, B:40:0x006e, B:41:0x0074, B:43:0x007a, B:45:0x007e, B:48:0x008a, B:50:0x009a, B:52:0x00a6, B:54:0x00af, B:57:0x00b9, B:60:0x00c1, B:61:0x00c4, B:64:0x00c9), top: B:77:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9 A[Catch: all -> 0x0044, EDGE_INSN: B:64:0x00c9->B:65:0x00ce BREAK  A[LOOP:0: B:48:0x008a->B:60:0x00c1], TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:14:0x0027, B:16:0x0031, B:13:0x0022, B:25:0x0049, B:27:0x004f, B:32:0x005a, B:36:0x0060, B:37:0x0068, B:40:0x006e, B:41:0x0074, B:43:0x007a, B:45:0x007e, B:48:0x008a, B:50:0x009a, B:52:0x00a6, B:54:0x00af, B:57:0x00b9, B:60:0x00c1, B:61:0x00c4, B:64:0x00c9), top: B:77:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00c9 A[SYNTHETIC] */
    public final h26 t(c69 c69Var, b95 b95Var, Object obj) {
        synchronized (this.d) {
            try {
                q33 q33Var = this.F1;
                q33 q33Var2 = null;
                if (q33Var != null) {
                    opa opaVar = this.f;
                    int i = this.G1;
                    if (opaVar.g) {
                        p23.a("Writer is active");
                    }
                    if (i < 0 || i >= opaVar.b) {
                        p23.a("Invalid group index");
                    }
                    b95 b95VarA = es7.a(b95Var);
                    if (opaVar.i(b95VarA)) {
                        int i2 = opaVar.a[(i * 5) + 3] + i;
                        int i3 = b95VarA.a;
                        if (i > i3 || i3 >= i2) {
                            q33Var = null;
                        }
                    } else {
                        q33Var = null;
                    }
                    q33Var2 = q33Var;
                }
                if (q33Var2 == null) {
                    f95 f95Var = this.J1;
                    if (f95Var.F && f95Var.k0(c69Var, obj)) {
                        return h26.d;
                    }
                    if (obj != null) {
                        boolean z = obj instanceof xz3;
                        dr7 dr7Var = this.B1;
                        if (z) {
                            Object objG = dr7Var.g(c69Var);
                            if (objG == null) {
                                plc.a(this.B1, c69Var, obj);
                                break;
                            }
                            if (objG instanceof er7) {
                                er7 er7Var = (er7) objG;
                                Object[] objArr = er7Var.b;
                                long[] jArr = er7Var.a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    plc.a(this.B1, c69Var, obj);
                                    break;
                                }
                                int i4 = 0;
                                loop0: while (true) {
                                    long j = jArr[i4];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                                        for (int i6 = 0; i6 < i5; i6++) {
                                            if ((255 & j) < 128 && objArr[(i4 << 3) + i6] == ag4.Y) {
                                                break loop0;
                                            }
                                            j >>= 8;
                                        }
                                        if (i5 == 8) {
                                            if (i4 == length) {
                                                i4++;
                                            }
                                        }
                                        plc.a(this.B1, c69Var, obj);
                                        break;
                                    }
                                    if (i4 == length) {
                                        plc.a(this.B1, c69Var, obj);
                                        break;
                                    }
                                    i4++;
                                }
                            } else {
                                if (objG != ag4.Y) {
                                    plc.a(this.B1, c69Var, obj);
                                    break;
                                }
                            }
                        } else {
                            dr7Var.m(c69Var, ag4.Y);
                        }
                    } else {
                        this.B1.m(c69Var, ag4.Y);
                    }
                }
                if (q33Var2 != null) {
                    return q33Var2.t(c69Var, b95Var, obj);
                }
                this.a.l(this);
                return this.J1.F ? h26.c : h26.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u(Object obj) {
        Object objG = this.g.g(obj);
        if (objG == null) {
            return;
        }
        boolean z = objG instanceof er7;
        h26 h26Var = h26.d;
        dr7 dr7Var = this.A1;
        if (!z) {
            c69 c69Var = (c69) objG;
            if (c69Var.b(obj) == h26Var) {
                plc.a(dr7Var, obj, c69Var);
                return;
            }
            return;
        }
        er7 er7Var = (er7) objG;
        Object[] objArr = er7Var.b;
        long[] jArr = er7Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        c69 c69Var2 = (c69) objArr[(i << 3) + i3];
                        if (c69Var2.b(obj) == h26Var) {
                            plc.a(dr7Var, obj, c69Var2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005b A[LOOP:0: B:7:0x001c->B:21:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[SYNTHETIC] */
    public final boolean v(Set set) {
        boolean z = set instanceof ot9;
        dr7 dr7Var = this.Z;
        dr7 dr7Var2 = this.g;
        if (z) {
            er7 er7Var = ((ot9) set).a;
            Object[] objArr = er7Var.b;
            long[] jArr = er7Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0: while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (dr7Var2.c(obj) || dr7Var.c(obj)) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (dr7Var2.c(obj2) || dr7Var.c(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean w() {
        synchronized (this.d) {
            bg8 bg8Var = this.E1;
            boolean z = false;
            if (bg8Var != null && (bg8Var.h.get() != dg8.e || bg8Var.i != xne.f())) {
                AtomicReference atomicReference = bg8Var.h;
                dg8 dg8Var = dg8.f;
                dg8 dg8Var2 = dg8.d;
                while (!atomicReference.compareAndSet(dg8Var, dg8Var2) && atomicReference.get() == dg8Var) {
                }
                bg8Var.l.a.a(9);
                return false;
            }
            n();
            try {
                dr7 dr7Var = this.B1;
                this.B1 = plc.c();
                try {
                    f95 f95Var = this.J1;
                    ela elaVar = this.D1;
                    a78 a78Var = f95Var.e.a;
                    if (!a78Var.g()) {
                        p23.a("Expected applyChanges() to have been called");
                    }
                    if (dr7Var.e > 0 || !f95Var.s.isEmpty()) {
                        f95Var.P = elaVar;
                        try {
                            f95Var.o(dr7Var, null);
                            f95Var.P = null;
                            z = !a78Var.g();
                        } catch (Throwable th) {
                            f95Var.P = null;
                            throw th;
                        }
                    }
                    if (!z) {
                        o();
                    }
                    return z;
                } catch (Throwable th2) {
                    this.B1 = dr7Var;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.e.a.g()) {
                        yk3 yk3Var = this.I1;
                        try {
                            yk3Var.i(this.e, this.J1.E());
                            yk3Var.c();
                        } finally {
                            yk3Var.b();
                        }
                    }
                    throw th3;
                } catch (Throwable th4) {
                    b();
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(ot9 ot9Var) {
        Object obj;
        while (true) {
            Object obj2 = this.c.get();
            if (obj2 == null || obj2.equals(lae.a)) {
                obj = ot9Var;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, ot9Var};
            } else {
                if (!(obj2 instanceof Object[])) {
                    d21.k(this.c, "corrupt pendingModifications: ");
                    return;
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = ot9Var;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.c;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.d) {
                            o();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[LOOP:0: B:30:0x0077->B:45:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8 A[EDGE_INSN: B:52:0x00c8->B:46:0x00c8 BREAK  A[LOOP:0: B:30:0x0077->B:45:0x00c5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public final void y(Object obj) {
        c69 c69VarC;
        int i;
        boolean z;
        f95 f95Var = this.J1;
        if (f95Var.A <= 0 && (c69VarC = f95Var.C()) != null) {
            int i2 = c69VarC.b | 1;
            c69VarC.b = i2;
            if ((i2 & 32) == 0) {
                pq7 pq7Var = c69VarC.f;
                if (pq7Var == null) {
                    pq7Var = new pq7();
                    c69VarC.f = pq7Var;
                }
                int i3 = c69VarC.e;
                int iC = pq7Var.c(obj);
                if (iC < 0) {
                    iC = ~iC;
                    i = -1;
                } else {
                    i = pq7Var.c[iC];
                }
                pq7Var.b[iC] = obj;
                pq7Var.c[iC] = i3;
                if (i == c69VarC.e) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            this.H1.o();
            if (z) {
                return;
            }
            if (obj instanceof g1b) {
                ((g1b) obj).j(1);
            }
            plc.a(this.g, obj, c69VarC);
            if (obj instanceof xz3) {
                xz3 xz3Var = (xz3) obj;
                wz3 wz3VarM = xz3Var.m();
                dr7 dr7Var = this.Z;
                plc.e(dr7Var, obj);
                pq7 pq7Var2 = wz3VarM.e;
                Object[] objArr = pq7Var2.b;
                long[] jArr = pq7Var2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr[i4];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        } else {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    f1b f1bVar = (f1b) objArr[(i4 << 3) + i7];
                                    if (f1bVar instanceof g1b) {
                                        ((g1b) f1bVar).j(1);
                                    }
                                    plc.a(dr7Var, f1bVar, obj);
                                }
                                j >>= i5;
                                i7++;
                                i5 = i5;
                            }
                            if (i6 != i5) {
                                break;
                            } else if (i4 != length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                Object obj2 = wz3VarM.f;
                dr7 dr7Var2 = c69VarC.g;
                if (dr7Var2 == null) {
                    dr7Var2 = new dr7();
                    c69VarC.g = dr7Var2;
                }
                dr7Var2.m(xz3Var, obj2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x004f, LOOP:0: B:11:0x001f->B:23:0x0059, LOOP_END, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:20:0x0051, B:23:0x0059, B:24:0x005c), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[EDGE_INSN: B:31:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:11:0x001f->B:23:0x0059], SYNTHETIC] */
    public final void z(Object obj) {
        synchronized (this.d) {
            try {
                u(obj);
                Object objG = this.Z.g(obj);
                if (objG != null) {
                    if (objG instanceof er7) {
                        er7 er7Var = (er7) objG;
                        Object[] objArr = er7Var.b;
                        long[] jArr = er7Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i != length) {
                                        break;
                                        break;
                                    }
                                    i++;
                                } else {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            u((xz3) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    } else if (i != length) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                    } else {
                        u((xz3) objG);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
