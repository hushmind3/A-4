package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class oo3 implements sn8, kf7, ya4 {
    public tcb X;
    public boolean Y;
    public final pcb a;
    public final enb b;
    public final fnb c;
    public final qq9 d;
    public final SparseArray e;
    public nr6 f;
    public un8 g;

    public oo3(pcb pcbVar) {
        pcbVar.getClass();
        this.a = pcbVar;
        String str = m1c.a;
        Looper looperMyLooper = Looper.myLooper();
        this.f = new nr6(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper);
        enb enbVar = new enb();
        this.b = enbVar;
        this.c = new fnb();
        qq9 qq9Var = new qq9();
        qq9Var.a = enbVar;
        u05 u05Var = tr5.b;
        qq9Var.b = f99.e;
        qq9Var.c = k99.g;
        this.d = qq9Var;
        this.e = new SparseArray();
    }

    @Override // defpackage.sn8
    public final void A(gn8 gn8Var) {
        N(I(), 12, new io3(20));
    }

    @Override // defpackage.sn8
    public final void B(qn8 qn8Var) {
        N(I(), 13, new lo3(12));
    }

    @Override // defpackage.sn8
    public final void C(PlaybackException playbackException) {
        ef7 ef7Var;
        N((!(playbackException instanceof ExoPlaybackException) || (ef7Var = ((ExoPlaybackException) playbackException).X) == null) ? I() : J(ef7Var), 10, new io3(3));
    }

    @Override // defpackage.sn8
    public final void D(pe7 pe7Var, int i) {
        N(I(), 1, new d21(26));
    }

    @Override // defpackage.sn8
    public final void E(PlaybackException playbackException) {
        ef7 ef7Var;
        mi miVarI = (!(playbackException instanceof ExoPlaybackException) || (ef7Var = ((ExoPlaybackException) playbackException).X) == null) ? I() : J(ef7Var);
        N(miVarI, 10, new ie3(miVarI, playbackException, 13));
    }

    @Override // defpackage.sn8
    public final void F(int i, int i2) {
        N(M(), 24, new io3(12));
    }

    @Override // defpackage.kf7
    public final void G(int i, ef7 ef7Var, ry6 ry6Var, re7 re7Var, int i2) {
        N(L(i, ef7Var), 1000, new io3(13));
    }

    @Override // defpackage.sn8
    public final void H(boolean z) {
        N(I(), 7, new io3(0));
    }

    public final mi I() {
        return J((ef7) this.d.d);
    }

    public final mi J(ef7 ef7Var) {
        this.g.getClass();
        gnb gnbVar = ef7Var == null ? null : (gnb) ((k99) this.d.c).get(ef7Var);
        if (ef7Var != null && gnbVar != null) {
            return K(gnbVar, gnbVar.g(ef7Var.a, this.b).c, ef7Var);
        }
        int iH0 = ((sq4) this.g).H0();
        gnb gnbVarL0 = ((sq4) this.g).L0();
        if (iH0 >= gnbVarL0.o()) {
            gnbVarL0 = gnb.a;
        }
        return K(gnbVarL0, iH0, null);
    }

    public final mi K(gnb gnbVar, int i, ef7 ef7Var) {
        ef7 ef7Var2 = gnbVar.p() ? null : ef7Var;
        this.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = gnbVar.equals(((sq4) this.g).L0()) && i == ((sq4) this.g).H0();
        long jT = 0;
        if (ef7Var2 == null || !ef7Var2.c()) {
            if (z) {
                sq4 sq4Var = (sq4) this.g;
                sq4Var.t1();
                jT = sq4Var.E0(sq4Var.B2);
            } else if (!gnbVar.p()) {
                jT = m1c.T(gnbVar.m(i, this.c, 0L).j);
            }
        } else if (z && ((sq4) this.g).F0() == ef7Var2.b && ((sq4) this.g).G0() == ef7Var2.c) {
            jT = ((sq4) this.g).J0();
        }
        long j = jT;
        ef7 ef7Var3 = (ef7) this.d.d;
        gnb gnbVarL0 = ((sq4) this.g).L0();
        int iH0 = ((sq4) this.g).H0();
        long jJ0 = ((sq4) this.g).J0();
        sq4 sq4Var2 = (sq4) this.g;
        sq4Var2.t1();
        return new mi(jElapsedRealtime, gnbVar, i, ef7Var2, j, gnbVarL0, iH0, ef7Var3, jJ0, m1c.T(sq4Var2.B2.r));
    }

    public final mi L(int i, ef7 ef7Var) {
        this.g.getClass();
        if (ef7Var != null) {
            return ((gnb) ((k99) this.d.c).get(ef7Var)) != null ? J(ef7Var) : K(gnb.a, i, ef7Var);
        }
        gnb gnbVarL0 = ((sq4) this.g).L0();
        if (i >= gnbVarL0.o()) {
            gnbVarL0 = gnb.a;
        }
        return K(gnbVarL0, i, null);
    }

    public final mi M() {
        return J((ef7) this.d.f);
    }

    public final void N(mi miVar, int i, kr6 kr6Var) {
        this.e.put(i, miVar);
        this.f.e(i, kr6Var);
    }

    public final void O(sq4 sq4Var, Looper looper) {
        q4f.q(this.g == null || ((tr5) this.d.b).isEmpty());
        sq4Var.getClass();
        this.g = sq4Var;
        this.X = this.a.a(looper, null);
        nr6 nr6Var = this.f;
        l00 l00Var = new l00(3, this, sq4Var);
        pcb pcbVar = this.a;
        q4f.q(pcbVar != null);
        this.f = new nr6(nr6Var.d, looper, looper.getThread(), pcbVar, l00Var, nr6Var.i);
    }

    @Override // defpackage.sn8
    public final void a(l6c l6cVar) {
        mi miVarM = M();
        N(miVarM, 25, new no3(miVarM, l6cVar));
    }

    @Override // defpackage.sn8
    public final void b(int i) {
        N(I(), 6, new io3(2));
    }

    @Override // defpackage.kf7
    public final void d(int i, ef7 ef7Var, re7 re7Var) {
        mi miVarL = L(i, ef7Var);
        N(miVarL, 1004, new l00(4, miVarL, re7Var));
    }

    @Override // defpackage.sn8
    public final void e(hc0 hc0Var) {
        N(M(), 20, new lo3(5));
    }

    @Override // defpackage.sn8
    public final void f(tqb tqbVar) {
        N(I(), 19, new io3(11));
    }

    @Override // defpackage.sn8
    public final void g(boolean z) {
        N(I(), 3, new lo3(10));
    }

    @Override // defpackage.sn8
    public final void h(ni7 ni7Var) {
        N(I(), 28, new d21(29));
    }

    @Override // defpackage.sn8
    public final void i(int i, boolean z) {
        N(I(), 5, new io3(5));
    }

    @Override // defpackage.sn8
    public final void j(float f) {
        N(M(), 22, new d21(27));
    }

    @Override // defpackage.kf7
    public final void k(int i, ef7 ef7Var, ry6 ry6Var, re7 re7Var) {
        N(L(i, ef7Var), 1002, new io3(22));
    }

    @Override // defpackage.sn8
    public final void l(int i) {
        N(M(), 21, new io3(26));
    }

    @Override // defpackage.sn8
    public final void m(int i) {
        N(I(), 4, new io3(8));
    }

    @Override // defpackage.kf7
    public final void n(int i, ef7 ef7Var, ry6 ry6Var, re7 re7Var) {
        N(L(i, ef7Var), 1001, new io3(24));
    }

    @Override // defpackage.sn8
    public final void o(boolean z) {
        N(I(), 9, new io3(4));
    }

    @Override // defpackage.kf7
    public final void p(int i, ef7 ef7Var, ry6 ry6Var, re7 re7Var, IOException iOException, boolean z) {
        mi miVarL = L(i, ef7Var);
        N(miVarL, 1003, new io3(miVarL, ry6Var, re7Var, iOException, z));
    }

    @Override // defpackage.sn8
    public final void q(ph3 ph3Var) {
        N(I(), 27, new lo3(8));
    }

    @Override // defpackage.sn8
    public final void r(zqb zqbVar) {
        N(I(), 2, new lo3(1));
    }

    @Override // defpackage.sn8
    public final void s(int i, tn8 tn8Var, tn8 tn8Var2) {
        if (i == 1) {
            this.Y = false;
        }
        un8 un8Var = this.g;
        un8Var.getClass();
        qq9 qq9Var = this.d;
        qq9Var.d = qq9.y(un8Var, (tr5) qq9Var.b, (ef7) qq9Var.e, (enb) qq9Var.a);
        mi miVarI = I();
        N(miVarI, 11, new ko3(miVarI, i, tn8Var, tn8Var2));
    }

    @Override // defpackage.sn8
    public final void t(se7 se7Var) {
        N(I(), 14, new lo3(9));
    }

    @Override // defpackage.sn8
    public final void u(gnb gnbVar, int i) {
        un8 un8Var = this.g;
        un8Var.getClass();
        qq9 qq9Var = this.d;
        qq9Var.d = qq9.y(un8Var, (tr5) qq9Var.b, (ef7) qq9Var.e, (enb) qq9Var.a);
        qq9Var.j0(((sq4) un8Var).L0());
        N(I(), 0, new d21(25));
    }

    @Override // defpackage.sn8
    public final void v(int i) {
        N(I(), 8, new io3(9));
    }

    @Override // defpackage.sn8
    public final void x(boolean z) {
        N(M(), 23, new lo3(3));
    }

    @Override // defpackage.sn8
    public final void y(List list) {
        mi miVarI = I();
        N(miVarI, 27, new jo3(miVarI, list));
    }

    @Override // defpackage.sn8
    public final void z(int i, boolean z) {
        N(I(), -1, new d21(28));
    }

    @Override // defpackage.sn8
    public final void w() {
    }

    @Override // defpackage.sn8
    public final void c(rn8 rn8Var) {
    }
}
