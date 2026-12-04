package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.ExoTimeoutException;
import androidx.media3.exoplayer.image.ImageOutput;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class sq4 extends gp0 implements ExoPlayer {
    public final nr6 A1;
    public se7 A2;
    public final CopyOnWriteArraySet B1;
    public fn8 B2;
    public final enb C1;
    public int C2;
    public final ArrayList D1;
    public long D2;
    public final boolean E1;
    public final df7 F1;
    public final oo3 G1;
    public final Looper H1;
    public final xo3 I1;
    public final pcb J1;
    public final oq4 K1;
    public final pq4 L1;
    public final v20 M1;
    public final j33 N1;
    public final vs5 O1;
    public final long P1;
    public final qc Q1;
    public final i9 R1;
    public final qp2 S1;
    public final bp3 T1;
    public final bp3 U1;
    public int V1;
    public boolean W1;
    public final jp0[] X;
    public int X1;
    public final ot3 Y;
    public int Y1;
    public final tcb Z;
    public boolean Z1;
    public boolean a2;
    public final uqb b;
    public as5 b2;
    public final qn8 c;
    public final i2a c2;
    public final f43 d;
    public ila d2;
    public final Context e;
    public qn8 e2;
    public final sq4 f;
    public se7 f2;
    public final jp0[] g;
    public Object g2;
    public Surface h2;
    public SurfaceHolder i2;
    public nxa j2;
    public boolean k2;
    public TextureView l2;
    public final int m2;
    public rna n2;
    public hc0 o2;
    public float p2;
    public boolean q2;
    public ph3 r2;
    public final boolean s2;
    public boolean t2;
    public final int u2;
    public boolean v2;
    public l6c w2;
    public final long x2;
    public final jq4 y1;
    public final long y2;
    public final ar4 z1;
    public final long z2;

    static {
        qe7.a("media3.exoplayer");
    }

    public sq4(bq4 bq4Var) {
        qp2 qp2Var;
        super(1);
        this.d = new f43();
        try {
            sme.j("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + m1c.a + "]");
            Context context = bq4Var.a;
            this.e = context.getApplicationContext();
            h21 h21Var = bq4Var.h;
            pcb pcbVar = bq4Var.b;
            h21Var.getClass();
            this.G1 = new oo3(pcbVar);
            this.u2 = bq4Var.j;
            this.o2 = bq4Var.k;
            this.m2 = bq4Var.l;
            this.q2 = false;
            this.P1 = bq4Var.u;
            oq4 oq4Var = new oq4(this);
            this.K1 = oq4Var;
            this.L1 = new pq4();
            Handler handler = new Handler(bq4Var.i);
            cb9 cb9Var = (cb9) bq4Var.c.get();
            jp0[] jp0VarArrB = cb9Var.b(handler, oq4Var, oq4Var, oq4Var, oq4Var);
            this.g = jp0VarArrB;
            q4f.q(jp0VarArrB.length > 0);
            this.X = new jp0[jp0VarArrB.length];
            int i = 0;
            while (true) {
                jp0[] jp0VarArr = this.X;
                if (i >= jp0VarArr.length) {
                    break;
                }
                cb9Var.a(this.g[i]);
                jp0VarArr[i] = null;
                i++;
            }
            ot3 ot3Var = (ot3) bq4Var.e.get();
            this.Y = ot3Var;
            this.F1 = (df7) bq4Var.d.get();
            xo3 xo3Var = (xo3) bq4Var.g.get();
            this.I1 = xo3Var;
            this.E1 = bq4Var.m;
            f8a f8aVar = bq4Var.n;
            this.x2 = bq4Var.p;
            this.y2 = bq4Var.q;
            this.z2 = bq4Var.r;
            this.c2 = bq4Var.o;
            Looper looper = bq4Var.i;
            this.H1 = looper;
            pcb pcbVar2 = bq4Var.b;
            this.J1 = pcbVar2;
            this.f = this;
            this.A1 = new nr6(new CopyOnWriteArraySet(), looper, looper.getThread(), pcbVar2, new cp4(this, 3), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.B1 = copyOnWriteArraySet;
            this.D1 = new ArrayList();
            this.d2 = new ila();
            jp0[] jp0VarArr2 = this.g;
            uqb uqbVar = new uqb(new ab9[jp0VarArr2.length], new cr4[jp0VarArr2.length], zqb.b, (Object) null);
            this.b = uqbVar;
            this.C1 = new enb();
            pn8 pn8Var = new pn8();
            pn8Var.a.c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            ot3Var.getClass();
            pn8Var.a(29, true);
            qn8 qn8VarB = pn8Var.b();
            this.c = qn8VarB;
            pn8 pn8Var2 = new pn8();
            sw0 sw0Var = pn8Var2.a;
            SparseBooleanArray sparseBooleanArray = qn8VarB.a.a;
            for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
                q4f.j(i2, sparseBooleanArray.size());
                sw0Var.a(sparseBooleanArray.keyAt(i2));
            }
            sw0Var.a(4);
            sw0Var.a(10);
            this.e2 = pn8Var2.b();
            this.Z = pcbVar2.a(looper, null);
            jq4 jq4Var = new jq4(this);
            this.y1 = jq4Var;
            this.B2 = fn8.k(uqbVar);
            this.G1.O(this, looper);
            final lo8 lo8Var = new lo8(bq4Var.B);
            ar4 ar4Var = new ar4(this.e, this.g, this.X, ot3Var, uqbVar, (dr3) bq4Var.f.get(), xo3Var, this.V1, this.W1, this.G1, f8aVar, bq4Var.s, bq4Var.t, bq4Var.C, looper, pcbVar2, jq4Var, lo8Var, this.L1, bq4Var.D);
            tcb tcbVar = ar4Var.g;
            this.z1 = ar4Var;
            Looper looper2 = ar4Var.Y;
            this.p2 = 1.0f;
            this.V1 = 0;
            se7 se7Var = se7.C;
            this.f2 = se7Var;
            this.A2 = se7Var;
            this.C2 = -1;
            this.r2 = ph3.c;
            this.s2 = true;
            oo3 oo3Var = this.G1;
            nr6 nr6Var = this.A1;
            oo3Var.getClass();
            nr6Var.a(oo3Var);
            Handler handler2 = new Handler(looper);
            oo3 oo3Var2 = this.G1;
            oo3Var2.getClass();
            go0 go0Var = xo3Var.c;
            go0Var.getClass();
            CopyOnWriteArrayList<fo0> copyOnWriteArrayList = go0Var.a;
            for (fo0 fo0Var : copyOnWriteArrayList) {
                if (fo0Var.b == oo3Var2) {
                    fo0Var.c = true;
                    copyOnWriteArrayList.remove(fo0Var);
                }
            }
            copyOnWriteArrayList.add(new fo0(handler2, oo3Var2));
            copyOnWriteArraySet.add(this.K1);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                final Context context2 = this.e;
                final boolean z = bq4Var.z;
                qp2Var = null;
                pcbVar2.a(ar4Var.Y, null).f(new Runnable() { // from class: mq4
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context3 = context2;
                        boolean z2 = z;
                        sq4 sq4Var = this;
                        lo8 lo8Var2 = lo8Var;
                        MediaMetricsManager mediaMetricsManagerF = mb3.f(context3.getSystemService("media_metrics"));
                        ue7 ue7Var = mediaMetricsManagerF == null ? null : new ue7(context3, mediaMetricsManagerF.createPlaybackSession());
                        if (ue7Var == null) {
                            sme.m("ExoPlayerImpl", "MediaMetricsService unavailable.");
                            return;
                        }
                        if (z2) {
                            oo3 oo3Var3 = sq4Var.G1;
                            oo3Var3.getClass();
                            oo3Var3.f.a(ue7Var);
                        }
                        LogSessionId sessionId = ue7Var.d.getSessionId();
                        synchronized (lo8Var2) {
                            z76 z76Var = lo8Var2.b;
                            z76Var.getClass();
                            LogSessionId logSessionId = (LogSessionId) z76Var.b;
                            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                            q4f.q(logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE));
                            z76Var.b = sessionId;
                        }
                    }
                });
            } else {
                qp2Var = null;
            }
            qc qcVar = new qc(0, looper2, looper, pcbVar2, new jq4(this));
            this.Q1 = qcVar;
            qcVar.G(new ct3(this, 12));
            v20 v20Var = new v20(bq4Var.a, looper2, bq4Var.i, this.K1, pcbVar2);
            this.M1 = v20Var;
            v20Var.B();
            boolean z2 = (bq4Var.v == Integer.MAX_VALUE || bq4Var.w == Integer.MAX_VALUE || bq4Var.x == Integer.MAX_VALUE || bq4Var.y == Integer.MAX_VALUE) ? false : true;
            j33 j33Var = new j33(context, looper2, pcbVar2);
            this.N1 = j33Var;
            if (j33Var.e != z2) {
                j33Var.e = z2;
                j33Var.b(z2, j33Var.f);
            }
            this.O1 = new vs5(context, looper2, pcbVar2);
            int i4 = g04.c;
            this.w2 = l6c.d;
            this.n2 = rna.c;
            this.S1 = i3 >= 34 ? new qp2(this, context) : qp2Var;
            this.T1 = new bp3(25);
            this.U1 = new bp3(25);
            this.R1 = new i9(this, this.K1, this.J1, bq4Var.v, bq4Var.w, bq4Var.x, bq4Var.y);
            tcbVar.d(38, this.c2).b();
            tcbVar.c(31, 0, this.o2, 0).b();
            d1(1, this.o2, 3);
            d1(2, Integer.valueOf(this.m2), 4);
            d1(2, 0, 5);
            d1(1, Boolean.valueOf(this.q2), 9);
            d1(6, this.L1, 8);
            d1(-1, Integer.valueOf(this.u2), 16);
        } finally {
            this.d.e();
        }
    }

    public static long S0(fn8 fn8Var) {
        fnb fnbVar = new fnb();
        enb enbVar = new enb();
        fn8Var.a.g(fn8Var.b.a, enbVar);
        long j = fn8Var.c;
        return j == -9223372036854775807L ? fn8Var.a.m(enbVar.c, fnbVar, 0L).j : enbVar.e + j;
    }

    public static fn8 V0(fn8 fn8Var, int i) {
        fn8 fn8VarH = fn8Var.h(i);
        return (i == 1 || i == 4) ? fn8VarH.b(false) : fn8VarH;
    }

    public final se7 A0() {
        gnb gnbVarL0 = L0();
        if (gnbVarL0.p()) {
            return this.A2;
        }
        pe7 pe7Var = gnbVarL0.m(H0(), (fnb) this.a, 0L).b;
        bl3 bl3VarA = this.A2.a();
        se7 se7Var = pe7Var.d;
        if (se7Var != null) {
            tr5 tr5Var = se7Var.B;
            byte[] bArr = se7Var.f;
            CharSequence charSequence = se7Var.a;
            if (charSequence != null) {
                bl3VarA.a = charSequence;
            }
            CharSequence charSequence2 = se7Var.b;
            if (charSequence2 != null) {
                bl3VarA.b = charSequence2;
            }
            CharSequence charSequence3 = se7Var.c;
            if (charSequence3 != null) {
                bl3VarA.c = charSequence3;
            }
            CharSequence charSequence4 = se7Var.d;
            if (charSequence4 != null) {
                bl3VarA.d = charSequence4;
            }
            CharSequence charSequence5 = se7Var.e;
            if (charSequence5 != null) {
                bl3VarA.e = charSequence5;
            }
            if (bArr != null) {
                Integer num = se7Var.g;
                bl3VarA.f = bArr == null ? null : (byte[]) bArr.clone();
                bl3VarA.g = num;
                se7 se7Var2 = se7.C;
            }
            Integer num2 = se7Var.h;
            if (num2 != null) {
                bl3VarA.h = num2;
            }
            Integer num3 = se7Var.i;
            if (num3 != null) {
                bl3VarA.i = num3;
            }
            Integer num4 = se7Var.j;
            if (num4 != null) {
                bl3VarA.j = num4;
            }
            Boolean bool = se7Var.k;
            if (bool != null) {
                bl3VarA.k = bool;
            }
            Integer num5 = se7Var.l;
            if (num5 != null) {
                bl3VarA.l = num5;
            }
            Integer num6 = se7Var.m;
            if (num6 != null) {
                bl3VarA.l = num6;
            }
            Integer num7 = se7Var.n;
            if (num7 != null) {
                bl3VarA.m = num7;
            }
            Integer num8 = se7Var.o;
            if (num8 != null) {
                bl3VarA.n = num8;
            }
            Integer num9 = se7Var.p;
            if (num9 != null) {
                bl3VarA.o = num9;
            }
            Integer num10 = se7Var.q;
            if (num10 != null) {
                bl3VarA.p = num10;
            }
            Integer num11 = se7Var.r;
            if (num11 != null) {
                bl3VarA.q = num11;
            }
            CharSequence charSequence6 = se7Var.s;
            if (charSequence6 != null) {
                bl3VarA.r = charSequence6;
            }
            CharSequence charSequence7 = se7Var.t;
            if (charSequence7 != null) {
                bl3VarA.s = charSequence7;
            }
            CharSequence charSequence8 = se7Var.u;
            if (charSequence8 != null) {
                bl3VarA.t = charSequence8;
            }
            CharSequence charSequence9 = se7Var.v;
            if (charSequence9 != null) {
                bl3VarA.u = charSequence9;
            }
            Integer num12 = se7Var.w;
            if (num12 != null) {
                bl3VarA.v = num12;
            }
            Integer num13 = se7Var.x;
            if (num13 != null) {
                bl3VarA.w = num13;
            }
            CharSequence charSequence10 = se7Var.y;
            if (charSequence10 != null) {
                bl3VarA.x = charSequence10;
            }
            CharSequence charSequence11 = se7Var.z;
            if (charSequence11 != null) {
                bl3VarA.y = charSequence11;
            }
            Integer num14 = se7Var.A;
            if (num14 != null) {
                bl3VarA.z = num14;
            }
            if (!tr5Var.isEmpty()) {
                bl3VarA.A = tr5.q(tr5Var);
            }
        }
        return new se7(bl3VarA);
    }

    public final void B0() {
        t1();
        c1();
        k1(null);
        Y0(0, 0);
    }

    public final no8 C0(mo8 mo8Var) {
        int iN0 = N0(this.B2);
        gnb gnbVar = this.B2.a;
        if (iN0 == -1) {
            iN0 = 0;
        }
        ar4 ar4Var = this.z1;
        return new no8(ar4Var, mo8Var, gnbVar, iN0, ar4Var.Y);
    }

    public final long D0() {
        t1();
        if (this.B2.a.p()) {
            return this.D2;
        }
        fn8 fn8Var = this.B2;
        long j = 0;
        if (fn8Var.k.d != fn8Var.b.d) {
            return m1c.T(fn8Var.a.m(H0(), (fnb) this.a, 0L).k);
        }
        long j2 = fn8Var.q;
        if (this.B2.k.c()) {
            fn8 fn8Var2 = this.B2;
            fn8Var2.a.g(fn8Var2.k.a, this.C1).d(this.B2.k.b);
        } else {
            j = j2;
        }
        fn8 fn8Var3 = this.B2;
        gnb gnbVar = fn8Var3.a;
        Object obj = fn8Var3.k.a;
        enb enbVar = this.C1;
        gnbVar.g(obj, enbVar);
        return m1c.T(j + enbVar.e);
    }

    public final long E0(fn8 fn8Var) {
        ef7 ef7Var = fn8Var.b;
        long j = fn8Var.c;
        gnb gnbVar = fn8Var.a;
        if (!ef7Var.c()) {
            return m1c.T(K0(fn8Var));
        }
        Object obj = fn8Var.b.a;
        enb enbVar = this.C1;
        gnbVar.g(obj, enbVar);
        if (j == -9223372036854775807L) {
            return m1c.T(gnbVar.m(N0(fn8Var), (fnb) this.a, 0L).j);
        }
        return m1c.T(j) + m1c.T(enbVar.e);
    }

    public final int F0() {
        t1();
        if (U0()) {
            return this.B2.b.b;
        }
        return -1;
    }

    public final int G0() {
        t1();
        if (U0()) {
            return this.B2.b.c;
        }
        return -1;
    }

    public final int H0() {
        t1();
        int iN0 = N0(this.B2);
        if (iN0 == -1) {
            return 0;
        }
        return iN0;
    }

    public final int I0() {
        t1();
        if (!this.B2.a.p()) {
            fn8 fn8Var = this.B2;
            return fn8Var.a.b(fn8Var.b.a);
        }
        int i = this.C2;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    public final long J0() {
        t1();
        return m1c.T(K0(this.B2));
    }

    public final long K0(fn8 fn8Var) {
        if (fn8Var.a.p()) {
            return m1c.I(this.D2);
        }
        long jL = fn8Var.p ? fn8Var.l() : fn8Var.s;
        if (fn8Var.b.c()) {
            return jL;
        }
        gnb gnbVar = fn8Var.a;
        Object obj = fn8Var.b.a;
        enb enbVar = this.C1;
        gnbVar.g(obj, enbVar);
        return jL + enbVar.e;
    }

    public final gnb L0() {
        t1();
        return this.B2.a;
    }

    public final zqb M0() {
        t1();
        return (zqb) this.B2.i.e;
    }

    public final int N0(fn8 fn8Var) {
        return fn8Var.a.p() ? this.C2 : fn8Var.a.g(fn8Var.b.a, this.C1).c;
    }

    public final long O0() {
        t1();
        if (!U0()) {
            return s();
        }
        fn8 fn8Var = this.B2;
        ef7 ef7Var = fn8Var.b;
        gnb gnbVar = fn8Var.a;
        Object obj = ef7Var.a;
        enb enbVar = this.C1;
        gnbVar.g(obj, enbVar);
        return m1c.T(enbVar.a(ef7Var.b, ef7Var.c));
    }

    public final boolean P0() {
        t1();
        return this.B2.l;
    }

    public final int Q0() {
        t1();
        return this.B2.e;
    }

    public final int R0() {
        t1();
        return this.B2.n;
    }

    public final tqb T0() {
        t1();
        jt3 jt3Var = this.Y.e;
        if (!this.a2) {
            return jt3Var;
        }
        jt3Var.getClass();
        it3 it3Var = new it3(jt3Var);
        it3Var.j(this.b2);
        return new jt3(it3Var);
    }

    @Override // defpackage.gp0
    public final void U(int i, long j, boolean z) {
        t1();
        if (i == -1) {
            return;
        }
        q4f.f(i >= 0);
        gnb gnbVar = this.B2.a;
        if (gnbVar.p() || i < gnbVar.o()) {
            oo3 oo3Var = this.G1;
            if (!oo3Var.Y) {
                mi miVarI = oo3Var.I();
                oo3Var.Y = true;
                oo3Var.N(miVarI, -1, new lo3(7));
            }
            this.X1++;
            if (U0()) {
                sme.m("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                xq4 xq4Var = new xq4(this.B2);
                xq4Var.e(1);
                sq4 sq4Var = this.y1.a;
                sq4Var.Z.f(new ps3(12, sq4Var, xq4Var));
                return;
            }
            fn8 fn8VarH = this.B2;
            int i2 = fn8VarH.e;
            if (i2 == 3 || (i2 == 4 && !gnbVar.p())) {
                fn8VarH = this.B2.h(2);
            }
            int iH0 = H0();
            fn8 fn8VarW0 = W0(fn8VarH, gnbVar, X0(gnbVar, i, j));
            this.z1.g.d(3, new zq4(gnbVar, i, m1c.I(j))).b();
            r1(fn8VarW0, 0, true, 1, K0(fn8VarW0), iH0, z);
        }
    }

    public final boolean U0() {
        t1();
        return this.B2.b.c();
    }

    public final fn8 W0(fn8 fn8Var, gnb gnbVar, Pair pair) {
        List list;
        q4f.f(gnbVar.p() || pair != null);
        gnb gnbVar2 = fn8Var.a;
        long jE0 = E0(fn8Var);
        fn8 fn8VarJ = fn8Var.j(gnbVar);
        if (gnbVar.p()) {
            ef7 ef7Var = fn8.u;
            long jI = m1c.I(this.D2);
            jqb jqbVar = jqb.d;
            uqb uqbVar = this.b;
            u05 u05Var = tr5.b;
            fn8 fn8VarC = fn8VarJ.d(ef7Var, jI, jI, jI, 0L, jqbVar, uqbVar, f99.e).c(ef7Var);
            fn8VarC.q = fn8VarC.s;
            return fn8VarC;
        }
        Object obj = fn8VarJ.b.a;
        String str = m1c.a;
        boolean zEquals = obj.equals(pair.first);
        ef7 ef7Var2 = !zEquals ? new ef7(pair.first) : fn8VarJ.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jI2 = m1c.I(jE0);
        if (!gnbVar2.p()) {
            jI2 -= gnbVar2.g(obj, this.C1).e;
            if (zEquals && jI2 - jLongValue == 1 && jI2 == gnbVar2.g(obj, this.C1).d) {
                jI2--;
            }
        }
        if (!zEquals || jLongValue < jI2) {
            ef7 ef7Var3 = ef7Var2;
            q4f.q(!ef7Var3.c());
            jqb jqbVar2 = !zEquals ? jqb.d : fn8VarJ.h;
            uqb uqbVar2 = !zEquals ? this.b : fn8VarJ.i;
            if (zEquals) {
                list = fn8VarJ.j;
            } else {
                u05 u05Var2 = tr5.b;
                list = f99.e;
            }
            fn8 fn8VarC2 = fn8VarJ.d(ef7Var3, jLongValue, jLongValue, jLongValue, 0L, jqbVar2, uqbVar2, list).c(ef7Var3);
            fn8VarC2.q = jLongValue;
            return fn8VarC2;
        }
        if (jLongValue != jI2) {
            ef7 ef7Var4 = ef7Var2;
            q4f.q(!ef7Var4.c());
            long jMax = Math.max(0L, fn8VarJ.r - (jLongValue - jI2));
            long j = fn8VarJ.q;
            if (fn8VarJ.k.equals(fn8VarJ.b)) {
                j = jLongValue + jMax;
            }
            fn8 fn8VarD = fn8VarJ.d(ef7Var4, jLongValue, jLongValue, jLongValue, jMax, fn8VarJ.h, fn8VarJ.i, fn8VarJ.j);
            fn8VarD.q = j;
            return fn8VarD;
        }
        int iB = gnbVar.b(fn8VarJ.k.a);
        if (iB != -1 && gnbVar.f(iB, this.C1, false).c == gnbVar.g(ef7Var2.a, this.C1).c) {
            return fn8VarJ;
        }
        gnbVar.g(ef7Var2.a, this.C1);
        boolean zC = ef7Var2.c();
        enb enbVar = this.C1;
        long jA = zC ? enbVar.a(ef7Var2.b, ef7Var2.c) : enbVar.d;
        ef7 ef7Var5 = ef7Var2;
        fn8 fn8VarC3 = fn8VarJ.d(ef7Var5, fn8VarJ.s, fn8VarJ.s, fn8VarJ.d, jA - fn8VarJ.s, fn8VarJ.h, fn8VarJ.i, fn8VarJ.j).c(ef7Var5);
        fn8VarC3.q = jA;
        return fn8VarC3;
    }

    public final Pair X0(gnb gnbVar, int i, long j) {
        fnb fnbVar = (fnb) this.a;
        if (gnbVar.p()) {
            this.C2 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.D2 = j;
            return null;
        }
        if (i == -1 || i >= gnbVar.o()) {
            i = gnbVar.a(this.W1);
            j = m1c.T(gnbVar.m(i, fnbVar, 0L).j);
        }
        return gnbVar.i(fnbVar, this.C1, i, m1c.I(j));
    }

    public final void Y0(final int i, final int i2) {
        rna rnaVar = this.n2;
        if (i == rnaVar.a && i2 == rnaVar.b) {
            return;
        }
        this.n2 = new rna(i, i2);
        this.A1.e(24, new kr6() { // from class: kq4
            @Override // defpackage.kr6
            public final void invoke(Object obj) {
                ((sn8) obj).F(i, i2);
            }
        });
        d1(2, new rna(i, i2), 14);
    }

    public final void Z0() {
        t1();
        fn8 fn8Var = this.B2;
        if (fn8Var.e != 1) {
            return;
        }
        fn8 fn8VarF = fn8Var.f(null);
        fn8 fn8VarV0 = V0(fn8VarF, fn8VarF.a.p() ? 4 : 2);
        this.X1++;
        this.z1.g.a(29).b();
        r1(fn8VarV0, 1, false, 5, -9223372036854775807L, -1, false);
    }

    public final void a1() {
        String str;
        boolean zC;
        Context context;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.11.1] [");
        sb.append(m1c.a);
        sb.append("] [");
        HashSet hashSet = qe7.a;
        synchronized (qe7.class) {
            str = qe7.b;
        }
        sb.append(str);
        sb.append("]");
        sme.j("ExoPlayerImpl", sb.toString());
        t1();
        this.M1.B();
        this.N1.c(false);
        this.O1.a(false);
        qp2 qp2Var = this.S1;
        if (qp2Var != null && Build.VERSION.SDK_INT >= 34 && (context = (Context) ((WeakReference) qp2Var.b).get()) != null) {
            context.unregisterDeviceIdChangeListener((kv0) qp2Var.c);
        }
        i9 i9Var = this.R1;
        ((tcb) i9Var.g).a.removeCallbacksAndMessages(null);
        ((sq4) i9Var.b).b1((o4b) i9Var.c);
        ar4 ar4Var = this.z1;
        if (ar4Var.X1 || !ar4Var.Y.getThread().isAlive()) {
            zC = true;
        } else {
            ar4Var.X1 = true;
            f43 f43Var = new f43(ar4Var.C1);
            ar4Var.g.d(7, f43Var).b();
            zC = f43Var.c(ar4Var.H1);
        }
        if (!zC) {
            this.A1.e(10, new cp4(4));
        }
        this.A1.d();
        this.Z.a.removeCallbacksAndMessages(null);
        xo3 xo3Var = this.I1;
        oo3 oo3Var = this.G1;
        CopyOnWriteArrayList<fo0> copyOnWriteArrayList = xo3Var.c.a;
        for (fo0 fo0Var : copyOnWriteArrayList) {
            if (fo0Var.b == oo3Var) {
                fo0Var.c = true;
                copyOnWriteArrayList.remove(fo0Var);
            }
        }
        fn8 fn8VarA = this.B2;
        if (fn8VarA.p) {
            fn8VarA = fn8VarA.a();
            this.B2 = fn8VarA;
        }
        fn8 fn8VarV0 = V0(fn8VarA, 1);
        this.B2 = fn8VarV0;
        fn8 fn8VarC = fn8VarV0.c(fn8VarV0.b);
        this.B2 = fn8VarC;
        fn8VarC.q = fn8VarC.s;
        this.B2.r = 0L;
        oo3 oo3Var2 = this.G1;
        tcb tcbVar = oo3Var2.X;
        tcbVar.getClass();
        tcbVar.f(new b2(oo3Var2, 24));
        c1();
        Surface surface = this.h2;
        if (surface != null) {
            surface.release();
            this.h2 = null;
        }
        this.r2 = ph3.c;
        this.v2 = true;
        if (this.B2.a.p()) {
            return;
        }
        fn8 fn8Var = this.B2;
        boolean z = fn8Var.a.b(fn8Var.b.a) != -1;
        Locale locale = Locale.US;
        fn8 fn8Var2 = this.B2;
        q4f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", fn8Var2.b.a, fn8Var2.a.getClass().getName(), Integer.valueOf(this.B2.a.o())), z);
    }

    public final void b1(sn8 sn8Var) {
        t1();
        sn8Var.getClass();
        nr6 nr6Var = this.A1;
        if (nr6Var.i) {
            q4f.q(Thread.currentThread() == nr6Var.a);
        }
        CopyOnWriteArraySet<mr6> copyOnWriteArraySet = nr6Var.d;
        for (mr6 mr6Var : copyOnWriteArraySet) {
            if (mr6Var.a.equals(sn8Var)) {
                lr6 lr6Var = nr6Var.c;
                mr6Var.d = true;
                if (lr6Var != null && mr6Var.c) {
                    mr6Var.c = false;
                    lr6Var.f(mr6Var.a, mr6Var.b.d());
                }
                copyOnWriteArraySet.remove(mr6Var);
            }
        }
    }

    public final void c1() {
        nxa nxaVar = this.j2;
        oq4 oq4Var = this.K1;
        if (nxaVar != null) {
            no8 no8VarC0 = C0(this.L1);
            q4f.q(!no8VarC0.f);
            no8VarC0.c = ModuleDescriptor.MODULE_VERSION;
            q4f.q(!no8VarC0.f);
            no8VarC0.d = null;
            no8VarC0.b();
            this.j2.a.remove(oq4Var);
            this.j2 = null;
        }
        TextureView textureView = this.l2;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != oq4Var) {
                sme.m("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.l2.setSurfaceTextureListener(null);
            }
            this.l2 = null;
        }
        SurfaceHolder surfaceHolder = this.i2;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(oq4Var);
            this.i2 = null;
        }
    }

    public final void d1(int i, Object obj, int i2) {
        for (jp0 jp0Var : this.g) {
            if (i == -1 || jp0Var.b == i) {
                no8 no8VarC0 = C0(jp0Var);
                q4f.q(!no8VarC0.f);
                no8VarC0.c = i2;
                q4f.q(!no8VarC0.f);
                no8VarC0.d = obj;
                no8VarC0.b();
            }
        }
        for (jp0 jp0Var2 : this.X) {
            if (jp0Var2 != null && (i == -1 || jp0Var2.b == i)) {
                no8 no8VarC1 = C0(jp0Var2);
                q4f.q(!no8VarC1.f);
                no8VarC1.c = i2;
                q4f.q(!no8VarC1.f);
                no8VarC1.d = obj;
                no8VarC1.b();
            }
        }
    }

    public final void e1(hc0 hc0Var, boolean z) {
        t1();
        if (this.v2) {
            return;
        }
        boolean zEquals = Objects.equals(this.o2, hc0Var);
        nr6 nr6Var = this.A1;
        if (!zEquals) {
            this.o2 = hc0Var;
            d1(1, hc0Var, 3);
            nr6Var.c(20, new ie3(hc0Var, 19));
        }
        this.z1.g.c(31, z ? 1 : 0, this.o2, 0).b();
        nr6Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009c  */
    public final void f1(List list) {
        t1();
        N0(this.B2);
        J0();
        this.X1++;
        ArrayList arrayList = this.D1;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            sf7 sf7Var = new sf7((hp0) list.get(i), this.E1);
            arrayList2.add(sf7Var);
            arrayList.add(i, new qq4(sf7Var.b, sf7Var.a));
        }
        ila ilaVar = this.d2;
        int size = arrayList2.size();
        ilaVar.getClass();
        this.d2 = new ila(new Random(ilaVar.a.nextLong())).a(size);
        vo8 vo8Var = new vo8(arrayList, this.d2);
        boolean zP = vo8Var.p();
        int i2 = vo8Var.d;
        if (!zP && -1 >= i2) {
            throw new IllegalSeekPositionException();
        }
        int iA = vo8Var.a(this.W1);
        fn8 fn8VarW0 = W0(this.B2, vo8Var, X0(vo8Var, iA, -9223372036854775807L));
        int i3 = fn8VarW0.e;
        if (i3 == 1) {
            i3 = 1;
        } else if (vo8Var.p()) {
            i3 = 4;
        } else if (iA != -1) {
            if (iA >= i2) {
                i3 = 4;
            } else {
                i3 = 2;
            }
        }
        fn8 fn8VarV0 = V0(fn8VarW0, i3);
        this.z1.g.d(17, new wq4(arrayList2, this.d2, iA, m1c.I(-9223372036854775807L))).b();
        r1(fn8VarV0, 0, (this.B2.b.a.equals(fn8VarV0.b.a) || this.B2.a.p()) ? false : true, 4, K0(fn8VarV0), -1, false);
    }

    public final void g1(SurfaceHolder surfaceHolder) {
        this.k2 = false;
        this.i2 = surfaceHolder;
        surfaceHolder.addCallback(this.K1);
        Surface surface = this.i2.getSurface();
        if (surface == null || !surface.isValid()) {
            Y0(0, 0);
        } else {
            Rect surfaceFrame = this.i2.getSurfaceFrame();
            Y0(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void h1(boolean z) {
        t1();
        q1(1, z);
    }

    public final void i1(int i) {
        t1();
        if (this.V1 != i) {
            this.V1 = i;
            this.z1.g.b(11, i, 0).b();
            ko3 ko3Var = new ko3(i, 1);
            nr6 nr6Var = this.A1;
            nr6Var.c(8, ko3Var);
            p1();
            nr6Var.b();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final boolean isScrubbingModeEnabled() {
        t1();
        return this.a2;
    }

    public final void j1(tqb tqbVar) {
        tqb tqbVarA;
        t1();
        ot3 ot3Var = this.Y;
        ot3Var.getClass();
        tqb tqbVarT0 = T0();
        if (this.a2) {
            this.b2 = tqbVar.x;
            as5 as5Var = this.c2.a;
            sqb sqbVarA = tqbVar.a();
            qxb qxbVarL = as5Var.iterator();
            while (qxbVarL.hasNext()) {
                sqbVarA.i(((Integer) qxbVarL.next()).intValue(), true);
            }
            tqbVarA = sqbVarA.a();
        } else {
            tqbVarA = tqbVar;
        }
        if (!tqbVarA.equals(ot3Var.e)) {
            ot3Var.l(tqbVarA);
        }
        if (tqbVarT0.equals(tqbVar)) {
            return;
        }
        this.A1.e(19, new ie3(tqbVar, 18));
    }

    public final void k1(Object obj) {
        Object obj2 = this.g2;
        boolean zC = true;
        boolean z = (obj2 == null || obj2 == obj) ? false : true;
        long j = z ? this.P1 : -9223372036854775807L;
        ar4 ar4Var = this.z1;
        if (!ar4Var.X1 && ar4Var.Y.getThread().isAlive()) {
            f43 f43Var = new f43(ar4Var.C1);
            ar4Var.g.d(30, new Pair(obj, f43Var)).b();
            if (j != -9223372036854775807L) {
                zC = f43Var.c(j);
            }
        }
        if (z) {
            Object obj3 = this.g2;
            Surface surface = this.h2;
            if (obj3 == surface) {
                surface.release();
                this.h2 = null;
            }
        }
        this.g2 = obj;
        if (zC) {
            return;
        }
        o1(new ExoPlaybackException(2, new ExoTimeoutException(3), 1003));
    }

    public final void l1(TextureView textureView) {
        t1();
        if (textureView == null) {
            B0();
            return;
        }
        c1();
        this.l2 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            sme.m("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.K1);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            k1(null);
            Y0(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            k1(surface);
            this.h2 = surface;
            Y0(textureView.getWidth(), textureView.getHeight());
        }
    }

    public final void m1(float f) {
        t1();
        final float f2 = m1c.f(f, 0.0f, 1.0f);
        if (this.p2 == f2) {
            return;
        }
        this.p2 = f2;
        this.z1.g.d(32, Float.valueOf(f2)).b();
        this.A1.e(22, new kr6() { // from class: iq4
            @Override // defpackage.kr6
            public final void invoke(Object obj) {
                ((sn8) obj).j(f2);
            }
        });
    }

    public final void n1() {
        t1();
        o1(null);
        u05 u05Var = tr5.b;
        f99 f99Var = f99.e;
        long j = this.B2.s;
        this.r2 = new ph3(f99Var);
    }

    public final void o1(ExoPlaybackException exoPlaybackException) {
        fn8 fn8Var = this.B2;
        fn8 fn8VarC = fn8Var.c(fn8Var.b);
        fn8VarC.q = fn8VarC.s;
        fn8VarC.r = 0L;
        fn8 fn8VarV0 = V0(fn8VarC, 1);
        if (exoPlaybackException != null) {
            fn8VarV0 = fn8VarV0.f(exoPlaybackException);
        }
        this.X1++;
        this.z1.g.a(6).b();
        r1(fn8VarV0, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void p1() {
        int iK;
        int iE;
        qn8 qn8Var = this.e2;
        String str = m1c.a;
        sq4 sq4Var = this.f;
        boolean zU0 = sq4Var.U0();
        boolean zN = sq4Var.N();
        gnb gnbVarL0 = sq4Var.L0();
        boolean z = false;
        if (gnbVarL0.p()) {
            iK = -1;
        } else {
            int iH0 = sq4Var.H0();
            sq4Var.t1();
            int i = sq4Var.V1;
            if (i == 1) {
                i = 0;
            }
            sq4Var.t1();
            iK = gnbVarL0.k(iH0, i, sq4Var.W1);
        }
        boolean z2 = iK != -1;
        gnb gnbVarL1 = sq4Var.L0();
        if (gnbVarL1.p()) {
            iE = -1;
        } else {
            int iH1 = sq4Var.H0();
            sq4Var.t1();
            int i2 = sq4Var.V1;
            if (i2 == 1) {
                i2 = 0;
            }
            sq4Var.t1();
            iE = gnbVarL1.e(iH1, i2, sq4Var.W1);
        }
        boolean z3 = iE != -1;
        boolean zM = sq4Var.M();
        boolean zL = sq4Var.L();
        boolean zP = sq4Var.L0().p();
        pn8 pn8Var = new pn8();
        SparseBooleanArray sparseBooleanArray = this.c.a.a;
        for (int i3 = 0; i3 < sparseBooleanArray.size(); i3++) {
            q4f.j(i3, sparseBooleanArray.size());
            pn8Var.a.a(sparseBooleanArray.keyAt(i3));
        }
        boolean z4 = !zU0;
        pn8Var.a(4, z4);
        pn8Var.a(5, zN && !zU0);
        pn8Var.a(6, z2 && !zU0);
        pn8Var.a(7, !zP && (z2 || !zM || zN) && !zU0);
        pn8Var.a(8, z3 && !zU0);
        pn8Var.a(9, !zP && (z3 || (zM && zL)) && !zU0);
        pn8Var.a(10, z4);
        pn8Var.a(11, zN && !zU0);
        if (zN && !zU0) {
            z = true;
        }
        pn8Var.a(12, z);
        qn8 qn8VarB = pn8Var.b();
        this.e2 = qn8VarB;
        if (qn8VarB.equals(qn8Var)) {
            return;
        }
        this.A1.c(13, new jq4(this));
    }

    public final void q1(int i, boolean z) {
        int i2;
        if (this.a2) {
            i2 = 4;
        } else {
            i2 = (this.B2.n != 1 || z) ? 0 : 1;
        }
        fn8 fn8VarA = this.B2;
        if (fn8VarA.l == z && fn8VarA.n == i2 && fn8VarA.m == i) {
            return;
        }
        this.X1++;
        if (fn8VarA.p) {
            fn8VarA = fn8VarA.a();
        }
        fn8 fn8VarE = fn8VarA.e(i, i2, z);
        this.z1.g.b(1, z ? 1 : 0, i | (i2 << 4)).b();
        r1(fn8VarE, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void r1(final fn8 fn8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        Pair pair;
        int i4;
        pe7 pe7Var;
        final int i5;
        int i6;
        int i7;
        Object obj;
        pe7 pe7Var2;
        Object obj2;
        long jS0;
        long jS1;
        Object obj3;
        pe7 pe7Var3;
        Object obj4;
        fn8 fn8Var2 = this.B2;
        this.B2 = fn8Var;
        if (!fn8Var.a.p()) {
            q4f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", fn8Var.b.a, fn8Var.a.getClass().getName(), Integer.valueOf(fn8Var.a.o())), fn8Var.a.b(fn8Var.b.a) != -1);
        }
        boolean zEquals = fn8Var2.a.equals(fn8Var.a);
        fnb fnbVar = (fnb) this.a;
        enb enbVar = this.C1;
        gnb gnbVar = fn8Var2.a;
        ef7 ef7Var = fn8Var2.b;
        gnb gnbVar2 = fn8Var.a;
        ef7 ef7Var2 = fn8Var.b;
        int i8 = 2;
        if (gnbVar2.p() && gnbVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (gnbVar2.p() != gnbVar.p()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else if (!gnbVar.m(gnbVar.g(ef7Var.a, enbVar).c, fnbVar, 0L).a.equals(gnbVar2.m(gnbVar2.g(ef7Var2.a, enbVar).c, fnbVar, 0L).a)) {
            if (z && i2 == 0) {
                i4 = 1;
            } else if (z && i2 == 1) {
                i4 = 2;
            } else {
                if (zEquals) {
                    zq9.o();
                    return;
                }
                i4 = 3;
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(i4));
        } else if (z && i2 == 0 && ef7Var.d < ef7Var2.d) {
            pair = new Pair(Boolean.TRUE, 0);
        } else {
            pair = (z && i2 == 1 && z2) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        int iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            pe7Var = fn8Var.a.p() ? null : fn8Var.a.m(fn8Var.a.g(fn8Var.b.a, this.C1).c, (fnb) this.a, 0L).b;
            this.A2 = se7.C;
        } else {
            pe7Var = null;
        }
        if (zBooleanValue || !fn8Var2.j.equals(fn8Var.j)) {
            bl3 bl3VarA = this.A2.a();
            List list = fn8Var.j;
            for (int i9 = 0; i9 < list.size(); i9++) {
                ni7 ni7Var = (ni7) list.get(i9);
                int i10 = 0;
                while (true) {
                    li7[] li7VarArr = ni7Var.a;
                    if (i10 < li7VarArr.length) {
                        li7VarArr[i10].b(bl3VarA);
                        i10++;
                    }
                }
            }
            this.A2 = new se7(bl3VarA);
        }
        se7 se7VarA0 = A0();
        boolean zEquals2 = se7VarA0.equals(this.f2);
        this.f2 = se7VarA0;
        boolean z3 = fn8Var2.l != fn8Var.l;
        boolean z4 = fn8Var2.e != fn8Var.e;
        if (z4 || z3) {
            s1();
        }
        boolean z5 = fn8Var2.g != fn8Var.g;
        if (!zEquals) {
            this.A1.c(0, new pp3(fn8Var, i, 1));
        }
        if (z) {
            enb enbVar2 = new enb();
            if (fn8Var2.a.p()) {
                i6 = i3;
                i7 = i6;
                obj = null;
                pe7Var2 = null;
                obj2 = null;
            } else {
                Object obj5 = fn8Var2.b.a;
                fn8Var2.a.g(obj5, enbVar2);
                int i11 = enbVar2.c;
                int iB = fn8Var2.a.b(obj5);
                obj = fn8Var2.a.m(i11, (fnb) this.a, 0L).a;
                pe7Var2 = ((fnb) this.a).b;
                obj2 = obj5;
                i6 = i11;
                i7 = iB;
            }
            ef7 ef7Var3 = fn8Var2.b;
            if (i2 == 0) {
                boolean zC = ef7Var3.c();
                ef7 ef7Var4 = fn8Var2.b;
                if (zC) {
                    jS0 = enbVar2.a(ef7Var4.b, ef7Var4.c);
                    jS1 = S0(fn8Var2);
                } else {
                    jS0 = ef7Var4.e != -1 ? S0(this.B2) : enbVar2.e + enbVar2.d;
                    jS1 = jS0;
                }
            } else if (ef7Var3.c()) {
                jS0 = fn8Var2.s;
                jS1 = S0(fn8Var2);
            } else {
                jS0 = enbVar2.e + fn8Var2.s;
                jS1 = jS0;
            }
            long jT = m1c.T(jS0);
            long jT2 = m1c.T(jS1);
            ef7 ef7Var5 = fn8Var2.b;
            tn8 tn8Var = new tn8(obj, i6, pe7Var2, obj2, i7, jT, jT2, ef7Var5.b, ef7Var5.c);
            fnb fnbVar2 = (fnb) this.a;
            int iH0 = H0();
            int iI0 = I0();
            if (this.B2.a.p()) {
                obj3 = null;
                pe7Var3 = null;
                obj4 = null;
            } else {
                fn8 fn8Var3 = this.B2;
                Object obj6 = fn8Var3.b.a;
                fn8Var3.a.g(obj6, this.C1);
                iI0 = this.B2.a.b(obj6);
                Object obj7 = this.B2.a.m(iH0, fnbVar2, 0L).a;
                pe7Var3 = fnbVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            }
            int i12 = iI0;
            long jT3 = m1c.T(j);
            long jT4 = this.B2.b.c() ? m1c.T(S0(this.B2)) : jT3;
            ef7 ef7Var6 = this.B2.b;
            this.A1.c(11, new lq4(i2, tn8Var, new tn8(obj3, iH0, pe7Var3, obj4, i12, jT3, jT4, ef7Var6.b, ef7Var6.c)));
        } else {
            z3 = z3;
            zEquals2 = zEquals2;
            zBooleanValue = zBooleanValue;
        }
        if (zBooleanValue) {
            this.A1.c(1, new pp3(pe7Var, iIntValue, i8));
        }
        if (fn8Var2.f != fn8Var.f) {
            final int i13 = 9;
            this.A1.c(10, new kr6() { // from class: hq4
                @Override // defpackage.kr6
                public final void invoke(Object obj8) {
                    int i14 = i13;
                    fn8 fn8Var4 = fn8Var;
                    sn8 sn8Var = (sn8) obj8;
                    switch (i14) {
                        case 0:
                            sn8Var.E(fn8Var4.f);
                            break;
                        case 1:
                            sn8Var.r((zqb) fn8Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = fn8Var4.g;
                            sn8Var.getClass();
                            sn8Var.g(fn8Var4.g);
                            break;
                        case 3:
                            sn8Var.z(fn8Var4.e, fn8Var4.l);
                            break;
                        case 4:
                            sn8Var.m(fn8Var4.e);
                            break;
                        case 5:
                            sn8Var.i(fn8Var4.m, fn8Var4.l);
                            break;
                        case 6:
                            sn8Var.b(fn8Var4.n);
                            break;
                        case 7:
                            sn8Var.H(fn8Var4.m());
                            break;
                        case 8:
                            sn8Var.A(fn8Var4.o);
                            break;
                        default:
                            sn8Var.C(fn8Var4.f);
                            break;
                    }
                }
            });
            if (fn8Var.f != null) {
                final int i14 = 0;
                this.A1.c(10, new kr6() { // from class: hq4
                    @Override // defpackage.kr6
                    public final void invoke(Object obj8) {
                        int i15 = i14;
                        fn8 fn8Var4 = fn8Var;
                        sn8 sn8Var = (sn8) obj8;
                        switch (i15) {
                            case 0:
                                sn8Var.E(fn8Var4.f);
                                break;
                            case 1:
                                sn8Var.r((zqb) fn8Var4.i.e);
                                break;
                            case 2:
                                boolean z6 = fn8Var4.g;
                                sn8Var.getClass();
                                sn8Var.g(fn8Var4.g);
                                break;
                            case 3:
                                sn8Var.z(fn8Var4.e, fn8Var4.l);
                                break;
                            case 4:
                                sn8Var.m(fn8Var4.e);
                                break;
                            case 5:
                                sn8Var.i(fn8Var4.m, fn8Var4.l);
                                break;
                            case 6:
                                sn8Var.b(fn8Var4.n);
                                break;
                            case 7:
                                sn8Var.H(fn8Var4.m());
                                break;
                            case 8:
                                sn8Var.A(fn8Var4.o);
                                break;
                            default:
                                sn8Var.C(fn8Var4.f);
                                break;
                        }
                    }
                });
            }
        }
        uqb uqbVar = fn8Var2.i;
        uqb uqbVar2 = fn8Var.i;
        if (uqbVar != uqbVar2) {
            ot3 ot3Var = this.Y;
            Object obj8 = uqbVar2.f;
            ot3Var.getClass();
            final int i15 = 1;
            this.A1.c(2, new kr6() { // from class: hq4
                @Override // defpackage.kr6
                public final void invoke(Object obj9) {
                    int i16 = i15;
                    fn8 fn8Var4 = fn8Var;
                    sn8 sn8Var = (sn8) obj9;
                    switch (i16) {
                        case 0:
                            sn8Var.E(fn8Var4.f);
                            break;
                        case 1:
                            sn8Var.r((zqb) fn8Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = fn8Var4.g;
                            sn8Var.getClass();
                            sn8Var.g(fn8Var4.g);
                            break;
                        case 3:
                            sn8Var.z(fn8Var4.e, fn8Var4.l);
                            break;
                        case 4:
                            sn8Var.m(fn8Var4.e);
                            break;
                        case 5:
                            sn8Var.i(fn8Var4.m, fn8Var4.l);
                            break;
                        case 6:
                            sn8Var.b(fn8Var4.n);
                            break;
                        case 7:
                            sn8Var.H(fn8Var4.m());
                            break;
                        case 8:
                            sn8Var.A(fn8Var4.o);
                            break;
                        default:
                            sn8Var.C(fn8Var4.f);
                            break;
                    }
                }
            });
        }
        if (!zEquals2) {
            this.A1.c(14, new ie3(this.f2, 17));
        }
        if (z5) {
            nr6 nr6Var = this.A1;
            final int i16 = 2;
            kr6 kr6Var = new kr6() { // from class: hq4
                @Override // defpackage.kr6
                public final void invoke(Object obj9) {
                    int i17 = i16;
                    fn8 fn8Var4 = fn8Var;
                    sn8 sn8Var = (sn8) obj9;
                    switch (i17) {
                        case 0:
                            sn8Var.E(fn8Var4.f);
                            break;
                        case 1:
                            sn8Var.r((zqb) fn8Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = fn8Var4.g;
                            sn8Var.getClass();
                            sn8Var.g(fn8Var4.g);
                            break;
                        case 3:
                            sn8Var.z(fn8Var4.e, fn8Var4.l);
                            break;
                        case 4:
                            sn8Var.m(fn8Var4.e);
                            break;
                        case 5:
                            sn8Var.i(fn8Var4.m, fn8Var4.l);
                            break;
                        case 6:
                            sn8Var.b(fn8Var4.n);
                            break;
                        case 7:
                            sn8Var.H(fn8Var4.m());
                            break;
                        case 8:
                            sn8Var.A(fn8Var4.o);
                            break;
                        default:
                            sn8Var.C(fn8Var4.f);
                            break;
                    }
                }
            };
            i5 = 3;
            nr6Var.c(3, kr6Var);
        } else {
            i5 = 3;
        }
        if (z4 || z3) {
            this.A1.c(-1, new kr6() { // from class: hq4
                @Override // defpackage.kr6
                public final void invoke(Object obj9) {
                    int i17 = i5;
                    fn8 fn8Var4 = fn8Var;
                    sn8 sn8Var = (sn8) obj9;
                    switch (i17) {
                        case 0:
                            sn8Var.E(fn8Var4.f);
                            break;
                        case 1:
                            sn8Var.r((zqb) fn8Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = fn8Var4.g;
                            sn8Var.getClass();
                            sn8Var.g(fn8Var4.g);
                            break;
                        case 3:
                            sn8Var.z(fn8Var4.e, fn8Var4.l);
                            break;
                        case 4:
                            sn8Var.m(fn8Var4.e);
                            break;
                        case 5:
                            sn8Var.i(fn8Var4.m, fn8Var4.l);
                            break;
                        case 6:
                            sn8Var.b(fn8Var4.n);
                            break;
                        case 7:
                            sn8Var.H(fn8Var4.m());
                            break;
                        case 8:
                            sn8Var.A(fn8Var4.o);
                            break;
                        default:
                            sn8Var.C(fn8Var4.f);
                            break;
                    }
                }
            });
        }
        if (z4) {
            final int i17 = 4;
            this.A1.c(4, new kr6() { // from class: hq4
                @Override // defpackage.kr6
                public final void invoke(Object obj9) {
                    int i18 = i17;
                    fn8 fn8Var4 = fn8Var;
                    sn8 sn8Var = (sn8) obj9;
                    switch (i18) {
                        case 0:
                            sn8Var.E(fn8Var4.f);
                            break;
                        case 1:
                            sn8Var.r((zqb) fn8Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = fn8Var4.g;
                            sn8Var.getClass();
                            sn8Var.g(fn8Var4.g);
                            break;
                        case 3:
                            sn8Var.z(fn8Var4.e, fn8Var4.l);
                            break;
                        case 4:
                            sn8Var.m(fn8Var4.e);
                            break;
                        case 5:
                            sn8Var.i(fn8Var4.m, fn8Var4.l);
                            break;
                        case 6:
                            sn8Var.b(fn8Var4.n);
                            break;
                        case 7:
                            sn8Var.H(fn8Var4.m());
                            break;
                        case 8:
                            sn8Var.A(fn8Var4.o);
                            break;
                        default:
                            sn8Var.C(fn8Var4.f);
                            break;
                    }
                }
            });
        }
        if (z3 || fn8Var2.m != fn8Var.m) {
            final int i18 = 5;
            this.A1.c(5, new kr6() { // from class: hq4
                @Override // defpackage.kr6
                public final void invoke(Object obj9) {
                    int i19 = i18;
                    fn8 fn8Var4 = fn8Var;
                    sn8 sn8Var = (sn8) obj9;
                    switch (i19) {
                        case 0:
                            sn8Var.E(fn8Var4.f);
                            break;
                        case 1:
                            sn8Var.r((zqb) fn8Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = fn8Var4.g;
                            sn8Var.getClass();
                            sn8Var.g(fn8Var4.g);
                            break;
                        case 3:
                            sn8Var.z(fn8Var4.e, fn8Var4.l);
                            break;
                        case 4:
                            sn8Var.m(fn8Var4.e);
                            break;
                        case 5:
                            sn8Var.i(fn8Var4.m, fn8Var4.l);
                            break;
                        case 6:
                            sn8Var.b(fn8Var4.n);
                            break;
                        case 7:
                            sn8Var.H(fn8Var4.m());
                            break;
                        case 8:
                            sn8Var.A(fn8Var4.o);
                            break;
                        default:
                            sn8Var.C(fn8Var4.f);
                            break;
                    }
                }
            });
        }
        if (fn8Var2.n != fn8Var.n) {
            final int i19 = 6;
            this.A1.c(6, new kr6() { // from class: hq4
                @Override // defpackage.kr6
                public final void invoke(Object obj9) {
                    int i110 = i19;
                    fn8 fn8Var4 = fn8Var;
                    sn8 sn8Var = (sn8) obj9;
                    switch (i110) {
                        case 0:
                            sn8Var.E(fn8Var4.f);
                            break;
                        case 1:
                            sn8Var.r((zqb) fn8Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = fn8Var4.g;
                            sn8Var.getClass();
                            sn8Var.g(fn8Var4.g);
                            break;
                        case 3:
                            sn8Var.z(fn8Var4.e, fn8Var4.l);
                            break;
                        case 4:
                            sn8Var.m(fn8Var4.e);
                            break;
                        case 5:
                            sn8Var.i(fn8Var4.m, fn8Var4.l);
                            break;
                        case 6:
                            sn8Var.b(fn8Var4.n);
                            break;
                        case 7:
                            sn8Var.H(fn8Var4.m());
                            break;
                        case 8:
                            sn8Var.A(fn8Var4.o);
                            break;
                        default:
                            sn8Var.C(fn8Var4.f);
                            break;
                    }
                }
            });
        }
        if (fn8Var2.m() != fn8Var.m()) {
            final int i20 = 7;
            this.A1.c(7, new kr6() { // from class: hq4
                @Override // defpackage.kr6
                public final void invoke(Object obj9) {
                    int i110 = i20;
                    fn8 fn8Var4 = fn8Var;
                    sn8 sn8Var = (sn8) obj9;
                    switch (i110) {
                        case 0:
                            sn8Var.E(fn8Var4.f);
                            break;
                        case 1:
                            sn8Var.r((zqb) fn8Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = fn8Var4.g;
                            sn8Var.getClass();
                            sn8Var.g(fn8Var4.g);
                            break;
                        case 3:
                            sn8Var.z(fn8Var4.e, fn8Var4.l);
                            break;
                        case 4:
                            sn8Var.m(fn8Var4.e);
                            break;
                        case 5:
                            sn8Var.i(fn8Var4.m, fn8Var4.l);
                            break;
                        case 6:
                            sn8Var.b(fn8Var4.n);
                            break;
                        case 7:
                            sn8Var.H(fn8Var4.m());
                            break;
                        case 8:
                            sn8Var.A(fn8Var4.o);
                            break;
                        default:
                            sn8Var.C(fn8Var4.f);
                            break;
                    }
                }
            });
        }
        if (!fn8Var2.o.equals(fn8Var.o)) {
            final int i21 = 8;
            this.A1.c(12, new kr6() { // from class: hq4
                @Override // defpackage.kr6
                public final void invoke(Object obj9) {
                    int i110 = i21;
                    fn8 fn8Var4 = fn8Var;
                    sn8 sn8Var = (sn8) obj9;
                    switch (i110) {
                        case 0:
                            sn8Var.E(fn8Var4.f);
                            break;
                        case 1:
                            sn8Var.r((zqb) fn8Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = fn8Var4.g;
                            sn8Var.getClass();
                            sn8Var.g(fn8Var4.g);
                            break;
                        case 3:
                            sn8Var.z(fn8Var4.e, fn8Var4.l);
                            break;
                        case 4:
                            sn8Var.m(fn8Var4.e);
                            break;
                        case 5:
                            sn8Var.i(fn8Var4.m, fn8Var4.l);
                            break;
                        case 6:
                            sn8Var.b(fn8Var4.n);
                            break;
                        case 7:
                            sn8Var.H(fn8Var4.m());
                            break;
                        case 8:
                            sn8Var.A(fn8Var4.o);
                            break;
                        default:
                            sn8Var.C(fn8Var4.f);
                            break;
                    }
                }
            });
        }
        p1();
        this.A1.b();
        if (fn8Var2.p != fn8Var.p) {
            Iterator it = this.B1.iterator();
            while (it.hasNext()) {
                ((oq4) it.next()).a.s1();
            }
        }
    }

    public final void s1() {
        int iQ0 = Q0();
        vs5 vs5Var = this.O1;
        j33 j33Var = this.N1;
        boolean z = false;
        if (iQ0 != 1) {
            if (iQ0 == 2 || iQ0 == 3) {
                t1();
                boolean z2 = this.B2.p;
                if (P0() && !z2) {
                    z = true;
                }
                j33Var.c(z);
                vs5Var.a(P0());
                return;
            }
            if (iQ0 != 4) {
                zq9.o();
                return;
            }
        }
        j33Var.c(false);
        vs5Var.a(false);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setImageOutput(ImageOutput imageOutput) {
        t1();
        d1(4, imageOutput, 15);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setScrubbingModeEnabled(boolean z) {
        tqb tqbVarA;
        t1();
        if (z == this.a2) {
            return;
        }
        this.a2 = z;
        i2a i2aVar = this.c2;
        if (!i2aVar.a.isEmpty()) {
            ot3 ot3Var = this.Y;
            ot3Var.getClass();
            jt3 jt3Var = ot3Var.e;
            if (z) {
                this.b2 = jt3Var.x;
                as5 as5Var = i2aVar.a;
                sqb sqbVarA = jt3Var.a();
                qxb qxbVarL = as5Var.iterator();
                while (qxbVarL.hasNext()) {
                    sqbVarA.i(((Integer) qxbVarL.next()).intValue(), true);
                }
                tqbVarA = sqbVarA.a();
            } else {
                jt3Var.getClass();
                it3 it3Var = new it3(jt3Var);
                it3Var.j(this.b2);
                jt3 jt3Var2 = new jt3(it3Var);
                this.b2 = null;
                tqbVarA = jt3Var2;
            }
            if (!tqbVarA.equals(jt3Var)) {
                ot3Var.l(tqbVarA);
            }
        }
        this.z1.g.d(36, Boolean.valueOf(z)).b();
        fn8 fn8Var = this.B2;
        q1(fn8Var.m, fn8Var.l);
    }

    public final void t1() {
        this.d.b();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.H1;
        if (threadCurrentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = m1c.a;
            Locale locale = Locale.US;
            String strJ = qz3.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.s2) {
                in3.j(strJ);
            } else {
                sme.n("ExoPlayerImpl", strJ, this.t2 ? null : new IllegalStateException());
                this.t2 = true;
            }
        }
    }
}
