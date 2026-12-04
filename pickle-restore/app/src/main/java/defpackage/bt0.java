package defpackage;

import android.os.Looper;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class bt0 extends f8c {
    public ExecutorService a;
    public vs0 b;
    public m5f c;
    public v7 d;
    public tu5 e;
    public wy0 f;
    public at0 g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public gq7 n;
    public gq7 o;
    public gq7 p;
    public gq7 q;
    public gq7 r;
    public gq7 s;

    public static void c(gq7 gq7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            gq7Var.j(obj);
        } else {
            gq7Var.k(obj);
        }
    }

    public final int a() {
        m5f m5fVar = this.c;
        if (m5fVar != null) {
            return cad.g(m5fVar, this.d);
        }
        return 0;
    }

    public final void b(boolean z) {
        gq7 gq7Var = this.r;
        if (gq7Var == null) {
            gq7Var = new gq7();
            this.r = gq7Var;
        }
        c(gq7Var, Boolean.valueOf(z));
    }
}
