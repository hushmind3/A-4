package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class nr6 {
    public final Thread a;
    public final tcb b;
    public final lr6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public nr6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, pcb pcbVar, lr6 lr6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = lr6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper == null || pcbVar == null || lr6Var == null) {
            this.b = null;
        } else {
            this.b = pcbVar.a(looper, new si3(this, 1));
        }
        this.i = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            try {
                if (this.h) {
                    return;
                }
                this.d.add(new mr6(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        if (this.i) {
            q4f.q(Thread.currentThread() == this.a);
        }
        ArrayDeque arrayDeque = this.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.c != null) {
            tcb tcbVar = this.b;
            tcbVar.getClass();
            Handler handler = tcbVar.a;
            if (!handler.hasMessages(1)) {
                scb scbVarA = tcbVar.a(1);
                Message message = scbVarA.a;
                message.getClass();
                handler.sendMessageAtFrontOfQueue(message);
                scbVarA.a();
            }
        }
        ArrayDeque arrayDeque2 = this.e;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void c(int i, kr6 kr6Var) {
        if (this.i) {
            q4f.q(Thread.currentThread() == this.a);
        }
        this.f.add(new ms0(i, new CopyOnWriteArraySet(this.d), kr6Var, 5));
    }

    public final void d() {
        if (this.i) {
            q4f.q(Thread.currentThread() == this.a);
        }
        synchronized (this.g) {
            this.h = true;
        }
        for (mr6 mr6Var : this.d) {
            lr6 lr6Var = this.c;
            mr6Var.d = true;
            if (lr6Var != null && mr6Var.c) {
                mr6Var.c = false;
                lr6Var.f(mr6Var.a, mr6Var.b.d());
            }
        }
        this.d.clear();
    }

    public final void e(int i, kr6 kr6Var) {
        c(i, kr6Var);
        b();
    }

    public nr6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public nr6(Looper looper) {
        this(looper.getThread());
    }
}
