package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class gq7 extends xr6 {
    @Override // defpackage.xr6
    public void j(Object obj) {
        xr6.a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }

    public final void k(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == xr6.k;
            this.f = obj;
        }
        if (z) {
            e30 e30VarF = e30.f();
            i6 i6Var = this.j;
            ts3 ts3Var = e30VarF.a;
            if (ts3Var.b == null) {
                synchronized (ts3Var.a) {
                    try {
                        if (ts3Var.b == null) {
                            ts3Var.b = Handler.createAsync(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ts3Var.b.post(i6Var);
        }
    }
}
