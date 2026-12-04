package defpackage;

import android.os.Trace;
import androidx.compose.runtime.h;
import io.jsonwebtoken.JwtParser;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class bg8 {
    public final q33 a;
    public final l33 b;
    public final f95 c;
    public final kotlin.jvm.functions.Function2<Object, Object, Object> d;
    public final boolean e;
    public final g1 f;
    public final Object g;
    public final AtomicReference h = new AtomicReference(dg8.c);
    public long i = xne.f();
    public er7 j;
    public final yk3 k;
    public final h l;

    public bg8(q33 q33Var, l33 l33Var, f95 f95Var, hr7 hr7Var, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, boolean z, g1 g1Var, Object obj) {
        this.a = q33Var;
        this.b = l33Var;
        this.c = f95Var;
        this.d = q75Var;
        this.e = z;
        this.f = g1Var;
        this.g = obj;
        er7 er7Var = nt9.a;
        er7Var.getClass();
        this.j = er7Var;
        yk3 yk3Var = new yk3(2);
        yk3Var.i(hr7Var, f95Var.E());
        this.k = yk3Var;
        this.l = new h(g1Var.b);
    }

    public final void a() throws Exception {
        AtomicReference atomicReference = this.h;
        try {
            switch (((dg8) atomicReference.get()).ordinal()) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                case 3:
                case 4:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 5:
                    b();
                    dg8 dg8Var = dg8.f;
                    dg8 dg8Var2 = dg8.g;
                    while (!atomicReference.compareAndSet(dg8Var, dg8Var2)) {
                        if (atomicReference.get() != dg8Var) {
                            kq8.b("Unexpected state change from: " + dg8Var + " to: " + dg8Var2 + JwtParser.SEPARATOR_CHAR);
                            return;
                        }
                    }
                    return;
                case 6:
                    throw new IllegalStateException("The paused composition has already been applied");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e) {
            atomicReference.set(dg8.a);
            throw e;
        }
    }

    public final void b() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.g) {
                try {
                    this.l.a(this.f, this.k);
                    this.k.d();
                    this.k.e();
                    this.k.c();
                    this.a.E1 = null;
                } catch (Throwable th) {
                    this.k.c();
                    this.a.E1 = null;
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final boolean c() {
        return ((dg8) this.h.get()).compareTo(dg8.f) >= 0;
    }

    public final void d() {
        AtomicReference atomicReference;
        dg8 dg8Var;
        dg8 dg8Var2;
        do {
            atomicReference = this.h;
            dg8Var = dg8.d;
            dg8Var2 = dg8.f;
            if (atomicReference.compareAndSet(dg8Var, dg8Var2)) {
                return;
            }
        } while (atomicReference.get() == dg8Var);
        kq8.b("Unexpected state change from: " + dg8Var + " to: " + dg8Var2 + JwtParser.SEPARATOR_CHAR);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 A[Catch: Exception -> 0x0023, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x0040, B:16:0x0041, B:22:0x0069, B:24:0x0079, B:25:0x007b, B:31:0x00a3, B:33:0x00ab, B:28:0x0082, B:30:0x0088, B:35:0x00b1, B:36:0x00b3, B:38:0x00b9, B:41:0x00c0, B:42:0x00db, B:19:0x0048, B:21:0x004e, B:46:0x00e3, B:49:0x00f2, B:50:0x00f5, B:51:0x00f7, B:57:0x011f, B:59:0x0127, B:54:0x00fe, B:56:0x0104, B:64:0x0132, B:65:0x0135, B:66:0x0136, B:67:0x013d, B:68:0x013e, B:69:0x0145, B:23:0x006b, B:47:0x00e8), top: B:74:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab A[Catch: Exception -> 0x0023, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x0040, B:16:0x0041, B:22:0x0069, B:24:0x0079, B:25:0x007b, B:31:0x00a3, B:33:0x00ab, B:28:0x0082, B:30:0x0088, B:35:0x00b1, B:36:0x00b3, B:38:0x00b9, B:41:0x00c0, B:42:0x00db, B:19:0x0048, B:21:0x004e, B:46:0x00e3, B:49:0x00f2, B:50:0x00f5, B:51:0x00f7, B:57:0x011f, B:59:0x0127, B:54:0x00fe, B:56:0x0104, B:64:0x0132, B:65:0x0135, B:66:0x0136, B:67:0x013d, B:68:0x013e, B:69:0x0145, B:23:0x006b, B:47:0x00e8), top: B:74:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0127 A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x0040, B:16:0x0041, B:22:0x0069, B:24:0x0079, B:25:0x007b, B:31:0x00a3, B:33:0x00ab, B:28:0x0082, B:30:0x0088, B:35:0x00b1, B:36:0x00b3, B:38:0x00b9, B:41:0x00c0, B:42:0x00db, B:19:0x0048, B:21:0x004e, B:46:0x00e3, B:49:0x00f2, B:50:0x00f5, B:51:0x00f7, B:57:0x011f, B:59:0x0127, B:54:0x00fe, B:56:0x0104, B:64:0x0132, B:65:0x0135, B:66:0x0136, B:67:0x013d, B:68:0x013e, B:69:0x0145, B:23:0x006b, B:47:0x00e8), top: B:74:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[LOOP:1: B:25:0x007b->B:82:?, LOOP_END, SYNTHETIC] */
    public final boolean e(ela elaVar) throws Exception {
        long j;
        dg8 dg8Var = dg8.e;
        AtomicReference atomicReference = this.h;
        try {
            int iOrdinal = ((dg8) atomicReference.get()).ordinal();
            dg8 dg8Var2 = dg8.d;
            q33 q33Var = this.a;
            l33 l33Var = this.b;
            switch (iOrdinal) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                    f95 f95Var = this.c;
                    boolean z = this.e;
                    if (z) {
                        f95Var.z = 0;
                        f95Var.y = true;
                    }
                    try {
                        this.j = l33Var.b(q33Var, elaVar, this.d);
                        if (z) {
                            f95Var.v();
                        }
                        dg8 dg8Var3 = dg8.c;
                        while (!atomicReference.compareAndSet(dg8Var3, dg8Var2)) {
                            if (atomicReference.get() != dg8Var3) {
                                kq8.b("Unexpected state change from: " + dg8Var3 + " to: " + dg8Var2 + JwtParser.SEPARATOR_CHAR);
                                if (this.j.g()) {
                                    d();
                                }
                                return c();
                            }
                        }
                        if (this.j.g()) {
                            d();
                        }
                        return c();
                    } catch (Throwable th) {
                        if (z) {
                            f95Var.v();
                        }
                        throw th;
                    }
                case 3:
                    try {
                        while (!atomicReference.compareAndSet(dg8Var2, dg8Var)) {
                            if (atomicReference.get() != dg8Var2) {
                                kq8.b("Unexpected state change from: " + dg8Var2 + " to: " + dg8Var + JwtParser.SEPARATOR_CHAR);
                                j = this.i;
                                this.i = xne.f();
                                this.j = l33Var.n(q33Var, elaVar, this.j);
                                this.i = j;
                                while (!atomicReference.compareAndSet(dg8Var, dg8Var2)) {
                                    if (atomicReference.get() != dg8Var) {
                                        kq8.b("Unexpected state change from: " + dg8Var + " to: " + dg8Var2 + JwtParser.SEPARATOR_CHAR);
                                        if (this.j.g()) {
                                            d();
                                        }
                                        return c();
                                    }
                                }
                                if (this.j.g()) {
                                    d();
                                }
                                return c();
                            }
                        }
                        this.i = xne.f();
                        this.j = l33Var.n(q33Var, elaVar, this.j);
                        this.i = j;
                        while (!atomicReference.compareAndSet(dg8Var, dg8Var2)) {
                            if (atomicReference.get() != dg8Var) {
                                kq8.b("Unexpected state change from: " + dg8Var + " to: " + dg8Var2 + JwtParser.SEPARATOR_CHAR);
                                if (this.j.g()) {
                                    d();
                                }
                                return c();
                            }
                        }
                        if (this.j.g()) {
                            d();
                        }
                        return c();
                    } catch (Throwable th2) {
                        this.i = j;
                        while (!atomicReference.compareAndSet(dg8Var, dg8Var2)) {
                            if (atomicReference.get() != dg8Var) {
                                kq8.b("Unexpected state change from: " + dg8Var + " to: " + dg8Var2 + JwtParser.SEPARATOR_CHAR);
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                    j = this.i;
                case 4:
                    p23.b("Recursive call to resume()");
                    throw new KotlinNothingValueException();
                case 5:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been applied");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e) {
            atomicReference.set(dg8.a);
            throw e;
        }
    }
}
