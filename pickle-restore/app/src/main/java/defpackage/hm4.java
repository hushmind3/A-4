package defpackage;

import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.a;
import com.bumptech.glide.load.engine.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class hm4 implements ft4 {
    public dd9 A1;
    public int B1;
    public boolean C1;
    public GlideException D1;
    public boolean E1;
    public jm4 F1;
    public a G1;
    public volatile boolean H1;
    public final fc5 X;
    public im4 Z;
    public final vl4 c;
    public final up8 d;
    public final vl4 e;
    public final fc5 f;
    public final fc5 g;
    public boolean y1;
    public boolean z1;
    public final gm4 a = new gm4(new ArrayList(2));
    public final r9 b = new r9();
    public final AtomicInteger Y = new AtomicInteger();

    public hm4(fc5 fc5Var, fc5 fc5Var2, fc5 fc5Var3, fc5 fc5Var4, vl4 vl4Var, vl4 vl4Var2, qp2 qp2Var) {
        this.f = fc5Var;
        this.g = fc5Var2;
        this.X = fc5Var4;
        this.e = vl4Var;
        this.c = vl4Var2;
        this.d = qp2Var;
    }

    public final synchronized void a(cna cnaVar, Executor executor) {
        try {
            this.b.a();
            this.a.a.add(new fm4(cnaVar, executor));
            int i = 1;
            if (this.C1) {
                c(1);
                executor.execute(new b(this, cnaVar, i));
            } else if (this.E1) {
                c(1);
                executor.execute(new b(this, cnaVar, 0));
            } else {
                n4f.b("Cannot add callbacks to a cancelled EngineJob", !this.H1);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b() {
        jm4 jm4Var;
        synchronized (this) {
            try {
                this.b.a();
                n4f.b("Not yet complete!", e());
                int iDecrementAndGet = this.Y.decrementAndGet();
                n4f.b("Can't decrement below 0", iDecrementAndGet >= 0);
                if (iDecrementAndGet == 0) {
                    jm4Var = this.F1;
                    f();
                } else {
                    jm4Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (jm4Var != null) {
            jm4Var.d();
        }
    }

    public final synchronized void c(int i) {
        jm4 jm4Var;
        n4f.b("Not yet complete!", e());
        if (this.Y.getAndAdd(i) == 0 && (jm4Var = this.F1) != null) {
            jm4Var.b();
        }
    }

    @Override // defpackage.ft4
    public final r9 d() {
        return this.b;
    }

    public final boolean e() {
        return this.E1 || this.C1 || this.H1;
    }

    public final synchronized void f() {
        boolean zC;
        if (this.Z == null) {
            throw new IllegalArgumentException();
        }
        this.a.a.clear();
        this.Z = null;
        this.F1 = null;
        this.A1 = null;
        this.E1 = false;
        this.H1 = false;
        this.C1 = false;
        a aVar = this.G1;
        od0 od0Var = aVar.g;
        synchronized (od0Var) {
            od0Var.a = true;
            zC = od0Var.c();
        }
        if (zC) {
            aVar.k();
        }
        this.G1 = null;
        this.D1 = null;
        this.B1 = 0;
        this.d.c(this);
    }

    public final synchronized void g(cna cnaVar) {
        try {
            this.b.a();
            this.a.a.remove(new fm4(cnaVar, xee.b));
            if (this.a.a.isEmpty()) {
                if (!e()) {
                    this.H1 = true;
                    a aVar = this.G1;
                    aVar.O1 = true;
                    ql3 ql3Var = aVar.M1;
                    if (ql3Var != null) {
                        ql3Var.cancel();
                    }
                    vl4 vl4Var = this.e;
                    im4 im4Var = this.Z;
                    synchronized (vl4Var) {
                        wnc wncVar = vl4Var.a;
                        wncVar.getClass();
                        HashMap map = (HashMap) wncVar.b;
                        if (this == map.get(im4Var)) {
                            map.remove(im4Var);
                        }
                    }
                }
                if (this.C1 || this.E1) {
                    if (this.Y.get() == 0) {
                        f();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
