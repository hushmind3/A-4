package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class xz3 extends g1b implements r0b {
    public final kotlin.jvm.functions.Function0<Object> b;
    public final kra c;
    public wz3 d = new wz3(xqa.h().g());

    public xz3(kotlin.jvm.functions.Function0<Object> b75Var, kra kraVar) {
        this.b = b75Var;
        this.c = kraVar;
    }

    @Override // defpackage.f1b
    public final i1b c() {
        return this.d;
    }

    @Override // defpackage.r0b
    public final Object getValue() {
        Function1 function1E = xqa.h().e();
        if (function1E != null) {
            function1E.invoke(this);
        }
        rqa rqaVarH = xqa.h();
        return k((wz3) xqa.g(this.d, rqaVarH), rqaVarH, true, this.b).f;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x009c A[EDGE_INSN: B:101:0x009c->B:31:0x009c BREAK  A[LOOP:1: B:16:0x0049->B:30:0x0099], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[Catch: all -> 0x0038, LOOP:1: B:16:0x0049->B:30:0x0099, LOOP_END, TryCatch #3 {all -> 0x0038, blocks: (B:8:0x0023, B:10:0x002f, B:13:0x003b, B:16:0x0049, B:18:0x0059, B:20:0x0065, B:22:0x006f, B:24:0x0087, B:26:0x008d, B:30:0x0099, B:31:0x009c), top: B:96:0x0023 }] */
    public final wz3 k(wz3 wz3Var, rqa rqaVar, boolean z, kotlin.jvm.functions.Function0<Object> b75Var) {
        wz3 wz3Var2;
        kra kraVar;
        int i;
        if (wz3Var.c(this, rqaVar)) {
            if (z) {
                qr7 qr7VarA = lra.a();
                Object[] objArr = qr7VarA.a;
                int i2 = qr7VarA.c;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((e95) objArr[i3]).b();
                }
                try {
                    pq7 pq7Var = wz3Var.e;
                    tz9 tz9Var = lra.a;
                    nw5 nw5Var = (nw5) tz9Var.get();
                    if (nw5Var == null) {
                        nw5Var = new nw5();
                        tz9Var.K(nw5Var);
                    }
                    int i4 = nw5Var.a;
                    Object[] objArr2 = pq7Var.b;
                    int[] iArr = pq7Var.c;
                    long[] jArr = pq7Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i5 != length) {
                                    break;
                                    break;
                                }
                                i5++;
                            } else {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        f1b f1bVar = (f1b) objArr2[i9];
                                        i = i6;
                                        nw5Var.a = i4 + iArr[i9];
                                        Function1 function1E = rqaVar.e();
                                        if (function1E != null) {
                                            function1E.invoke(f1bVar);
                                        }
                                    } else {
                                        i = i6;
                                    }
                                    j >>= i;
                                    i8++;
                                    i6 = i;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                                if (i5 != length) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    nw5Var.a = i4;
                } finally {
                    Object[] objArr3 = qr7VarA.a;
                    int i10 = qr7VarA.c;
                    for (int i11 = 0; i11 < i10; i11++) {
                        ((e95) objArr3[i11]).a();
                    }
                }
            }
            return wz3Var;
        }
        pq7 pq7Var2 = new pq7();
        tz9 tz9Var2 = lra.a;
        nw5 nw5Var2 = (nw5) tz9Var2.get();
        if (nw5Var2 == null) {
            nw5Var2 = new nw5();
            tz9Var2.K(nw5Var2);
        }
        int i12 = nw5Var2.a;
        qr7 qr7VarA2 = lra.a();
        Object[] objArr4 = qr7VarA2.a;
        int i13 = qr7VarA2.c;
        for (int i14 = 0; i14 < i13; i14++) {
            ((e95) objArr4[i14]).b();
        }
        try {
            nw5Var2.a = i12 + 1;
            Object objG = mce.g(new uh(this, nw5Var2, pq7Var2, i12, 3), b75Var);
            nw5Var2.a = i12;
            Object[] objArr5 = qr7VarA2.a;
            int i15 = qr7VarA2.c;
            for (int i16 = 0; i16 < i15; i16++) {
                ((e95) objArr5[i16]).a();
            }
            Object obj = xqa.c;
            synchronized (obj) {
                try {
                    rqa rqaVarH = xqa.h();
                    Object obj2 = wz3Var.f;
                    if (obj2 == wz3.h || (kraVar = this.c) == null || !kraVar.n(objG, obj2)) {
                        wz3 wz3Var3 = this.d;
                        synchronized (obj) {
                            i1b i1bVarK = xqa.k(wz3Var3, this);
                            i1bVarK.a(wz3Var3);
                            i1bVarK.a = rqaVarH.g();
                            wz3Var2 = (wz3) i1bVarK;
                            wz3Var2.e = pq7Var2;
                            wz3Var2.g = wz3Var2.d(this, rqaVarH);
                            wz3Var2.f = objG;
                        }
                        return wz3Var2;
                    }
                    wz3Var.e = pq7Var2;
                    wz3Var.g = wz3Var.d(this, rqaVarH);
                    wz3Var2 = wz3Var;
                } catch (Throwable th) {
                    throw th;
                }
            }
            nw5 nw5Var3 = (nw5) lra.a.get();
            if (nw5Var3 == null || nw5Var3.a != 0) {
                return wz3Var2;
            }
            xqa.h().m();
            synchronized (obj) {
                rqa rqaVarH2 = xqa.h();
                wz3Var2.c = rqaVarH2.g();
                wz3Var2.d = rqaVarH2.h();
                return wz3Var2;
            }
        } catch (Throwable th2) {
            Object[] objArr6 = qr7VarA2.a;
            int i17 = qr7VarA2.c;
            for (int i18 = 0; i18 < i17; i18++) {
                ((e95) objArr6[i18]).a();
            }
            throw th2;
        }
    }

    @Override // defpackage.f1b
    public final void l(i1b i1bVar) {
        this.d = (wz3) i1bVar;
    }

    public final wz3 m() {
        rqa rqaVarH = xqa.h();
        return k((wz3) xqa.g(this.d, rqaVarH), rqaVarH, false, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        wz3 wz3Var = (wz3) xqa.f(this.d);
        sb.append(wz3Var.c(this, xqa.h()) ? String.valueOf(wz3Var.f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
