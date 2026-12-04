package defpackage;

import com.google.common.util.concurrent.a;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s2 implements gr6 {
    public static final boolean d;
    public static final hl6 e;
    public static final e6f f;
    public static final Object g;
    public volatile Object a;
    public volatile j2 b;
    public volatile r2 c;

    static {
        boolean z;
        Throwable th;
        e6f m2Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = new hl6(0, s2.class);
        Throwable th2 = null;
        try {
            m2Var = new q2();
            th = null;
        } catch (Error | Exception e2) {
            th = e2;
            try {
                m2Var = new k2(AtomicReferenceFieldUpdater.newUpdater(r2.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(r2.class, r2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(s2.class, r2.class, "c"), AtomicReferenceFieldUpdater.newUpdater(s2.class, j2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(s2.class, Object.class, "a"));
            } catch (Error | Exception e3) {
                th2 = e3;
                m2Var = new m2();
            }
        }
        f = m2Var;
        if (th2 != null) {
            hl6 hl6Var = e;
            Logger loggerB = hl6Var.b();
            Level level = Level.SEVERE;
            loggerB.log(level, "UnsafeAtomicHelper is broken!", th);
            hl6Var.b().log(level, "SafeAtomicHelper is broken!", th2);
        }
        g = new Object();
    }

    public static void f(s2 s2Var, boolean z) {
        j2 j2Var = null;
        while (true) {
            for (r2 r2VarH = f.h(s2Var); r2VarH != null; r2VarH = r2VarH.b) {
                Thread thread = r2VarH.a;
                if (thread != null) {
                    r2VarH.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                s2Var.j();
                z = false;
            }
            s2Var.d();
            j2 j2Var2 = j2Var;
            j2 j2VarG = f.g(s2Var);
            j2 j2Var3 = j2Var2;
            while (j2VarG != null) {
                j2 j2Var4 = j2VarG.c;
                j2VarG.c = j2Var3;
                j2Var3 = j2VarG;
                j2VarG = j2Var4;
            }
            while (j2Var3 != null) {
                j2Var = j2Var3.c;
                Runnable runnable = j2Var3.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof l2) {
                    l2 l2Var = (l2) runnable;
                    s2Var = l2Var.a;
                    if (s2Var.a == l2Var) {
                        if (f.d(s2Var, l2Var, i(l2Var.b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = j2Var3.b;
                    Objects.requireNonNull(executor);
                    g(runnable, executor);
                }
                j2Var3 = j2Var;
            }
            return;
        }
    }

    public static void g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            e.b().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object h(Object obj) throws ExecutionException {
        if (obj instanceof i2) {
            Throwable th = ((i2) obj).b;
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

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    public static Object i(gr6 gr6Var) {
        Object obj;
        Throwable th;
        if (gr6Var instanceof n2) {
            Object i2Var = ((s2) gr6Var).a;
            if (i2Var instanceof i2) {
                i2 i2Var2 = (i2) i2Var;
                if (i2Var2.a) {
                    i2Var = i2Var2.b != null ? new i2(i2Var2.b, false) : i2.d;
                }
            }
            Objects.requireNonNull(i2Var);
            return i2Var;
        }
        if (gr6Var instanceof s2) {
            s2 s2Var = (s2) gr6Var;
            if (s2Var instanceof n2) {
                Object obj2 = s2Var.a;
                if (obj2 instanceof a) {
                    th = ((a) obj2).a;
                } else {
                    th = null;
                }
            } else {
                th = null;
            }
            if (th != null) {
                return new a(th);
            }
        }
        boolean zIsCancelled = gr6Var.isCancelled();
        boolean z = true;
        if ((!d) && zIsCancelled) {
            i2 i2Var3 = i2.d;
            Objects.requireNonNull(i2Var3);
            return i2Var3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = gr6Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th2) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (Error | Exception e2) {
                return new a(e2);
            } catch (CancellationException e3) {
                if (zIsCancelled) {
                    return new i2(e3, false);
                }
                return new a(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + gr6Var, e3));
            } catch (ExecutionException e4) {
                if (!zIsCancelled) {
                    return new a(e4.getCause());
                }
                return new i2(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + gr6Var, e4), false);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? g : obj;
        }
        return new i2(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + gr6Var), false);
    }

    @Override // defpackage.gr6
    public void a(Runnable runnable, Executor executor) {
        j2 j2Var;
        j2 j2Var2 = j2.d;
        q4f.l(executor, "Executor was null.");
        if (!isDone() && (j2Var = this.b) != j2Var2) {
            j2 j2Var3 = new j2(runnable, executor);
            do {
                j2Var3.c = j2Var;
                if (f.c(this, j2Var, j2Var3)) {
                    return;
                } else {
                    j2Var = this.b;
                }
            } while (j2Var != j2Var2);
        }
        g(runnable, executor);
    }

    public final void c(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            } catch (Exception e3) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e3.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        e(obj, sb);
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        i2 i2Var;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof l2)) {
            return false;
        }
        if (d) {
            i2Var = new i2(new CancellationException("Future.cancel() was called."), z);
        } else {
            i2Var = z ? i2.c : i2.d;
            Objects.requireNonNull(i2Var);
        }
        boolean z2 = false;
        while (true) {
            if (f.d(this, obj, i2Var)) {
                f(this, z);
                if (obj instanceof l2) {
                    gr6 gr6Var = ((l2) obj).b;
                    if (gr6Var instanceof n2) {
                        this = (s2) gr6Var;
                        obj = this.a;
                        if ((obj == null) | (obj instanceof l2)) {
                            z2 = true;
                        }
                    } else {
                        gr6Var.cancel(z);
                    }
                }
                return true;
            }
            obj = this.a;
            if (!(obj instanceof l2)) {
                return z2;
            }
        }
    }

    public final void e(Object obj, StringBuilder sb) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        long j2;
        r2 r2Var = r2.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if ((obj != null) && (!(obj instanceof l2))) {
            return h(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            r2 r2Var2 = this.c;
            if (r2Var2 != r2Var) {
                r2 r2Var3 = new r2();
                z = true;
                while (true) {
                    e6f e6fVar = f;
                    e6fVar.j(r2Var3, r2Var2);
                    if (e6fVar.e(this, r2Var2, r2Var3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                l(r2Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && (!(obj2 instanceof l2))) {
                                return h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        l(r2Var3);
                        break;
                    }
                    long j4 = j3;
                    r2Var2 = this.c;
                    if (r2Var2 != r2Var) {
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return h(obj3);
        }
        z = true;
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.a;
            if ((obj4 != null ? z : false) && (!(obj4 instanceof l2))) {
                return h(obj4);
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
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z2 = (jConvert == j2 || nanos2 > 1000) ? z : false;
            if (jConvert > j2) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z2) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z2) {
                strConcat = xf6.g(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(by8.m(string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.a instanceof i2;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.a;
        return (!(obj instanceof l2)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String k() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void l(r2 r2Var) {
        r2Var.a = null;
        while (true) {
            r2 r2Var2 = this.c;
            if (r2Var2 == r2.c) {
                return;
            }
            r2 r2Var3 = null;
            while (r2Var2 != null) {
                r2 r2Var4 = r2Var2.b;
                if (r2Var2.a != null) {
                    r2Var3 = r2Var2;
                } else if (r2Var3 != null) {
                    r2Var3.b = r2Var4;
                    if (r2Var3.a == null) {
                    }
                } else if (!f.e(this, r2Var2, r2Var4)) {
                }
                r2Var2 = r2Var4;
            }
            return;
        }
    }

    public boolean m(Object obj) {
        if (obj == null) {
            obj = g;
        }
        if (!f.d(this, null, obj)) {
            return false;
        }
        f(this, false);
        return true;
    }

    public boolean n(Throwable th) {
        th.getClass();
        if (!f.d(this, null, new a(th))) {
            return false;
        }
        f(this, false);
        return true;
    }

    public final void o(gr6 gr6Var) {
        a aVar;
        gr6Var.getClass();
        Object obj = this.a;
        if (obj == null) {
            if (gr6Var.isDone()) {
                if (f.d(this, null, i(gr6Var))) {
                    f(this, false);
                    return;
                }
                return;
            }
            l2 l2Var = new l2(this, gr6Var);
            if (f.d(this, null, l2Var)) {
                try {
                    gr6Var.a(l2Var, g44.a);
                    return;
                } catch (Throwable th) {
                    try {
                        aVar = new a(th);
                    } catch (Error | Exception unused) {
                        aVar = a.b;
                    }
                    f.d(this, l2Var, aVar);
                    return;
                }
            }
            obj = this.a;
        }
        if (obj instanceof i2) {
            gr6Var.cancel(((i2) obj).a);
        }
    }

    public String toString() {
        String strJ;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            c(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof l2) {
                sb.append(", setFuture=[");
                gr6 gr6Var = ((l2) obj).b;
                try {
                    if (gr6Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(gr6Var);
                    }
                } catch (Exception | StackOverflowError e2) {
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e2.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strJ = n3f.j(k());
                } catch (Exception | StackOverflowError e3) {
                    strJ = "Exception thrown from implementation: " + e3.getClass();
                }
                if (strJ != null) {
                    je3.A(sb, ", info=[", strJ, "]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                c(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void d() {
    }

    public void j() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        r2 r2Var = r2.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & (!(obj2 instanceof l2))) {
                return h(obj2);
            }
            r2 r2Var2 = this.c;
            if (r2Var2 != r2Var) {
                r2 r2Var3 = new r2();
                do {
                    e6f e6fVar = f;
                    e6fVar.j(r2Var3, r2Var2);
                    if (e6fVar.e(this, r2Var2, r2Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                l(r2Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof l2))));
                        return h(obj);
                    }
                    r2Var2 = this.c;
                } while (r2Var2 != r2Var);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return h(obj3);
        }
        throw new InterruptedException();
    }
}
