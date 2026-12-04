package defpackage;

import androidx.media3.common.b;
import androidx.media3.exoplayer.ExoPlaybackException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jp0 implements mo8 {
    public boolean B1;
    public boolean C1;
    public ef7 E1;
    public ot3 G1;
    public int X;
    public sr9 Y;
    public b[] Z;
    public final int b;
    public ab9 d;
    public int e;
    public lo8 f;
    public pcb g;
    public long y1;
    public long z1;
    public final Object a = new Object();
    public final bp3 c = new bp3(29, false);
    public long A1 = Long.MIN_VALUE;
    public gnb D1 = gnb.a;
    public long F1 = -9223372036854775807L;

    public jp0(int i) {
        this.b = i;
    }

    public static int a(int i, int i2, int i3, int i4) {
        return i | i2 | i3 | 128 | i4;
    }

    public static boolean k(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    public final void A(b[] bVarArr, sr9 sr9Var, long j, long j2, ef7 ef7Var) {
        q4f.q(!this.B1);
        this.Y = sr9Var;
        this.E1 = ef7Var;
        G();
        if (this.A1 == Long.MIN_VALUE) {
            this.A1 = j;
        }
        this.Z = bVarArr;
        this.y1 = j2;
        v(bVarArr, j, j2, ef7Var);
    }

    public final void B(long j, boolean z, boolean z2) {
        this.B1 = false;
        this.z1 = j;
        this.A1 = j;
        if (!z2) {
            sr9 sr9Var = this.Y;
            sr9Var.getClass();
            z2 = sr9Var.l(j - this.y1) != 0;
        }
        q(j, z, z2);
    }

    public abstract int D(b bVar);

    public int E() {
        return 0;
    }

    public boolean F(long j) {
        return false;
    }

    public final void G() {
        ef7 ef7Var;
        if (this.D1.p() || (ef7Var = this.E1) == null) {
            this.F1 = -9223372036854775807L;
            return;
        }
        int iB = this.D1.b(ef7Var.a);
        if (iB == -1) {
            this.F1 = -9223372036854775807L;
            return;
        }
        this.F1 = this.D1.f(iB, new enb(), false).d;
        int i = ef7Var.b;
        if (i != -1) {
            this.F1 = kc.c.a(i).e[ef7Var.c];
            return;
        }
        int i2 = ef7Var.e;
        if (i2 != -1) {
            kc.c.a(i2).getClass();
            this.F1 = 0L;
        }
    }

    public final ExoPlaybackException b(Throwable th, b bVar, boolean z, int i) {
        int iD;
        if (bVar == null || this.C1) {
            iD = 4;
        } else {
            this.C1 = true;
            try {
                iD = D(bVar) & 7;
                this.C1 = false;
            } catch (ExoPlaybackException unused) {
                this.C1 = false;
                iD = 4;
            } catch (Throwable th2) {
                this.C1 = false;
                throw th2;
            }
        }
        return new ExoPlaybackException(1, th, i, h(), this.e, bVar, bVar == null ? 4 : iD, this.E1, z);
    }

    public long e(long j, long j2) {
        if (this.X == 1) {
            return (m() || j()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public md7 f() {
        return null;
    }

    public abstract String h();

    public final boolean i() {
        return this.A1 == Long.MIN_VALUE;
    }

    public abstract boolean j();

    public abstract boolean m();

    public final int y(bp3 bp3Var, ao3 ao3Var, int i) {
        boolean z = (i & 1) != 0;
        sr9 sr9Var = this.Y;
        sr9Var.getClass();
        int iR = sr9Var.r(bp3Var, ao3Var, i);
        if (iR == -4) {
            if (ao3Var.g(4)) {
                if (!z) {
                    this.A1 = Long.MIN_VALUE;
                }
                return this.B1 ? -4 : -3;
            }
            long j = ao3Var.g + this.y1;
            ao3Var.g = j;
            if (!z) {
                this.A1 = Math.max(this.A1, j);
                return iR;
            }
        } else if (iR == -5) {
            b bVar = (b) bp3Var.c;
            bVar.getClass();
            long j2 = bVar.u;
            if (j2 != Long.MAX_VALUE) {
                u35 u35VarA = bVar.a();
                u35VarA.t = j2 + this.y1;
                bp3Var.c = new b(u35VarA);
            }
        }
        return iR;
    }

    public abstract void z(long j, long j2);

    public void c() {
    }

    public void n() {
    }

    public void r() {
    }

    public void s() {
    }

    public void t() {
    }

    public void u() {
    }

    public void x() {
    }

    public void C(float f, float f2) {
    }

    @Override // defpackage.mo8
    public void d(int i, Object obj) {
    }

    public void o(boolean z, boolean z2) {
    }

    public void q(long j, boolean z, boolean z2) {
    }

    public void v(b[] bVarArr, long j, long j2, ef7 ef7Var) {
    }
}
