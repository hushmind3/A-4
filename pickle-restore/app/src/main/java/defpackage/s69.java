package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class s69 {
    public final vk a;
    public final fn b;
    public final qy6 c;
    public final tq7 d;
    public boolean e;
    public boolean f;
    public boolean g;
    public gk h;
    public long i;
    public final a49 j;
    public final cr7 k;

    public s69(vk vkVar) {
        this.a = vkVar;
        fn fnVar = new fn((char) 0, 14);
        fnVar.c = new long[192];
        fnVar.d = new long[192];
        this.b = fnVar;
        this.c = new qy6();
        this.d = new tq7();
        this.i = -1L;
        this.j = new a49(this, 1);
        this.k = new cr7();
    }

    public static boolean c(kz7 kz7Var) {
        w98 w98Var = kz7Var.Z1;
        return (w98Var == null || hpe.a(((ff5) w98Var).b())) ? false : true;
    }

    public static long e(yg6 yg6Var) {
        i9 i9Var = yg6Var.T1;
        kz7 kz7Var = (kz7) i9Var.e;
        long jE = 0;
        for (kz7 kz7Var2 = (nu5) i9Var.d; kz7Var2 != null && kz7Var2 != kz7Var; kz7Var2 = kz7Var2.E1) {
            if (c(kz7Var2)) {
                return 9223372034707292159L;
            }
            jE = iw5.e(jE, kz7Var2.N1);
        }
        return jE;
    }

    public static void h(yg6 yg6Var) {
        if (!yg6Var.c || c((kz7) yg6Var.T1.e)) {
            return;
        }
        yg6Var.c = false;
        if (yg6Var.e) {
            yg6Var.d = e(yg6Var);
            yg6Var.e = false;
        }
        if (iw5.c(yg6Var.d, 9223372034707292159L)) {
            return;
        }
        qr7 qr7VarA = yg6Var.A();
        Object[] objArr = qr7VarA.a;
        int i = qr7VarA.c;
        for (int i2 = 0; i2 < i; i2++) {
            h((yg6) objArr[i2]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0252  */
    /* JADX WARN: Code duplicated, block: B:103:0x025b A[LOOP:11: B:102:0x0259->B:103:0x025b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0264 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0266 A[LOOP:9: B:95:0x0235->B:107:0x0266, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x026f A[ADDED_TO_REGION, LOOP:12: B:110:0x026f->B:111:0x0271, LOOP_START, PHI: r1
  0x026f: PHI (r1v9 kmb) = (r1v8 kmb), (r1v10 kmb) binds: [B:109:0x026d, B:111:0x0271] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x0271 A[LOOP:12: B:110:0x026f->B:111:0x0271, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x027c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0269 A[EDGE_INSN: B:136:0x0269->B:108:0x0269 BREAK  A[LOOP:9: B:95:0x0235->B:107:0x0266], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0269 A[EDGE_INSN: B:137:0x0269->B:108:0x0269 BREAK  A[LOOP:9: B:95:0x0235->B:107:0x0266], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x025e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0188  */
    /* JADX WARN: Code duplicated, block: B:73:0x0197 A[ADDED_TO_REGION, LOOP:7: B:73:0x0197->B:74:0x0199, LOOP_START, PHI: r3
  0x0197: PHI (r3v8 kmb) = (r3v7 kmb), (r3v9 kmb) binds: [B:72:0x0195, B:74:0x0199] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0199 A[LOOP:7: B:73:0x0197->B:74:0x0199, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x01da  */
    /* JADX WARN: Code duplicated, block: B:85:0x0201  */
    /* JADX WARN: Code duplicated, block: B:88:0x021f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0227  */
    /* JADX WARN: Code duplicated, block: B:94:0x0234  */
    /* JADX WARN: Code duplicated, block: B:97:0x0241  */
    /* JADX WARN: Code duplicated, block: B:99:0x024c  */
    public final void a() {
        boolean z;
        long j;
        int i;
        long j2;
        long j3;
        int i2;
        long j4;
        Object[] objArr;
        long[] jArr;
        int length;
        kmb kmbVar;
        int i3;
        long j5;
        int i4;
        long j6;
        int i5;
        kmb kmbVar2;
        long[] jArr2;
        long[] jArr3;
        int i6;
        int i7;
        int i8;
        long j7;
        long j8;
        float[] fArr;
        kmb kmbVar3;
        long[] jArr4;
        long j9;
        long j10;
        gk gkVar = this.h;
        if (gkVar != null) {
            this.a.removeCallbacks(gkVar);
            this.h = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.e;
        boolean z3 = z2 || this.f;
        fn fnVar = this.b;
        boolean z4 = true;
        qy6 qy6Var = this.c;
        if (z2) {
            this.e = false;
            tq7 tq7Var = this.d;
            Object[] objArr2 = tq7Var.a;
            int i9 = tq7Var.b;
            for (int i10 = 0; i10 < i9; i10++) {
                ((kotlin.jvm.functions.Function0<Object>) objArr2[i10]).invoke();
            }
            long[] jArr5 = (long[]) fnVar.c;
            int i11 = fnVar.b;
            int i12 = 0;
            while (i12 < jArr5.length - 2 && i12 < i11) {
                long j11 = jArr5[i12 + 2];
                boolean z5 = z4;
                int i13 = i11;
                if ((((int) (j11 >> 60)) & 1) != 0) {
                    long j12 = jArr5[i12];
                    long j13 = jArr5[i12 + 1];
                    kmb kmbVar4 = (kmb) ((bq7) qy6Var.e).b(((int) j11) & 33554431);
                    while (kmbVar4 != null) {
                        kmb kmbVar5 = kmbVar4.d;
                        boolean z6 = z3;
                        long j14 = kmbVar4.g;
                        boolean z7 = (jCurrentTimeMillis - j14 >= 0 || j14 == Long.MIN_VALUE) ? z5 : false;
                        kmbVar4.e = j12;
                        kmbVar4.f = j13;
                        if (z7) {
                            kmbVar4.g = jCurrentTimeMillis;
                            j9 = j12;
                            j10 = j13;
                            kmbVar4.a(j9, j10, qy6Var.b, qy6Var.c, (float[]) qy6Var.g);
                        } else {
                            j9 = j12;
                            j10 = j13;
                        }
                        kmbVar4 = kmbVar5;
                        j12 = j9;
                        j13 = j10;
                        z3 = z6;
                    }
                }
                i12 += 3;
                z4 = z5;
                i11 = i13;
                z3 = z3;
            }
            z = z3;
            j = 0;
            long[] jArr6 = (long[]) fnVar.c;
            int i14 = fnVar.b;
            for (int i15 = 0; i15 < jArr6.length - 2 && i15 < i14; i15 += 3) {
                int i16 = i15 + 2;
                jArr6[i16] = jArr6[i16] & (-1152921504606846977L);
            }
        } else {
            z = z3;
            j = 0;
        }
        if (this.f) {
            this.f = false;
            long j15 = qy6Var.b;
            long j16 = qy6Var.c;
            float[] fArr2 = (float[]) qy6Var.g;
            bq7 bq7Var = (bq7) qy6Var.e;
            j2 = 128;
            Object[] objArr3 = bq7Var.c;
            long[] jArr7 = bq7Var.a;
            int length2 = jArr7.length - 2;
            if (length2 >= 0) {
                int i17 = 0;
                int i18 = 8;
                j3 = 255;
                while (true) {
                    long j17 = j15;
                    long j18 = jArr7[i17];
                    int i19 = i18;
                    fnVar = fnVar;
                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i20 = 8 - ((~(i17 - length2)) >>> 31);
                        long j19 = j18;
                        int i21 = 0;
                        while (i21 < i20) {
                            if ((j19 & 255) < 128) {
                                kmb kmbVar6 = (kmb) objArr3[(i17 << 3) + i21];
                                while (kmbVar6 != null) {
                                    qy6Var.a(kmbVar6, j17, j16, fArr2, jCurrentTimeMillis);
                                    kmbVar6 = kmbVar6.d;
                                    i19 = i19;
                                    jArr7 = jArr7;
                                }
                            }
                            long[] jArr8 = jArr7;
                            int i22 = i19;
                            j19 >>= i22;
                            i21++;
                            j17 = j17;
                            i19 = i22;
                            jArr7 = jArr8;
                        }
                        jArr4 = jArr7;
                        i = i19;
                        j15 = j17;
                        if (i20 != i) {
                            break;
                        }
                    } else {
                        jArr4 = jArr7;
                        i = i19;
                        j15 = j17;
                    }
                    if (i17 == length2) {
                        break;
                    }
                    i17++;
                    i18 = i;
                    fnVar = fnVar;
                    jArr7 = jArr4;
                }
            } else {
                i = 8;
            }
            if (z) {
                j7 = qy6Var.b;
                j8 = qy6Var.c;
                fArr = (float[]) qy6Var.g;
                kmbVar3 = (kmb) qy6Var.f;
                if (kmbVar3 != null) {
                    while (kmbVar3 != null) {
                        yg6 yg6VarI = m1f.i(kmbVar3.b);
                        long jB = ((vk) bh6.a(yg6VarI)).getRectManager().b(yg6VarI);
                        kmbVar3.e = jB;
                        ad7 ad7Var = yg6VarI.U1.p;
                        kmbVar3.f = (((long) (ad7Var.a + ((int) (jB >> 32)))) << 32) | (((long) (ad7Var.b + ((int) (jB & 4294967295L)))) & 4294967295L);
                        qy6Var.a(kmbVar3, j7, j8, fArr, jCurrentTimeMillis);
                        kmbVar3 = kmbVar3.d;
                    }
                }
            }
            if (this.g) {
                i2 = 0;
                this.g = false;
                fn fnVar2 = fnVar;
                jArr2 = (long[]) fnVar2.c;
                int i23 = fnVar2.b;
                jArr3 = (long[]) fnVar2.d;
                i7 = 0;
                for (i6 = 0; i6 < jArr2.length - 2 && i7 < jArr3.length - 2 && i6 < i23; i6 += 3) {
                    i8 = i6 + 2;
                    if (jArr2[i8] != r69.a) {
                        jArr3[i7] = jArr2[i6];
                        jArr3[i7 + 1] = jArr2[i6 + 1];
                        jArr3[i7 + 2] = jArr2[i8];
                        i7 += 3;
                    }
                }
                fnVar2.b = i7;
                fnVar2.c = jArr3;
                fnVar2.d = jArr2;
            } else {
                i2 = 0;
            }
            j4 = qy6Var.a;
            if (j4 <= jCurrentTimeMillis) {
                bq7 bq7Var2 = (bq7) qy6Var.e;
                objArr = bq7Var2.c;
                jArr = bq7Var2.a;
                length = jArr.length - 2;
                if (length >= 0) {
                    i3 = i2;
                    while (true) {
                        j5 = jArr[i3];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            i4 = 8 - ((~(i3 - length)) >>> 31);
                            j6 = j5;
                            for (i5 = i2; i5 < i4; i5++) {
                                if ((j6 & j3) < j2) {
                                    for (kmbVar2 = (kmb) objArr[(i3 << 3) + i5]; kmbVar2 != null; kmbVar2 = kmbVar2.d) {
                                    }
                                }
                                j6 >>= i;
                            }
                            if (i4 == i) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                kmbVar = (kmb) qy6Var.f;
                if (kmbVar != null) {
                    while (kmbVar != null) {
                        kmbVar = kmbVar.d;
                    }
                }
                j4 = -1;
                qy6Var.a = -1L;
            }
            if (j4 > j) {
                i();
            }
        }
        i = 8;
        j2 = 128;
        j3 = 255;
        if (z) {
            j7 = qy6Var.b;
            j8 = qy6Var.c;
            fArr = (float[]) qy6Var.g;
            kmbVar3 = (kmb) qy6Var.f;
            if (kmbVar3 != null) {
                while (kmbVar3 != null) {
                    yg6 yg6VarI2 = m1f.i(kmbVar3.b);
                    long jB2 = ((vk) bh6.a(yg6VarI2)).getRectManager().b(yg6VarI2);
                    kmbVar3.e = jB2;
                    ad7 ad7Var2 = yg6VarI2.U1.p;
                    kmbVar3.f = (((long) (ad7Var2.a + ((int) (jB2 >> 32)))) << 32) | (((long) (ad7Var2.b + ((int) (jB2 & 4294967295L)))) & 4294967295L);
                    qy6Var.a(kmbVar3, j7, j8, fArr, jCurrentTimeMillis);
                    kmbVar3 = kmbVar3.d;
                }
            }
        }
        if (this.g) {
            i2 = 0;
            this.g = false;
            fn fnVar3 = fnVar;
            jArr2 = (long[]) fnVar3.c;
            int i24 = fnVar3.b;
            jArr3 = (long[]) fnVar3.d;
            i7 = 0;
            while (i6 < jArr2.length - 2) {
                i8 = i6 + 2;
                if (jArr2[i8] != r69.a) {
                    jArr3[i7] = jArr2[i6];
                    jArr3[i7 + 1] = jArr2[i6 + 1];
                    jArr3[i7 + 2] = jArr2[i8];
                    i7 += 3;
                }
            }
            fnVar3.b = i7;
            fnVar3.c = jArr3;
            fnVar3.d = jArr2;
        } else {
            i2 = 0;
        }
        j4 = qy6Var.a;
        if (j4 <= jCurrentTimeMillis) {
            bq7 bq7Var3 = (bq7) qy6Var.e;
            objArr = bq7Var3.c;
            jArr = bq7Var3.a;
            length = jArr.length - 2;
            if (length >= 0) {
                i3 = i2;
                while (true) {
                    j5 = jArr[i3];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        i4 = 8 - ((~(i3 - length)) >>> 31);
                        j6 = j5;
                        while (i5 < i4) {
                            if ((j6 & j3) < j2) {
                                while (kmbVar2 != null) {
                                }
                            }
                            j6 >>= i;
                        }
                        if (i4 == i) {
                            break;
                            break;
                        } else {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
            kmbVar = (kmb) qy6Var.f;
            if (kmbVar != null) {
                while (kmbVar != null) {
                    kmbVar = kmbVar.d;
                }
            }
            j4 = -1;
            qy6Var.a = -1L;
        }
        if (j4 > j) {
            i();
        }
    }

    public final long b(yg6 yg6Var) {
        long j;
        int i = yg6Var.b & 33554431;
        fn fnVar = this.b;
        long[] jArr = (long[]) fnVar.c;
        int i2 = fnVar.b;
        int i3 = 0;
        while (true) {
            if (i3 >= jArr.length - 2 || i3 >= i2) {
                j = Long.MAX_VALUE;
                break;
            }
            if ((((int) jArr[i3 + 2]) & 33554431) == i) {
                j = jArr[i3];
                break;
            }
            i3 += 3;
        }
        if (j == Long.MAX_VALUE) {
            return 9223372034707292159L;
        }
        return (((long) ((int) j)) & 4294967295L) | (((long) ((int) (j >> 32))) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0102  */
    /* JADX WARN: Code duplicated, block: B:33:0x0106  */
    public final void d(yg6 yg6Var) {
        boolean z;
        yg6 yg6VarW;
        int i;
        boolean z2 = true;
        yg6Var.c = true;
        i9 i9Var = yg6Var.T1;
        ad7 ad7Var = yg6Var.U1.p;
        int iU = ad7Var.U();
        float fT = ad7Var.T();
        cr7 cr7Var = this.k;
        cr7Var.b = 0.0f;
        cr7Var.c = 0.0f;
        cr7Var.d = iU;
        cr7Var.e = fT;
        for (kz7 kz7Var = (kz7) i9Var.e; kz7Var != null; kz7Var = kz7Var.E1) {
            yg6 yg6Var2 = kz7Var.C1;
            if (kz7Var == ((kz7) yg6Var2.T1.e) && !yg6Var2.c) {
                long jB = b(yg6Var2);
                if (!iw5.c(jB, 9223372034707292159L)) {
                    cr7Var.e((((long) Float.floatToRawIntBits((int) (jB >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L));
                    break;
                }
            }
            w98 w98Var = kz7Var.Z1;
            if (w98Var != null) {
                float[] fArrB = ((ff5) w98Var).b();
                if (!hpe.a(fArrB)) {
                    jc7.c(fArrB, cr7Var);
                }
            }
            long j = kz7Var.N1;
            cr7Var.e((4294967295L & ((long) Float.floatToRawIntBits((int) (j & 4294967295L)))) | (Float.floatToRawIntBits((int) (j >> 32)) << 32));
        }
        int i2 = (int) cr7Var.b;
        int i3 = (int) cr7Var.c;
        int i4 = (int) cr7Var.d;
        int i5 = (int) cr7Var.e;
        int i6 = yg6Var.b;
        boolean z3 = yg6Var.g;
        yg6Var.g = true;
        fn fnVar = this.b;
        if (z3) {
            int i7 = i6 & 33554431;
            long[] jArr = (long[]) fnVar.c;
            int i8 = fnVar.b;
            int i9 = 0;
            while (true) {
                if (i9 >= jArr.length - 2 || i9 >= i8) {
                    z = z2;
                    yg6VarW = yg6Var.w();
                    if (yg6VarW != null) {
                        i = yg6VarW.b;
                    } else {
                        i = -1;
                    }
                    fnVar.p(i6, i2, i3, i4, i5, (512 & 32) != 0 ? -1 : i, i9Var.f(1024), i9Var.f(16), ((bq7) this.c.e).a(i6), -1);
                } else {
                    int i10 = i9 + 2;
                    long j2 = jArr[i10];
                    z = z2;
                    if ((((int) j2) & 33554431) == i7) {
                        jArr[i9] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
                        jArr[i9 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
                        jArr[i10] = (((j2 >> 63) & 1) << 60) | j2;
                    } else {
                        i9 += 3;
                        z2 = z;
                    }
                }
            }
        } else {
            z = z2;
            yg6VarW = yg6Var.w();
            if (yg6VarW != null) {
                i = yg6VarW.b;
            } else {
                i = -1;
            }
            fnVar.p(i6, i2, i3, i4, i5, (512 & 32) != 0 ? -1 : i, i9Var.f(1024), i9Var.f(16), ((bq7) this.c.e).a(i6), -1);
        }
        yg6Var.f = false;
        this.e = z;
        qr7 qr7VarA = yg6Var.A();
        Object[] objArr = qr7VarA.a;
        int i11 = qr7VarA.c;
        for (int i12 = 0; i12 < i11; i12++) {
            yg6 yg6Var3 = (yg6) objArr[i12];
            if (yg6Var3.J()) {
                d(yg6Var3);
            }
        }
    }

    public final void f(yg6 yg6Var) {
        long j;
        boolean zJ = yg6Var.J();
        i9 i9Var = yg6Var.T1;
        if (zJ && yg6Var.f) {
            yg6 yg6VarW = yg6Var.w();
            if (yg6VarW == null || yg6VarW.c) {
                j = yg6VarW == null ? 0L : 9223372034707292159L;
            } else {
                if (yg6VarW.e) {
                    yg6VarW.e = false;
                    yg6VarW.d = e(yg6VarW);
                }
                j = yg6VarW.d;
            }
            kz7 kz7Var = (kz7) i9Var.e;
            if (iw5.c(j, 9223372034707292159L) || c(kz7Var)) {
                d(yg6Var);
            } else if (yg6Var.c) {
                d(yg6Var);
                h(yg6Var);
            } else {
                long jE = iw5.e(j, kz7Var.N1);
                ad7 ad7Var = yg6Var.U1.p;
                int iU = ad7Var.U();
                int iT = ad7Var.T();
                int i = yg6Var.b;
                boolean z = yg6Var.g;
                fn fnVar = this.b;
                long j2 = 4294967295L;
                if (!z) {
                    yg6Var.g = true;
                    boolean zF = i9Var.f(1024);
                    boolean zF2 = i9Var.f(16);
                    boolean zA = ((bq7) this.c.e).a(i);
                    if (yg6VarW != null) {
                        int i2 = yg6VarW.b;
                        int i3 = (int) (jE >> 32);
                        int i4 = (int) (jE & 4294967295L);
                        int i5 = i & 33554431;
                        long[] jArr = (long[]) fnVar.c;
                        for (int i6 = fnVar.b - 3; i6 >= 0; i6 -= 3) {
                            if ((((int) jArr[i6 + 2]) & 33554431) == i2) {
                                long j3 = jArr[i6];
                                int i7 = ((int) (j3 >> 32)) + i3;
                                int i8 = ((int) j3) + i4;
                                fnVar.p(i5, i7, i8, i7 + iU, i8 + iT, i2, zF, zF2, zA, i6);
                                break;
                            }
                        }
                    } else {
                        int i9 = (int) (jE >> 32);
                        int i10 = (int) (jE & 4294967295L);
                        fnVar.p(i, i9, i10, i9 + iU, i10 + iT, (512 & 32) != 0 ? -1 : 0, zF, zF2, zA, -1);
                    }
                } else if (yg6VarW != null) {
                    int i11 = yg6VarW.b;
                    int i12 = (int) (jE >> 32);
                    int i13 = (int) (jE & 4294967295L);
                    int i14 = i & 33554431;
                    long[] jArr2 = (long[]) fnVar.c;
                    int i15 = fnVar.b;
                    int i16 = 0;
                    loop0: while (i16 < jArr2.length - 2 && i16 < i15) {
                        long j4 = j2;
                        if ((((int) jArr2[i16 + 2]) & 33554431) == i11) {
                            long j5 = jArr2[i16];
                            int i17 = ((int) (j5 >> 32)) + i12;
                            int i18 = ((int) j5) + i13;
                            int i19 = i17 + iU;
                            int i20 = i18 + iT;
                            i16 += 3;
                            while (i16 < jArr2.length - 2 && i16 < i15) {
                                int i21 = i16 + 2;
                                int i22 = i11;
                                int i23 = i12;
                                long j6 = jArr2[i21];
                                int i24 = i13;
                                if ((((int) j6) & 33554431) == i14) {
                                    long j7 = jArr2[i16];
                                    long[] jArr3 = jArr2;
                                    int i25 = i17 - ((int) (j7 >> 32));
                                    int i26 = i18 - ((int) j7);
                                    jArr3[i16] = (((long) i18) & j4) | (((long) i17) << 32);
                                    jArr3[i16 + 1] = (((long) i19) << 32) | (((long) i20) & j4);
                                    jArr3[i21] = j6 | (((j6 >> 63) & 1) << 60);
                                    if (i25 != 0 || i26 != 0) {
                                        int i27 = r69.b;
                                        fnVar.J(i25, (j6 & (-1125899873288193L)) | (((long) ((i16 + 3) & 33554431)) << 25), i26);
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                i16 += 3;
                                i11 = i22;
                                i12 = i23;
                                i13 = i24;
                            }
                        }
                        i16 += 3;
                        jArr2 = jArr2;
                        j2 = j4;
                        i11 = i11;
                        i12 = i12;
                        i13 = i13;
                    }
                } else {
                    int i28 = (int) (jE >> 32);
                    int i29 = (int) (jE & 4294967295L);
                    int i30 = iU + i28;
                    int i31 = i29 + iT;
                    int i32 = i & 33554431;
                    long[] jArr4 = (long[]) fnVar.c;
                    int i33 = fnVar.b;
                    for (int i34 = 0; i34 < jArr4.length - 2 && i34 < i33; i34 += 3) {
                        int i35 = i34 + 2;
                        long j8 = jArr4[i35];
                        if ((((int) j8) & 33554431) == i32) {
                            long j9 = jArr4[i34];
                            int i36 = i34;
                            jArr4[i36] = (((long) i28) << 32) | (((long) i29) & 4294967295L);
                            jArr4[i36 + 1] = (((long) i30) << 32) | (((long) i31) & 4294967295L);
                            jArr4[i35] = (((j8 >> 63) & 1) << 60) | j8;
                            int i37 = i28 - ((int) (j9 >> 32));
                            int i38 = i29 - ((int) j9);
                            if (!(i37 != 0) && !(i38 != 0)) {
                                break;
                            }
                            int i39 = r69.b;
                            fnVar.J(i37, (j8 & (-1125899873288193L)) | (((long) ((i36 + 3) & 33554431)) << 25), i38);
                            break;
                        }
                    }
                }
            }
            yg6Var.f = false;
            this.e = true;
            i();
        }
    }

    public final void g(yg6 yg6Var) {
        if (yg6Var.g) {
            int i = yg6Var.b & 33554431;
            fn fnVar = this.b;
            long[] jArr = (long[]) fnVar.c;
            int i2 = fnVar.b;
            for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
                int i4 = i3 + 2;
                if ((((int) jArr[i4]) & 33554431) == i) {
                    jArr[i3] = -1;
                    jArr[i3 + 1] = -1;
                    jArr[i4] = r69.a;
                    break;
                }
            }
            yg6Var.g = false;
            yg6Var.f = true;
            this.e = true;
            this.g = true;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void i() {
        gk gkVar = this.h;
        boolean z = gkVar != null;
        long j = this.c.a;
        if (j >= 0 || !z) {
            if (this.i == j && z) {
                return;
            }
            vk vkVar = this.a;
            if (gkVar != null) {
                vkVar.removeCallbacks(gkVar);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j, 16 + jCurrentTimeMillis);
            this.i = jMax;
            gk gkVar2 = new gk(0, this.j);
            vkVar.postDelayed(gkVar2, jMax - jCurrentTimeMillis);
            this.h = gkVar2;
        }
    }
}
