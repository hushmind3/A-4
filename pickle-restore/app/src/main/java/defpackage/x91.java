package defpackage;

import android.os.SystemClock;
import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.n;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class x91 {
    public Map A;
    public kotlinx.coroutines.Job B;
    public kotlinx.coroutines.Job C;
    public kotlinx.coroutines.Job D;
    public final kotlinx.coroutines.CoroutineScope a;
    public final jmb b;
    public final s3b c;
    public final ld1 d;
    public final pe5 e;
    public final m8b f;
    public final fa1 g;
    public final tj1 h;
    public final v7 i;
    public final fz8 j;
    public final sg1 k;
    public final ab1 l;
    public final zcb m;
    public final rd1 n;
    public final m91 o;
    public final u2b p;
    public final Object q;
    public boolean r;
    public xee s;
    public lg1 t;
    public fd1 u;
    public rnb v;
    public kotlinx.coroutines.Job w;
    public final yy2 x;
    public v9c y;
    public yj1 z;

    public x91(kotlinx.coroutines.CoroutineScope ye3Var, jmb jmbVar, s3b s3bVar, ld1 ld1Var, pe5 pe5Var, m8b m8bVar, fa1 fa1Var, tj1 tj1Var, v7 v7Var, fz8 fz8Var, sg1 sg1Var, ab1 ab1Var, zcb zcbVar, rd1 rd1Var, m91 m91Var, u2b u2bVar, e43 e43Var) {
        ye3Var.getClass();
        jmbVar.getClass();
        s3bVar.getClass();
        fa1Var.getClass();
        tj1Var.getClass();
        fz8Var.getClass();
        sg1Var.getClass();
        ab1Var.getClass();
        zcbVar.getClass();
        e43Var.getClass();
        this.a = ye3Var;
        this.b = jmbVar;
        this.c = s3bVar;
        this.d = ld1Var;
        this.e = pe5Var;
        this.f = m8bVar;
        this.g = fa1Var;
        this.h = tj1Var;
        this.i = v7Var;
        this.j = fz8Var;
        this.k = sg1Var;
        this.l = ab1Var;
        this.m = zcbVar;
        this.n = rd1Var;
        this.o = m91Var;
        this.p = u2bVar;
        this.q = new Object();
        this.r = true;
        this.s = rc1.h;
        this.t = new jg1(ld1Var.a);
        this.x = n.b();
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        this.C = qce.f(ye3Var, null, null, new v91(this, lc3Var, 0), 3);
        this.D = qce.f(ye3Var, null, null, new v91(this, lc3Var, 1), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(mc3 mc3Var) {
        w91 w91Var;
        if (mc3Var instanceof w91) {
            w91Var = (w91) mc3Var;
            int i = w91Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                w91Var.c = i - Integer.MIN_VALUE;
            } else {
                w91Var = new w91(this, mc3Var);
            }
        } else {
            w91Var = new w91(this, mc3Var);
        }
        Object obj = w91Var.a;
        af3 af3Var = af3.a;
        int i2 = w91Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            Log.d("CXCP", this + "#awaitClosed");
            synchronized (this.q) {
                if (this.s.equals(rc1.c)) {
                    Log.d("CXCP", this + "#awaitClosed: Controller is already closed.");
                    return Boolean.TRUE;
                }
                if (!this.s.equals(rc1.d)) {
                    Log.w("CXCP", this + "#awaitClosed: Controller isn't closing!");
                    return Boolean.FALSE;
                }
                yy2 yy2Var = this.x;
                w91Var.c = 1;
                if (yy2Var.w(w91Var) == af3Var) {
                    return af3Var;
                }
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return Boolean.TRUE;
    }

    public final void b(yj1 yj1Var, v9c v9cVar) {
        kotlinx.coroutines.Job wzaVarF = qce.f(this.a, null, null, new m6(yj1Var, v9cVar, null, 17), 3);
        if (this.s.equals(rc1.d)) {
            wzaVarF.invokeOnCompletion(new t91(this, 0));
        }
    }

    public final boolean c() {
        return this.s.equals(rc1.d) || this.s.equals(rc1.c);
    }

    public final void d(lg1 lg1Var) {
        Log.d("CXCP", this + " (" + ((Object) yd1.b(this.d.a)) + ") camera status changed: " + lg1Var);
        synchronized (this.q) {
            try {
                if (c()) {
                    return;
                }
                if ((lg1Var instanceof hg1) || (lg1Var instanceof jg1)) {
                    this.t = lg1Var;
                } else if (lg1Var instanceof ig1) {
                    this.m.getClass();
                    this.v = new rnb(SystemClock.elapsedRealtimeNanos());
                }
                g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        if (c()) {
            Log.i("CXCP", "Ignoring start(): " + this + " is already closed");
            return;
        }
        xee xeeVar = this.s;
        rc1 rc1Var = rc1.g;
        if (xeeVar.equals(rc1Var)) {
            Log.w("CXCP", "Ignoring start(): " + this + " is already started");
            return;
        }
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        this.u = null;
        ld1 ld1Var = this.d;
        String str = ld1Var.a;
        List listO0 = zs2.o0(pia.d(pia.h(new yd1(str)), new yd1(str)));
        t91 t91Var = new t91(this, 1);
        fz8 fz8Var = this.j;
        fz8Var.getClass();
        str.getClass();
        kotlinx.coroutines.CoroutineScope ye3Var = fz8Var.d;
        pe5 pe5Var = this.e;
        v9c v9cVar = new v9c(str, pe5Var, ye3Var);
        if (((r11) fz8Var.e.e).m(new mc9(v9cVar, listO0, pe5Var, t91Var)) instanceof oo1) {
            Log.e("CXCP", "Camera open request failed for " + ((Object) yd1.b(str)) + '!');
            pe5Var.a(new te5(12, false));
            v9cVar = null;
        }
        if (v9cVar == null) {
            Log.e("CXCP", "Failed to start " + this + ": Open request submission failed");
            return;
        }
        if (this.y != null) {
            in3.j("Check failed.");
            return;
        }
        if (this.z != null) {
            in3.j("Check failed.");
            return;
        }
        this.y = v9cVar;
        yj1 yj1Var = new yj1(pe5Var, this.h, this.i, this.k, this.m, ld1Var.n, null, this.p, this.c, this.b, this.a);
        this.z = yj1Var;
        Map map = this.A;
        if (map != null) {
            yj1Var.d(map);
        }
        this.s = rc1Var;
        Log.d("CXCP", "Started " + this);
        kotlinx.coroutines.Job wzaVar = this.B;
        if (wzaVar != null) {
            wzaVar.cancel(null);
        }
        this.B = qce.f(this.a, null, null, new v91(this, lc3Var, 2), 3);
    }

    public final void f() {
        if (c()) {
            Log.w("CXCP", "Ignoring stop(): " + this + " is already closed");
            return;
        }
        xee xeeVar = this.s;
        rc1 rc1Var = rc1.i;
        if (xeeVar.equals(rc1Var) || this.s.equals(rc1.h)) {
            Log.w("CXCP", "Ignoring stop(): " + this + " already stopping or stopped");
            return;
        }
        v9c v9cVar = this.y;
        yj1 yj1Var = this.z;
        this.y = null;
        this.z = null;
        this.s = rc1Var;
        Log.d("CXCP", "Stopping " + this);
        b(yj1Var, v9cVar);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
    
        if (r3.a != 8) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x91.g():void");
    }

    public final String toString() {
        return "Camera2CameraController(" + this.n + ')';
    }
}
