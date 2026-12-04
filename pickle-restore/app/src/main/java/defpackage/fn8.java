package defpackage;

import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class fn8 {
    public static final ef7 u = new ef7(new Object());
    public final gnb a;
    public final ef7 b;
    public final long c;
    public final long d;
    public final int e;
    public final ExoPlaybackException f;
    public final boolean g;
    public final jqb h;
    public final uqb i;
    public final List j;
    public final ef7 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final gn8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public fn8(gnb gnbVar, ef7 ef7Var, long j, long j2, int i, ExoPlaybackException exoPlaybackException, boolean z, jqb jqbVar, uqb uqbVar, List list, ef7 ef7Var2, boolean z2, int i2, int i3, gn8 gn8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = gnbVar;
        this.b = ef7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = exoPlaybackException;
        this.g = z;
        this.h = jqbVar;
        this.i = uqbVar;
        this.j = list;
        this.k = ef7Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = gn8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static fn8 k(uqb uqbVar) {
        dnb dnbVar = gnb.a;
        jqb jqbVar = jqb.d;
        u05 u05Var = tr5.b;
        f99 f99Var = f99.e;
        gn8 gn8Var = gn8.d;
        ef7 ef7Var = u;
        return new fn8(dnbVar, ef7Var, -9223372036854775807L, 0L, 1, null, false, jqbVar, uqbVar, f99Var, ef7Var, false, 1, 0, gn8Var, 0L, 0L, 0L, 0L, false);
    }

    public final fn8 a() {
        return new fn8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final fn8 b(boolean z) {
        return new fn8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final fn8 c(ef7 ef7Var) {
        return new fn8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, ef7Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final fn8 d(ef7 ef7Var, long j, long j2, long j3, long j4, jqb jqbVar, uqb uqbVar, List list) {
        return new fn8(this.a, ef7Var, j2, j3, this.e, this.f, this.g, jqbVar, uqbVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final fn8 e(int i, int i2, boolean z) {
        return new fn8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final fn8 f(ExoPlaybackException exoPlaybackException) {
        return new fn8(this.a, this.b, this.c, this.d, this.e, exoPlaybackException, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final fn8 g(gn8 gn8Var) {
        return new fn8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, gn8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final fn8 h(int i) {
        return new fn8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final fn8 i(boolean z) {
        return new fn8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final fn8 j(gnb gnbVar) {
        return new fn8(gnbVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final long l() {
        long j;
        long j2;
        if (!m()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return m1c.I(m1c.T(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public final boolean m() {
        return this.e == 3 && this.l && this.n == 0;
    }
}
