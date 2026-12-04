package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class no8 {
    public final mo8 a;
    public final ar4 b;
    public int c;
    public Object d;
    public final Looper e;
    public boolean f;

    public no8(ar4 ar4Var, mo8 mo8Var, gnb gnbVar, int i, Looper looper) {
        this.b = ar4Var;
        this.a = mo8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        q4f.q(!this.f);
        this.f = true;
        ar4 ar4Var = this.b;
        if (!ar4Var.X1 && ar4Var.Y.getThread().isAlive()) {
            ar4Var.g.d(14, this).b();
        } else {
            sme.m("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
