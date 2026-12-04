package defpackage;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class my7 {
    public static my7 f;
    public boolean a;
    public int b;
    public Object c;
    public Object d;
    public Object e;

    public static synchronized my7 a(Context context) {
        my7 my7Var;
        my7Var = f;
        if (my7Var == null) {
            my7Var = new my7();
            Executor executorE = xn0.e();
            my7Var.c = executorE;
            my7Var.d = new CopyOnWriteArrayList();
            my7Var.e = new Object();
            my7Var.b = 0;
            executorE.execute(new u77(10, my7Var, context));
            f = my7Var;
        }
        return my7Var;
    }

    public int b() {
        int i;
        synchronized (this.e) {
            i = this.b;
        }
        return i;
    }

    public void c(int i) {
        CopyOnWriteArrayList<ly7> copyOnWriteArrayList = (CopyOnWriteArrayList) this.d;
        for (ly7 ly7Var : copyOnWriteArrayList) {
            if (ly7Var.a.get() == null) {
                copyOnWriteArrayList.remove(ly7Var);
            }
        }
        synchronized (this.e) {
            try {
                if (this.a && this.b == i) {
                    return;
                }
                this.a = true;
                this.b = i;
                for (ly7 ly7Var2 : (CopyOnWriteArrayList) this.d) {
                    ly7Var2.b.execute(new ct3(ly7Var2, 26));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
