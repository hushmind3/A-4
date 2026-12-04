package defpackage;

import androidx.concurrent.futures.a;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g4 implements gr6 {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(g4.class.getName());
    public static final i6f f;
    public static final Object g;
    public volatile Object a;
    public volatile c4 b;
    public volatile f4 c;

    static {
        i6f e4Var;
        try {
            e4Var = new d4(AtomicReferenceFieldUpdater.newUpdater(f4.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f4.class, f4.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g4.class, f4.class, "c"), AtomicReferenceFieldUpdater.newUpdater(g4.class, c4.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g4.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            e4Var = new e4();
        }
        f = e4Var;
        if (th != null) {
            e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        g = new Object();
    }

    public static void e(g4 g4Var) {
        f4 f4Var;
        c4 c4Var;
        c4 c4Var2;
        c4 c4Var3;
        do {
            f4Var = g4Var.c;
        } while (!f.f(g4Var, f4Var, f4.c));
        while (true) {
            c4Var = null;
            if (f4Var == null) {
                break;
            }
            Thread thread = f4Var.a;
            if (thread != null) {
                f4Var.a = null;
                LockSupport.unpark(thread);
            }
            f4Var = f4Var.b;
        }
        g4Var.d();
        do {
            c4Var2 = g4Var.b;
        } while (!f.d(g4Var, c4Var2, c4.d));
        while (true) {
            c4Var3 = c4Var;
            c4Var = c4Var2;
            if (c4Var == null) {
                break;
            }
            c4Var2 = c4Var.c;
            c4Var.c = c4Var3;
        }
        while (c4Var3 != null) {
            c4 c4Var4 = c4Var3.c;
            f(c4Var3.a, c4Var3.b);
            c4Var3 = c4Var4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object g(Object obj) throws ExecutionException {
        if (obj instanceof b4) {
            Throwable th = ((b4) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof a) {
            throw new ExecutionException(((a) obj).a);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    public static Object h(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // defpackage.gr6
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        c4 c4Var = this.b;
        c4 c4Var2 = c4.d;
        if (c4Var != c4Var2) {
            c4 c4Var3 = new c4(runnable, executor);
            do {
                c4Var3.c = c4Var;
                if (f.d(this, c4Var, c4Var3)) {
                    return;
                } else {
                    c4Var = this.b;
                }
            } while (c4Var != c4Var2);
        }
        f(runnable, executor);
    }

    public final void c(StringBuilder sb) {
        try {
            Object objH = h(this);
            sb.append("SUCCESS, result=[");
            sb.append(objH == this ? "this future" : String.valueOf(objH));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        b4 b4Var;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                b4Var = new b4(new CancellationException("Future.cancel() was called."), z);
            } else {
                b4Var = z ? b4.c : b4.d;
            }
            if (f.e(this, obj, b4Var)) {
                e(this);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        f4 f4Var = f4.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return g(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            f4 f4Var2 = this.c;
            if (f4Var2 != f4Var) {
                f4 f4Var3 = new f4();
                while (true) {
                    i6f i6fVar = f;
                    i6fVar.g(f4Var3, f4Var2);
                    if (i6fVar.f(this, f4Var2, f4Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                j(f4Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return g(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        j(f4Var3);
                        break;
                    }
                    f4Var2 = this.c;
                    if (f4Var2 == f4Var) {
                    }
                }
            }
            return g(this.a);
        }
        while (nanos > 0) {
            Object obj3 = this.a;
            if (obj3 != null) {
                return g(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbP = by8.p(j, "Waited ", " ");
        sbP.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbP.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z) {
                strConcat = xf6.g(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(by8.m(string3, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof b4;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    public final void j(f4 f4Var) {
        f4Var.a = null;
        while (true) {
            f4 f4Var2 = this.c;
            if (f4Var2 == f4.c) {
                return;
            }
            f4 f4Var3 = null;
            while (f4Var2 != null) {
                f4 f4Var4 = f4Var2.b;
                if (f4Var2.a != null) {
                    f4Var3 = f4Var2;
                } else if (f4Var3 != null) {
                    f4Var3.b = f4Var4;
                    if (f4Var3.a == null) {
                    }
                } else if (!f.f(this, f4Var2, f4Var4)) {
                }
                f4Var2 = f4Var4;
            }
            return;
        }
    }

    public boolean k(Object obj) {
        if (obj == null) {
            obj = g;
        }
        if (!f.e(this, null, obj)) {
            return false;
        }
        e(this);
        return true;
    }

    public boolean l(Throwable th) {
        th.getClass();
        if (!f.e(this, null, new a(th))) {
            return false;
        }
        e(this);
        return true;
    }

    public final String toString() {
        String strI;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof b4) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            c(sb);
        } else {
            try {
                strI = i();
            } catch (RuntimeException e2) {
                strI = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strI != null && !strI.isEmpty()) {
                je3.A(sb, "PENDING, info=[", strI, "]");
            } else if (isDone()) {
                c(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void d() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        f4 f4Var = f4.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return g(obj2);
            }
            f4 f4Var2 = this.c;
            if (f4Var2 != f4Var) {
                f4 f4Var3 = new f4();
                do {
                    i6f i6fVar = f;
                    i6fVar.g(f4Var3, f4Var2);
                    if (i6fVar.f(this, f4Var2, f4Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                j(f4Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return g(obj);
                    }
                    f4Var2 = this.c;
                } while (f4Var2 != f4Var);
            }
            return g(this.a);
        }
        throw new InterruptedException();
    }
}
