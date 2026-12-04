package defpackage;

import androidx.compose.ui.Modifier;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class yg6 implements p13, y98, b23 {
    public static final xh9 f2 = new xh9("Undefined intrinsics block and it is required", 1);
    public static final tg6 g2 = new tg6();
    public static final yo h2 = new yo(14);
    public yg6 A1;
    public x98 B1;
    public x7c C1;
    public int D1;
    public boolean E1;
    public boolean F1;
    public fba G1;
    public boolean H1;
    public final qr7 I1;
    public boolean J1;
    public bd7 K1;
    public q45 L1;
    public jz3 M1;
    public ig6 N1;
    public v7c O1;
    public t33 P1;
    public wg6 Q1;
    public wg6 R1;
    public boolean S1;
    public final i9 T1;
    public final ch6 U1;
    public mh6 V1;
    public kz7 W1;
    public yg6 X;
    public boolean X1;
    public int Y;
    public Modifier Y1;
    public final zk7 Z;
    public Modifier Z1;
    public final boolean a;
    public zq a2;
    public int b;
    public ar b2;
    public boolean c;
    public boolean c2;
    public long d;
    public int d2;
    public boolean e;
    public boolean e2;
    public boolean f;
    public boolean g;
    public qr7 y1;
    public boolean z1;

    public yg6(boolean z, int i) {
        this.a = z;
        this.b = i;
        this.d = 9223372034707292159L;
        this.e = true;
        this.f = true;
        this.Z = new zk7(2, new qr7(new yg6[16]), new mo(this, 16));
        this.I1 = new qr7(new yg6[16]);
        this.J1 = true;
        this.K1 = f2;
        this.M1 = bh6.a;
        this.N1 = ig6.a;
        this.O1 = g2;
        t33.s.getClass();
        this.P1 = s33.b;
        wg6 wg6Var = wg6.c;
        this.Q1 = wg6Var;
        this.R1 = wg6Var;
        this.T1 = new i9(this);
        this.U1 = new ch6(this);
        this.X1 = true;
        this.Y1 = dl7.b;
    }

    public static void U(yg6 yg6Var, boolean z, int i) {
        yg6 yg6VarW;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (yg6Var.X == null) {
            gu5.b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        x98 x98Var = yg6Var.B1;
        if (x98Var == null || yg6Var.E1 || yg6Var.a) {
            return;
        }
        ((vk) x98Var).x(yg6Var, true, z, z2);
        if (z3) {
            l67 l67Var = yg6Var.U1.q;
            l67Var.getClass();
            ch6 ch6Var = l67Var.f;
            yg6 yg6VarW2 = ch6Var.a.w();
            wg6 wg6Var = ch6Var.a.Q1;
            if (yg6VarW2 == null || wg6Var == wg6.c) {
                return;
            }
            while (yg6VarW2.Q1 == wg6Var && (yg6VarW = yg6VarW2.w()) != null) {
                yg6VarW2 = yg6VarW;
            }
            int iOrdinal = wg6Var.ordinal();
            if (iOrdinal == 0) {
                if (yg6VarW2.X != null) {
                    U(yg6VarW2, z, 6);
                    return;
                } else {
                    W(yg6VarW2, z, 6);
                    return;
                }
            }
            if (iOrdinal != 1) {
                in3.j("Intrinsics isn't used by the parent");
            } else if (yg6VarW2.X != null) {
                yg6VarW2.T(z);
            } else {
                yg6VarW2.V(z);
            }
        }
    }

    public static void W(yg6 yg6Var, boolean z, int i) {
        x98 x98Var;
        yg6 yg6VarW;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (yg6Var.E1 || yg6Var.a || (x98Var = yg6Var.B1) == null) {
            return;
        }
        ((vk) x98Var).x(yg6Var, false, z, z2);
        if (z3) {
            ch6 ch6Var = yg6Var.U1.p.f;
            yg6 yg6VarW2 = ch6Var.a.w();
            wg6 wg6Var = ch6Var.a.Q1;
            if (yg6VarW2 == null || wg6Var == wg6.c) {
                return;
            }
            while (yg6VarW2.Q1 == wg6Var && (yg6VarW = yg6VarW2.w()) != null) {
                yg6VarW2 = yg6VarW;
            }
            int iOrdinal = wg6Var.ordinal();
            if (iOrdinal == 0) {
                W(yg6VarW2, z, 6);
            } else if (iOrdinal == 1) {
                yg6VarW2.V(z);
            } else {
                in3.j("Intrinsics isn't used by the parent");
            }
        }
    }

    public static void X(yg6 yg6Var) {
        ch6 ch6Var = yg6Var.U1;
        if (xg6.a[ch6Var.d.ordinal()] != 1) {
            aw7.v(ch6Var.d, "Unexpected state ");
            return;
        }
        if (ch6Var.e) {
            U(yg6Var, true, 6);
            return;
        }
        if (ch6Var.f) {
            yg6Var.T(true);
        }
        if (yg6Var.r()) {
            W(yg6Var, true, 6);
        } else if (yg6Var.q()) {
            yg6Var.V(true);
        }
    }

    private final String k(yg6 yg6Var) {
        StringBuilder sb = new StringBuilder("Cannot insert ");
        sb.append(yg6Var);
        sb.append(" because it already has a parent or an owner. This tree: ");
        sb.append(g(0));
        sb.append(" Other tree: ");
        yg6 yg6Var2 = yg6Var.A1;
        sb.append(yg6Var2 != null ? yg6Var2.g(0) : null);
        return sb.toString();
    }

    public final qr7 A() {
        g0();
        if (this.Y == 0) {
            return (qr7) this.Z.b;
        }
        qr7 qr7Var = this.y1;
        qr7Var.getClass();
        return qr7Var;
    }

    public final void B(long j, lk5 lk5Var, int i, boolean z) {
        i9 i9Var = this.T1;
        kz7 kz7Var = (kz7) i9Var.e;
        df9 df9Var = kz7.b2;
        ((kz7) i9Var.e).g1(kz7.e2, kz7Var.Y0(j), lk5Var, i, z);
    }

    public final void C(int i, yg6 yg6Var) {
        if (yg6Var.A1 != null && yg6Var.B1 != null) {
            gu5.b(k(yg6Var));
        }
        yg6Var.A1 = this;
        zk7 zk7Var = this.Z;
        ((qr7) zk7Var.b).a(i, yg6Var);
        ((mo) zk7Var.c).invoke();
        P();
        if (yg6Var.a) {
            this.Y++;
        }
        H();
        x98 x98Var = this.B1;
        if (x98Var != null) {
            yg6Var.d(x98Var);
        }
        if (yg6Var.U1.l > 0) {
            ch6 ch6Var = this.U1;
            ch6Var.d(ch6Var.l + 1);
        }
        if (yg6Var.d2 > 0) {
            b0(this.d2 + 1);
        }
    }

    public final void D() {
        if (this.X1) {
            i9 i9Var = this.T1;
            kz7 kz7Var = (nu5) i9Var.d;
            kz7 kz7Var2 = ((kz7) i9Var.e).E1;
            this.W1 = null;
            while (!x16.d(kz7Var, kz7Var2)) {
                if ((kz7Var != null ? kz7Var.Z1 : null) != null) {
                    this.W1 = kz7Var;
                    break;
                }
                kz7Var = kz7Var != null ? kz7Var.E1 : null;
            }
            this.X1 = false;
        }
        kz7 kz7Var3 = this.W1;
        if (kz7Var3 != null && kz7Var3.Z1 == null) {
            throw je3.s("layer was not set. This error is usually caused by operating off of the UI thread. Did you call invalidate() instead of postInvalidate()?");
        }
        if (kz7Var3 != null) {
            kz7Var3.i1();
            return;
        }
        yg6 yg6VarW = w();
        if (yg6VarW != null) {
            yg6VarW.D();
            return;
        }
        x98 x98Var = this.B1;
        if (x98Var != null) {
            ((vk) x98Var).invalidate();
        }
    }

    public final void E() {
        i9 i9Var = this.T1;
        kz7 kz7Var = (kz7) i9Var.e;
        nu5 nu5Var = (nu5) i9Var.d;
        while (kz7Var != nu5Var) {
            kz7Var.getClass();
            sg6 sg6Var = (sg6) kz7Var;
            w98 w98Var = sg6Var.Z1;
            if (w98Var != null) {
                ((ff5) w98Var).c();
            }
            kz7Var = sg6Var.D1;
        }
        w98 w98Var2 = nu5Var.Z1;
        if (w98Var2 != null) {
            ((ff5) w98Var2).c();
        }
    }

    public final void F() {
        if (this.a) {
            yg6 yg6VarW = w();
            if (yg6VarW != null) {
                yg6VarW.F();
                return;
            }
            return;
        }
        if (this.X != null) {
            U(this, false, 7);
        } else {
            W(this, false, 7);
        }
    }

    public final void G() {
        if (this.H1) {
            return;
        }
        if (((cz7) this.T1.c).f != null || this.Z1 != null) {
            this.F1 = true;
            return;
        }
        fba fbaVar = this.G1;
        this.H1 = true;
        z79 z79Var = new z79();
        z79Var.a = new fba();
        aa8 snapshotObserver = ((vk) bh6.a(this)).getSnapshotObserver();
        nk nkVar = new nk(19, this, z79Var);
        snapshotObserver.getClass();
        snapshotObserver.a.d(this, z98.g, nkVar);
        this.H1 = false;
        this.G1 = (fba) z79Var.a;
        this.F1 = false;
        vk vkVar = (vk) bh6.a(this);
        vkVar.getSemanticsOwner().b(this, fbaVar);
        vkVar.z();
    }

    public final void H() {
        yg6 yg6Var;
        if (this.Y > 0) {
            this.z1 = true;
        }
        if (!this.a || (yg6Var = this.A1) == null) {
            return;
        }
        yg6Var.H();
    }

    public final boolean I() {
        return this.B1 != null;
    }

    public final boolean J() {
        return this.U1.p.H1;
    }

    public final Boolean K() {
        l67 l67Var = this.U1.q;
        if (l67Var != null) {
            return Boolean.valueOf(l67Var.F1 != j67.c);
        }
        return null;
    }

    public final void L() {
        yg6 yg6VarW;
        if (this.Q1 == wg6.c) {
            f();
        }
        l67 l67Var = this.U1.q;
        l67Var.getClass();
        boolean z = true;
        try {
            l67Var.g = true;
            if (!l67Var.z1) {
                gu5.b("replace() called on item that was not placed");
            }
            l67Var.Q1 = false;
            if (l67Var.F1 == j67.c) {
                z = false;
            }
            l67Var.A0(l67Var.C1, l67Var.E1, l67Var.D1);
            if (z && !l67Var.Q1 && (yg6VarW = l67Var.f.a.w()) != null) {
                yg6VarW.T(false);
            }
        } finally {
            l67Var.g = false;
        }
    }

    public final void M(int i, int i2, int i3) {
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            zk7 zk7Var = this.Z;
            qr7 qr7Var = (qr7) zk7Var.b;
            mo moVar = (mo) zk7Var.c;
            Object objL = qr7Var.l(i5);
            moVar.invoke();
            ((qr7) zk7Var.b).a(i6, (yg6) objL);
            moVar.invoke();
        }
        P();
        H();
        F();
    }

    public final void N(yg6 yg6Var) {
        if (yg6Var.U1.l > 0) {
            ch6 ch6Var = this.U1;
            ch6Var.d(ch6Var.l - 1);
        }
        if (this.B1 != null) {
            yg6Var.h();
        }
        yg6Var.A1 = null;
        if (yg6Var.d2 > 0) {
            b0(this.d2 - 1);
        }
        ((kz7) yg6Var.T1.e).E1 = null;
        if (yg6Var.a) {
            this.Y--;
            qr7 qr7Var = (qr7) yg6Var.Z.b;
            Object[] objArr = qr7Var.a;
            int i = qr7Var.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((kz7) ((yg6) objArr[i2]).T1.e).E1 = null;
            }
        }
        H();
        P();
    }

    public final void O(kz7 kz7Var) {
        x98 x98Var = this.B1;
        s69 rectManager = x98Var != null ? ((vk) x98Var).getRectManager() : null;
        ch6 ch6Var = this.U1;
        boolean z = ch6Var.d != ug6.e || r() || q();
        if (this.g && rectManager != null) {
            if (kz7Var == ((kz7) this.T1.e)) {
                this.f = true;
                if (!z) {
                    rectManager.f(this);
                }
            } else {
                this.e = true;
                qr7 qr7VarA = A();
                Object[] objArr = qr7VarA.a;
                int i = qr7VarA.c;
                for (int i2 = 0; i2 < i; i2++) {
                    yg6 yg6Var = (yg6) objArr[i2];
                    yg6Var.f = true;
                    if (!z) {
                        rectManager.f(yg6Var);
                    }
                }
                if (this.g) {
                    rectManager.e = true;
                    fn fnVar = rectManager.b;
                    int i3 = this.b & 33554431;
                    long[] jArr = (long[]) fnVar.c;
                    int i4 = fnVar.b;
                    for (int i5 = 0; i5 < jArr.length - 2 && i5 < i4; i5 += 3) {
                        int i6 = i5 + 2;
                        long j = jArr[i6];
                        if ((((int) j) & 33554431) == i3) {
                            jArr[i6] = (((j >> 63) & 1) << 60) | j;
                            break;
                        }
                    }
                }
                rectManager.i();
            }
        }
        ch6Var.p.G0();
    }

    public final void P() {
        if (!this.a) {
            this.J1 = true;
            return;
        }
        yg6 yg6VarW = w();
        if (yg6VarW != null) {
            yg6VarW.P();
        }
    }

    public final void Q() {
        zk7 zk7Var = this.Z;
        int i = ((qr7) zk7Var.b).c;
        while (true) {
            i--;
            qr7 qr7Var = (qr7) zk7Var.b;
            if (-1 >= i) {
                qr7Var.h();
                ((mo) zk7Var.c).invoke();
                return;
            }
            N((yg6) qr7Var.a[i]);
        }
    }

    public final void R(int i, int i2) {
        if (i2 < 0) {
            gu5.a("count (" + i2 + ") must be greater than 0");
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            zk7 zk7Var = this.Z;
            N((yg6) ((qr7) zk7Var.b).a[i3]);
            Object objL = ((qr7) zk7Var.b).l(i3);
            ((mo) zk7Var.c).invoke();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void S() {
        yg6 yg6VarW;
        if (this.Q1 == wg6.c) {
            f();
        }
        ad7 ad7Var = this.U1.p;
        ch6 ch6Var = ad7Var.f;
        try {
            ad7Var.g = true;
            if (!ad7Var.y1) {
                gu5.b("replace called on unplaced item");
            }
            boolean z = ad7Var.H1;
            ad7Var.w0(ad7Var.B1, ad7Var.E1, ad7Var.C1, ad7Var.D1);
            if (z && !ad7Var.U1 && (yg6VarW = ch6Var.a.w()) != null) {
                yg6VarW.V(false);
            }
            ad7Var.g = false;
        } catch (Throwable th) {
            try {
                ch6Var.a.Z(th);
                throw null;
            } catch (Throwable th2) {
                ad7Var.g = false;
                throw th2;
            }
        }
    }

    public final void T(boolean z) {
        x98 x98Var;
        if (this.a || (x98Var = this.B1) == null) {
            return;
        }
        ((vk) x98Var).y(this, true, z);
    }

    public final void V(boolean z) {
        x98 x98Var;
        if (this.a || (x98Var = this.B1) == null) {
            return;
        }
        ((vk) x98Var).y(this, false, z);
    }

    public final void Y() {
        qr7 qr7VarA = A();
        Object[] objArr = qr7VarA.a;
        int i = qr7VarA.c;
        for (int i2 = 0; i2 < i; i2++) {
            yg6 yg6Var = (yg6) objArr[i2];
            wg6 wg6Var = yg6Var.R1;
            yg6Var.Q1 = wg6Var;
            if (wg6Var != wg6.c) {
                yg6Var.Y();
            }
        }
    }

    public final void Z(Throwable th) {
        t33 t33Var = this.P1;
        hc4 hc4Var = p33.a;
        qh8 qh8Var = (qh8) t33Var;
        qh8Var.getClass();
        o33 o33Var = (o33) wxe.j(qh8Var, hc4Var);
        if (o33Var == null) {
            throw th;
        }
        qxe.f(th, new uu1(26, o33Var, this));
        throw th;
    }

    @Override // defpackage.p13
    public final void a() {
        x7c x7cVar = this.C1;
        if (x7cVar != null) {
            x7cVar.a();
        }
        mh6 mh6Var = this.V1;
        if (mh6Var != null) {
            mh6Var.a();
        }
        i9 i9Var = this.T1;
        kz7 kz7Var = ((nu5) i9Var.d).D1;
        for (kz7 kz7Var2 = (kz7) i9Var.e; !x16.d(kz7Var2, kz7Var) && kz7Var2 != null; kz7Var2 = kz7Var2.D1) {
            kz7Var2.n1();
        }
    }

    public final void a0(jz3 jz3Var) {
        if (x16.d(this.M1, jz3Var)) {
            return;
        }
        this.M1 = jz3Var;
        F();
        yg6 yg6VarW = w();
        if (yg6VarW != null) {
            yg6VarW.D();
        } else {
            x98 x98Var = this.B1;
            if (x98Var != null) {
                ((vk) x98Var).invalidate();
            }
        }
        E();
        for (fl7 fl7Var = (fl7) this.T1.g; fl7Var != null; fl7Var = fl7Var.f) {
            fl7Var.e();
        }
    }

    @Override // defpackage.p13
    public final void b() {
        pj pjVar;
        x7c x7cVar = this.C1;
        if (x7cVar != null) {
            x7cVar.b();
        }
        mh6 mh6Var = this.V1;
        if (mh6Var != null) {
            mh6Var.j(true);
        }
        this.e2 = true;
        fl7 fl7Var = (wdb) this.T1.f;
        for (fl7 fl7Var2 = fl7Var; fl7Var2 != null; fl7Var2 = fl7Var2.e) {
            if (fl7Var2.B1) {
                fl7Var2.V0();
            }
        }
        for (fl7 fl7Var3 = fl7Var; fl7Var3 != null; fl7Var3 = fl7Var3.e) {
            if (fl7Var3.B1) {
                fl7Var3.X0();
            }
        }
        while (fl7Var != null) {
            if (fl7Var.B1) {
                fl7Var.R0();
            }
            fl7Var = fl7Var.e;
        }
        if (I()) {
            this.G1 = null;
            this.F1 = false;
        }
        x98 x98Var = this.B1;
        if (x98Var == null || (pjVar = ((vk) x98Var).e2) == null || !pjVar.X.f(this.b)) {
            return;
        }
        pjVar.a.C(pjVar.c, this.b, false);
    }

    public final void b0(int i) {
        yg6 yg6VarW;
        yg6 yg6VarW2;
        int i2 = this.d2;
        if (i2 != i) {
            if (i > 0 && i2 == 0 && (yg6VarW2 = w()) != null) {
                yg6VarW2.b0(yg6VarW2.d2 + 1);
            }
            if (i == 0 && this.d2 > 0 && (yg6VarW = w()) != null) {
                yg6VarW.b0(yg6VarW.d2 - 1);
            }
            this.d2 = i;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 5611. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void c(androidx.compose.ui.Modifier r20) {
        /*
            Method dump skipped, instruction units count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg6.c(androidx.compose.ui.Modifier):void");
    }

    public final void c0(yg6 yg6Var) {
        if (x16.d(yg6Var, this.X)) {
            return;
        }
        this.X = yg6Var;
        ch6 ch6Var = this.U1;
        if (yg6Var != null) {
            if (ch6Var.q == null) {
                ch6Var.q = new l67(ch6Var);
            }
            i9 i9Var = this.T1;
            kz7 kz7Var = ((nu5) i9Var.d).D1;
            for (kz7 kz7Var2 = (kz7) i9Var.e; !x16.d(kz7Var2, kz7Var) && kz7Var2 != null; kz7Var2 = kz7Var2.D1) {
                kz7Var2.W0();
            }
        } else {
            ch6Var.q = null;
            ch6Var.f = false;
            ch6Var.e = false;
        }
        F();
    }

    public final void d(x98 x98Var) {
        yg6 yg6Var;
        fba fbaVarY;
        if (this.B1 != null) {
            gu5.b("Cannot attach " + this + " as it already is attached.  Tree: " + g(0));
        }
        yg6 yg6Var2 = this.A1;
        if (yg6Var2 != null && !x16.d(yg6Var2.B1, x98Var)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(x98Var);
            sb.append(") than the parent's owner(");
            yg6 yg6VarW = w();
            sb.append(yg6VarW != null ? yg6VarW.B1 : null);
            sb.append("). This tree: ");
            sb.append(g(0));
            sb.append(" Parent tree: ");
            yg6 yg6Var3 = this.A1;
            sb.append(yg6Var3 != null ? yg6Var3.g(0) : null);
            gu5.b(sb.toString());
        }
        yg6 yg6VarW2 = w();
        ch6 ch6Var = this.U1;
        if (yg6VarW2 == null) {
            ch6Var.p.H1 = true;
            ((vk) x98Var).getRectManager().f(this);
            l67 l67Var = ch6Var.q;
            if (l67Var != null) {
                l67Var.F1 = j67.a;
            }
        }
        i9 i9Var = this.T1;
        ((kz7) i9Var.e).E1 = yg6VarW2 != null ? (nu5) yg6VarW2.T1.d : null;
        this.B1 = x98Var;
        this.D1 = (yg6VarW2 != null ? yg6VarW2.D1 : -1) + 1;
        Modifier modifier = this.Z1;
        if (modifier != null) {
            c(modifier);
        }
        this.Z1 = null;
        ((vk) x98Var).m135getLayoutNodes().i(this.b, this);
        yg6 yg6Var4 = this.A1;
        if (yg6Var4 == null || (yg6Var = yg6Var4.X) == null) {
            yg6Var = this.X;
        }
        c0(yg6Var);
        if (this.X == null && i9Var.f(512)) {
            c0(this);
        }
        if (!this.e2) {
            for (fl7 fl7Var = (fl7) i9Var.g; fl7Var != null; fl7Var = fl7Var.f) {
                fl7Var.Q0();
            }
        }
        qr7 qr7Var = (qr7) this.Z.b;
        Object[] objArr = qr7Var.a;
        int i = qr7Var.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((yg6) objArr[i2]).d(x98Var);
        }
        if (!this.e2) {
            i9Var.k();
        }
        F();
        if (yg6VarW2 != null) {
            yg6VarW2.F();
        }
        zq zqVar = this.a2;
        if (zqVar != null) {
            zqVar.invoke(x98Var);
        }
        ch6Var.j();
        if (!this.e2 && i9Var.f(8)) {
            G();
        }
        pj pjVar = ((vk) x98Var).e2;
        if (pjVar == null || (fbaVarY = y()) == null || !fbaVarY.a.b(pba.r)) {
            return;
        }
        pjVar.X.a(this.b);
        pjVar.a.C(pjVar.c, this.b, true);
    }

    public final void d0(bd7 bd7Var) {
        if (x16.d(this.K1, bd7Var)) {
            return;
        }
        this.K1 = bd7Var;
        q45 q45Var = this.L1;
        if (q45Var != null) {
            ((jra) ((androidx.compose.runtime.MutableState<Object>) q45Var.c)).setValue(bd7Var);
        }
        F();
    }

    public final void e() {
        this.R1 = this.Q1;
        wg6 wg6Var = wg6.c;
        this.Q1 = wg6Var;
        qr7 qr7VarA = A();
        Object[] objArr = qr7VarA.a;
        int i = qr7VarA.c;
        for (int i2 = 0; i2 < i; i2++) {
            yg6 yg6Var = (yg6) objArr[i2];
            if (yg6Var.Q1 != wg6Var) {
                yg6Var.e();
            }
        }
    }

    public final void e0(Modifier modifier) {
        if (this.a && this.Y1 != dl7.b) {
            gu5.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.e2) {
            gu5.a("modifier is updated when deactivated");
        }
        if (!I()) {
            this.Z1 = modifier;
            return;
        }
        c(modifier);
        if (this.F1) {
            G();
        }
    }

    public final void f() {
        this.R1 = this.Q1;
        this.Q1 = wg6.c;
        qr7 qr7VarA = A();
        Object[] objArr = qr7VarA.a;
        int i = qr7VarA.c;
        for (int i2 = 0; i2 < i; i2++) {
            yg6 yg6Var = (yg6) objArr[i2];
            if (yg6Var.Q1 == wg6.b) {
                yg6Var.f();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [fl7] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [fl7] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [qr7] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [qr7] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final void f0(v7c v7cVar) {
        if (x16.d(this.O1, v7cVar)) {
            return;
        }
        this.O1 = v7cVar;
        fl7 fl7Var = (fl7) this.T1.g;
        if ((fl7Var.d & 16) != 0) {
            while (fl7Var != null) {
                if ((fl7Var.c & 16) != 0) {
                    fl7 E = fl7Var;
                    qr7 qr7Var = null;
                    while (E != 0) {
                        if (E instanceof hp8) {
                            ((hp8) E).G0();
                        } else if ((E.c & 16) != 0 && (E instanceof oy3)) {
                            fl7 fl7Var2 = ((oy3) E).D1;
                            int i = 0;
                            E = E;
                            qr7Var = qr7Var;
                            while (fl7Var2 != null) {
                                if ((fl7Var2.c & 16) != 0) {
                                    i++;
                                    if (i == 1) {
                                        qr7Var = qr7Var;
                                        E = fl7Var2;
                                    } else {
                                        if (qr7Var == 0) {
                                            qr7Var = new qr7(new fl7[16]);
                                        }
                                        if (E != 0) {
                                            qr7Var.b(E);
                                            E = 0;
                                        }
                                        qr7Var.b(fl7Var2);
                                    }
                                }
                                fl7Var2 = fl7Var2.f;
                                E = E;
                                qr7Var = qr7Var;
                            }
                            if (i == 1) {
                            }
                        }
                        E = m1f.e(qr7Var);
                    }
                }
                if ((fl7Var.d & 16) == 0) {
                    return;
                } else {
                    fl7Var = fl7Var.f;
                }
            }
        }
    }

    public final String g(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        qr7 qr7VarA = A();
        Object[] objArr = qr7VarA.a;
        int i3 = qr7VarA.c;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(((yg6) objArr[i4]).g(i + 1));
        }
        String string = sb.toString();
        return i == 0 ? string.substring(0, string.length() - 1) : string;
    }

    public final void g0() {
        if (this.Y <= 0 || !this.z1) {
            return;
        }
        this.z1 = false;
        qr7 qr7Var = this.y1;
        if (qr7Var == null) {
            qr7Var = new qr7(new yg6[16]);
            this.y1 = qr7Var;
        }
        qr7Var.h();
        qr7 qr7Var2 = (qr7) this.Z.b;
        Object[] objArr = qr7Var2.a;
        int i = qr7Var2.c;
        for (int i2 = 0; i2 < i; i2++) {
            yg6 yg6Var = (yg6) objArr[i2];
            if (yg6Var.a) {
                qr7Var.c(qr7Var.c, yg6Var.A());
            } else {
                qr7Var.b(yg6Var);
            }
        }
        ch6 ch6Var = this.U1;
        ch6Var.p.O1 = true;
        l67 l67Var = ch6Var.q;
        if (l67Var != null) {
            l67Var.I1 = true;
        }
    }

    public final void h() {
        zg6 zg6Var;
        x98 x98Var = this.B1;
        if (x98Var == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            yg6 yg6VarW = w();
            sb.append(yg6VarW != null ? yg6VarW.g(0) : null);
            gu5.c(sb.toString());
            lo3.c();
            return;
        }
        yg6 yg6VarW2 = w();
        ch6 ch6Var = this.U1;
        if (yg6VarW2 != null) {
            yg6VarW2.D();
            yg6VarW2.F();
            ad7 ad7Var = ch6Var.p;
            wg6 wg6Var = wg6.c;
            ad7Var.z1 = wg6Var;
            l67 l67Var = ch6Var.q;
            if (l67Var != null) {
                l67Var.Z = wg6Var;
            }
        }
        zg6 zg6Var2 = ch6Var.p.M1;
        zg6Var2.b = true;
        zg6Var2.c = false;
        zg6Var2.e = false;
        zg6Var2.d = false;
        zg6Var2.f = false;
        zg6Var2.g = false;
        zg6Var2.h = null;
        l67 l67Var2 = ch6Var.q;
        if (l67Var2 != null && (zg6Var = l67Var2.G1) != null) {
            zg6Var.b = true;
            zg6Var.c = false;
            zg6Var.e = false;
            zg6Var.d = false;
            zg6Var.f = false;
            zg6Var.g = false;
            zg6Var.h = null;
        }
        i9 i9Var = this.T1;
        fl7 fl7Var = (wdb) i9Var.f;
        kz7 kz7Var = ((nu5) i9Var.d).D1;
        for (kz7 kz7Var2 = (kz7) i9Var.e; !x16.d(kz7Var2, kz7Var) && kz7Var2 != null; kz7Var2 = kz7Var2.D1) {
            kz7Var2.t1();
            if (kz7Var2.C1.J()) {
                kz7Var2.o1();
            }
        }
        ar arVar = this.b2;
        if (arVar != null) {
            arVar.invoke(x98Var);
        }
        for (fl7 fl7Var2 = fl7Var; fl7Var2 != null; fl7Var2 = fl7Var2.e) {
            if (fl7Var2.B1) {
                fl7Var2.X0();
            }
        }
        this.E1 = true;
        qr7 qr7Var = (qr7) this.Z.b;
        Object[] objArr = qr7Var.a;
        int i = qr7Var.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((yg6) objArr[i2]).h();
        }
        this.E1 = false;
        while (fl7Var != null) {
            if (fl7Var.B1) {
                fl7Var.R0();
            }
            fl7Var = fl7Var.e;
        }
        vk vkVar = (vk) x98Var;
        vkVar.m135getLayoutNodes().g(this.b);
        gv3 gv3Var = vkVar.n2;
        qp2 qp2Var = (qp2) gv3Var.f;
        ((jc5) qp2Var.b).E(this);
        ((jc5) qp2Var.c).E(this);
        ((jc5) qp2Var.d).E(this);
        ((qr7) ((zk7) gv3Var.g).b).k(this);
        vkVar.f2 = true;
        pj pjVar = vkVar.e2;
        if (pjVar != null && pjVar.X.f(this.b)) {
            pjVar.a.C(pjVar.c, this.b, false);
        }
        vkVar.getRectManager().g(this);
        this.B1 = null;
        c0(null);
        this.D1 = 0;
        ad7 ad7Var2 = ch6Var.p;
        ad7Var2.Y = Integer.MAX_VALUE;
        ad7Var2.X = Integer.MAX_VALUE;
        ad7Var2.H1 = false;
        l67 l67Var3 = ch6Var.q;
        if (l67Var3 != null) {
            l67Var3.Y = Integer.MAX_VALUE;
            l67Var3.X = Integer.MAX_VALUE;
            l67Var3.F1 = j67.c;
        }
        if (i9Var.f(8)) {
            fba fbaVar = this.G1;
            this.G1 = null;
            this.F1 = false;
            vkVar.getSemanticsOwner().b(this, fbaVar);
            vkVar.z();
        }
    }

    @Override // defpackage.p13
    public final void i() {
        s69 rectManager;
        pj pjVar;
        s69 rectManager2;
        if (!I()) {
            gu5.a("onReuse is only expected on attached node");
        }
        x7c x7cVar = this.C1;
        if (x7cVar != null) {
            x7cVar.i();
        }
        mh6 mh6Var = this.V1;
        if (mh6Var != null) {
            mh6Var.j(false);
        }
        this.H1 = false;
        boolean z = this.e2;
        i9 i9Var = this.T1;
        if (z) {
            this.e2 = false;
        } else {
            fl7 fl7Var = (wdb) i9Var.f;
            for (fl7 fl7Var2 = fl7Var; fl7Var2 != null; fl7Var2 = fl7Var2.e) {
                if (fl7Var2.B1) {
                    fl7Var2.V0();
                }
            }
            for (fl7 fl7Var3 = fl7Var; fl7Var3 != null; fl7Var3 = fl7Var3.e) {
                if (fl7Var3.B1) {
                    fl7Var3.X0();
                }
            }
            while (fl7Var != null) {
                if (fl7Var.B1) {
                    fl7Var.R0();
                }
                fl7Var = fl7Var.e;
            }
        }
        int i = this.b;
        x98 x98Var = this.B1;
        if (x98Var != null && (rectManager2 = ((vk) x98Var).getRectManager()) != null) {
            rectManager2.g(this);
        }
        this.b = hba.a.addAndGet(1);
        x98 x98Var2 = this.B1;
        if (x98Var2 != null) {
            vk vkVar = (vk) x98Var2;
            vkVar.m135getLayoutNodes().g(i);
            vkVar.m135getLayoutNodes().i(this.b, this);
        }
        for (fl7 fl7Var4 = (fl7) i9Var.g; fl7Var4 != null; fl7Var4 = fl7Var4.f) {
            fl7Var4.Q0();
        }
        i9Var.k();
        if (i9Var.f(8)) {
            G();
        }
        X(this);
        x98 x98Var3 = this.B1;
        if (x98Var3 != null && (pjVar = ((vk) x98Var3).e2) != null) {
            vk vkVar2 = pjVar.c;
            fo5 fo5Var = pjVar.a;
            cq7 cq7Var = pjVar.X;
            if (cq7Var.f(i)) {
                fo5Var.C(vkVar2, i, false);
            }
            fba fbaVarY = y();
            if (fbaVarY != null && fbaVarY.a.b(pba.r)) {
                cq7Var.a(this.b);
                fo5Var.C(vkVar2, this.b, true);
            }
        }
        x98 x98Var4 = this.B1;
        if (x98Var4 == null || (rectManager = ((vk) x98Var4).getRectManager()) == null) {
            return;
        }
        rectManager.f(this);
    }

    public final void j(vh1 vh1Var, df5 df5Var) {
        try {
            ((kz7) this.T1.e).U0(vh1Var, df5Var);
        } catch (Throwable th) {
            Z(th);
            throw null;
        }
    }

    public final void l() {
        if (this.X != null) {
            U(this, false, 5);
        } else {
            W(this, false, 5);
        }
        ad7 ad7Var = this.U1.p;
        fa3 fa3Var = ad7Var.Z ? new fa3(ad7Var.d) : null;
        x98 x98Var = this.B1;
        if (fa3Var != null) {
            if (x98Var != null) {
                ((vk) x98Var).t(this, fa3Var.a);
            }
        } else if (x98Var != null) {
            ((vk) x98Var).s(true);
        }
    }

    public final List m() {
        l67 l67Var = this.U1.q;
        l67Var.getClass();
        qr7 qr7Var = l67Var.H1;
        ch6 ch6Var = l67Var.f;
        ch6Var.a.o();
        if (!l67Var.I1) {
            return qr7Var.g();
        }
        yg6 yg6Var = ch6Var.a;
        qr7 qr7VarA = yg6Var.A();
        Object[] objArr = qr7VarA.a;
        int i = qr7VarA.c;
        for (int i2 = 0; i2 < i; i2++) {
            yg6 yg6Var2 = (yg6) objArr[i2];
            if (qr7Var.c <= i2) {
                l67 l67Var2 = yg6Var2.U1.q;
                l67Var2.getClass();
                qr7Var.b(l67Var2);
            } else {
                l67 l67Var3 = yg6Var2.U1.q;
                l67Var3.getClass();
                Object[] objArr2 = qr7Var.a;
                Object obj = objArr2[i2];
                objArr2[i2] = l67Var3;
            }
        }
        qr7Var.m(((qr7) ((rq7) yg6Var.o()).b).c, qr7Var.c);
        l67Var.I1 = false;
        return qr7Var.g();
    }

    public final List n() {
        return this.U1.p.n0();
    }

    public final List o() {
        return A().g();
    }

    public final List p() {
        return ((qr7) this.Z.b).g();
    }

    public final boolean q() {
        return this.U1.p.K1;
    }

    public final boolean r() {
        return this.U1.p.J1;
    }

    public final wg6 s() {
        return this.U1.p.z1;
    }

    public final wg6 t() {
        wg6 wg6Var;
        l67 l67Var = this.U1.q;
        return (l67Var == null || (wg6Var = l67Var.Z) == null) ? wg6.c : wg6Var;
    }

    public final String toString() {
        return qde.g(this) + " children: " + ((qr7) ((rq7) o()).b).c + " measurePolicy: " + this.K1 + " deactivated: " + this.e2;
    }

    public final q45 u() {
        q45 q45Var = this.L1;
        if (q45Var != null) {
            return q45Var;
        }
        q45 q45Var2 = new q45(this, this.K1);
        this.L1 = q45Var2;
        return q45Var2;
    }

    @Override // defpackage.y98
    public final boolean v() {
        return I();
    }

    public final yg6 w() {
        yg6 yg6Var = this.A1;
        while (yg6Var != null && yg6Var.a) {
            yg6Var = yg6Var.A1;
        }
        return yg6Var;
    }

    public final int x() {
        return this.U1.p.Y;
    }

    public final fba y() {
        if (I() && !this.e2 && this.T1.f(8)) {
            return this.G1;
        }
        return null;
    }

    public final qr7 z() {
        boolean z = this.J1;
        qr7 qr7Var = this.I1;
        if (z) {
            qr7Var.h();
            qr7Var.c(qr7Var.c, A());
            Arrays.sort(qr7Var.a, 0, qr7Var.c, h2);
            this.J1 = false;
        }
        return qr7Var;
    }

    public yg6(int i) {
        this((i & 1) == 0, hba.a.addAndGet(1));
    }
}
