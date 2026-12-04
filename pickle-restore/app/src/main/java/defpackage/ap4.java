package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ap4 extends zo4 implements gy3 {
    public final Executor c;

    public ap4(Executor executor) {
        Method method;
        this.c = executor;
        Method method2 = c43.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = c43.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.gy3
    public final w54 a(long j, Runnable runnable, kotlin.coroutines.CoroutineContext ne3Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                xce.c(ne3Var, w4f.a("The task was rejected", e));
            }
        }
        return scheduledFutureSchedule != null ? new v54(scheduledFutureSchedule) : vp3.y1.a(j, runnable, ne3Var);
    }

    @Override // defpackage.gy3
    public final void c(long j, oh1 oh1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            q0e q0eVar = new q0e(5, this, oh1Var);
            kotlin.coroutines.CoroutineContext ne3Var = oh1Var.e;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(q0eVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                xce.c(ne3Var, w4f.a("The task was rejected", e));
            }
        }
        if (scheduledFutureSchedule != null) {
            oh1Var.x(new kh1(scheduledFutureSchedule, 0));
        } else {
            vp3.y1.c(j, oh1Var);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.c;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ap4) && ((ap4) obj).c == this.c;
    }

    @Override // defpackage.pe3
    public final void f(kotlin.coroutines.CoroutineContext ne3Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            xce.c(ne3Var, w4f.a("The task was rejected", e));
            as3 as3Var = j54.a;
            pq3.c.f(ne3Var, runnable);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // defpackage.pe3
    public final String toString() {
        return this.c.toString();
    }

    @Override // defpackage.zo4
    public final Executor u() {
        return this.c;
    }
}
