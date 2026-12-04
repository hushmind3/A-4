package defpackage;

import android.hardware.camera2.CaptureResult;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class hr6 implements qb9, ke5 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    @Override // defpackage.ke5
    public final void a() {
        Iterator it = this.a.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ge9) it.next()).d();
        }
    }

    @Override // defpackage.ke5
    public final void b() {
        Iterator it = this.a.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ge9) it.next()).d();
        }
    }

    @Override // defpackage.ke5
    public final void d() {
        Iterator it = this.a.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ge9) it.next()).d();
        }
    }

    public final void e(long j, wm wmVar) {
        Integer num;
        Iterator it = this.a.iterator();
        it.getClass();
        while (it.hasNext()) {
            ge9 ge9Var = (ge9) it.next();
            ge9Var.getClass();
            wmVar.getClass();
            if (!ge9Var.d.Q() && !ge9Var.d.isCancelled()) {
                synchronized (ge9Var) {
                    lc9 lc9Var = ge9Var.g;
                    if (lc9Var != null && j >= lc9Var.a) {
                        CaptureResult.Key key = CaptureResult.SENSOR_TIMESTAMP;
                        key.getClass();
                        Long l = (Long) wmVar.a.get(key);
                        long frameNumber = wmVar.a.getFrameNumber();
                        if (l != null && ge9Var.f == null) {
                            ge9Var.f = l;
                        }
                        Long l2 = ge9Var.f;
                        if (ge9Var.c == null || l2 == null || l == null || l.longValue() - l2.longValue() <= ge9Var.c.longValue()) {
                            if (ge9Var.e == null) {
                                ge9Var.e = new e65(frameNumber);
                            }
                            e65 e65Var = ge9Var.e;
                            if (e65Var != null && (num = ge9Var.b) != null && frameNumber - e65Var.a > num.intValue()) {
                                ge9Var.d.S(new fe9(1, wmVar));
                            } else if (((Boolean) ge9Var.a.invoke(wmVar)).booleanValue()) {
                                ge9Var.d.S(new fe9(0, wmVar));
                            }
                        } else {
                            ge9Var.d.S(new fe9(2, wmVar));
                        }
                    }
                }
            }
            this.a.remove(ge9Var);
        }
    }

    @Override // defpackage.qb9
    public final void h(kc9 kc9Var) {
        kc9Var.getClass();
        Iterator it = this.a.iterator();
        it.getClass();
        while (it.hasNext()) {
            ge9 ge9Var = (ge9) it.next();
            long jC0 = kc9Var.c0();
            synchronized (ge9Var) {
                if (ge9Var.g == null) {
                    ge9Var.g = new lc9(jC0);
                }
            }
        }
    }

    @Override // defpackage.qb9
    public final void t(kc9 kc9Var, long j, vm vmVar) {
        e(kc9Var.c0(), vmVar.b);
    }

    @Override // defpackage.qb9
    public final void z(kc9 kc9Var, long j, wm wmVar) {
        kc9Var.getClass();
        e(kc9Var.c0(), wmVar);
    }
}
