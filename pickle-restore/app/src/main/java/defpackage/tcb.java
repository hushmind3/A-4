package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class tcb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public tcb(Handler handler) {
        this.a = handler;
    }

    public static scb e() {
        scb scbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                scbVar = arrayList.isEmpty() ? new scb() : (scb) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return scbVar;
    }

    public final scb a(int i) {
        scb scbVarE = e();
        scbVarE.a = this.a.obtainMessage(i);
        return scbVarE;
    }

    public final scb b(int i, int i2, int i3) {
        scb scbVarE = e();
        scbVarE.a = this.a.obtainMessage(i, i2, i3);
        return scbVarE;
    }

    public final scb c(int i, int i2, Object obj, int i3) {
        scb scbVarE = e();
        scbVarE.a = this.a.obtainMessage(i, i2, i3, obj);
        return scbVarE;
    }

    public final scb d(int i, Object obj) {
        scb scbVarE = e();
        scbVarE.a = this.a.obtainMessage(i, obj);
        return scbVarE;
    }

    public final void f(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void g(int i) {
        q4f.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }

    public final void i(int i, int i2) {
        this.a.sendEmptyMessageDelayed(i, i2);
    }
}
