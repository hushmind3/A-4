package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CompletionHandlerException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public class oh1 extends g54 implements nh1, bf3, vac {
    public static final /* synthetic */ long X;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final kotlin.coroutines.Continuation<Object> d;
    public final kotlin.coroutines.CoroutineContext e;

    static {
        Unsafe unsafe = k40.a;
        f = unsafe.objectFieldOffset(oh1.class.getDeclaredField("_decisionAndIndex$volatile"));
        X = unsafe.objectFieldOffset(oh1.class.getDeclaredField("_state$volatile"));
        g = unsafe.objectFieldOffset(oh1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public oh1(int i, kotlin.coroutines.Continuation<Object> lc3Var) {
        super(i);
        this.d = lc3Var;
        this.e = lc3Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = cb.a;
    }

    public static Object E(c08 c08Var, Object obj, int i, Function3 function3) {
        if (obj instanceof ez2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (function3 != null || (c08Var instanceof lh1)) {
            return new cz2(obj, c08Var instanceof lh1 ? (lh1) c08Var : null, function3, (Throwable) null, 16);
        }
        return obj;
    }

    public static void z(c08 c08Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + c08Var + ", already has " + obj).toString());
    }

    public String A() {
        return "CancellableContinuation";
    }

    public final void B() {
        oh1 oh1Var;
        kotlin.coroutines.Continuation<Object> lc3Var = this.d;
        Throwable th = null;
        e54 e54Var = lc3Var instanceof e54 ? (e54) lc3Var : null;
        if (e54Var != null) {
            long j = e54.X;
            loop0: while (true) {
                Object objectVolatile = k40.a.getObjectVolatile(e54Var, j);
                bf bfVar = pce.b;
                if (objectVolatile == bfVar) {
                    while (true) {
                        Unsafe unsafe = k40.a;
                        oh1 oh1Var2 = this;
                        oh1Var = oh1Var2;
                        if (unsafe.compareAndSwapObject(e54Var, e54.X, bfVar, oh1Var2)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(e54Var, j) != bfVar) {
                            break;
                        } else {
                            this = oh1Var;
                        }
                    }
                    this = oh1Var;
                } else {
                    oh1Var = this;
                    if (!(objectVolatile instanceof Throwable)) {
                        lo3.f(objectVolatile, "Inconsistent state ");
                        return;
                    }
                    while (true) {
                        Unsafe unsafe2 = k40.a;
                        if (unsafe2.compareAndSwapObject(e54Var, e54.X, objectVolatile, (Object) null)) {
                            th = (Throwable) objectVolatile;
                            break;
                        } else if (unsafe2.getObjectVolatile(e54Var, j) != objectVolatile) {
                            in3.n("Failed requirement.");
                            return;
                        }
                    }
                }
            }
            if (th == null) {
                return;
            }
            oh1Var.o();
            oh1Var.n(th);
        }
    }

    public final void C(Object obj, int i, Function3 function3) {
        oh1 oh1Var;
        while (true) {
            Unsafe unsafe = k40.a;
            long j = X;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof c08)) {
                oh1 oh1Var2 = this;
                if (objectVolatile instanceof th1) {
                    th1 th1Var = (th1) objectVolatile;
                    if (unsafe.compareAndSwapInt(th1Var, th1.c, 0, 1)) {
                        if (function3 != null) {
                            oh1Var2.l(function3, th1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                lo3.f(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object objE = E((c08) objectVolatile, obj, i, function3);
            while (true) {
                Unsafe unsafe2 = k40.a;
                oh1Var = this;
                if (unsafe2.compareAndSwapObject(oh1Var, X, objectVolatile, objE)) {
                    if (!oh1Var.y()) {
                        oh1Var.o();
                    }
                    oh1Var.p(i);
                    return;
                } else if (unsafe2.getObjectVolatile(oh1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = oh1Var;
                }
            }
            this = oh1Var;
        }
    }

    public final void D(pe3 pe3Var, Object obj) {
        kotlin.coroutines.Continuation<Object> lc3Var = this.d;
        e54 e54Var = lc3Var instanceof e54 ? (e54) lc3Var : null;
        C(obj, (e54Var != null ? e54Var.d : null) == pe3Var ? 4 : this.c, null);
    }

    public final bf F(Object obj, Function3 function3) {
        oh1 oh1Var;
        while (true) {
            Unsafe unsafe = k40.a;
            long j = X;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof c08)) {
                return null;
            }
            Object objE = E((c08) objectVolatile, obj, this.c, function3);
            while (true) {
                Unsafe unsafe2 = k40.a;
                oh1Var = this;
                if (unsafe2.compareAndSwapObject(oh1Var, X, objectVolatile, objE)) {
                    boolean zY = oh1Var.y();
                    bf bfVar = r4d.a;
                    if (!zY) {
                        oh1Var.o();
                    }
                    return bfVar;
                }
                if (unsafe2.getObjectVolatile(oh1Var, j) != objectVolatile) {
                    break;
                }
                this = oh1Var;
            }
            this = oh1Var;
        }
    }

    @Override // defpackage.vac
    public final void a(y8a y8aVar, int i) {
        while (true) {
            Unsafe unsafe = k40.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                in3.j("invokeOnCancellation should be called at most once");
                return;
            }
            oh1 oh1Var = this;
            if (unsafe.compareAndSwapInt(oh1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                oh1Var.x(y8aVar);
                return;
            }
            this = oh1Var;
        }
    }

    @Override // defpackage.g54
    public final void b(CancellationException cancellationException) {
        CancellationException cancellationException2;
        oh1 oh1Var;
        while (true) {
            Unsafe unsafe = k40.a;
            long j = X;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof c08) {
                in3.j("Not completed");
                return;
            }
            if (objectVolatile instanceof ez2) {
                return;
            }
            if (objectVolatile instanceof cz2) {
                cz2 cz2Var = (cz2) objectVolatile;
                if (cz2Var.e != null) {
                    in3.j("Must be called at most once");
                    return;
                }
                cz2 cz2VarA = cz2.a(cz2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = k40.a;
                    oh1 oh1Var2 = this;
                    if (unsafe2.compareAndSwapObject(oh1Var2, X, objectVolatile, cz2VarA)) {
                        lh1 lh1Var = cz2Var.b;
                        if (lh1Var != null) {
                            oh1Var2.j(lh1Var, cancellationException);
                        }
                        Function3 function3 = cz2Var.c;
                        if (function3 != null) {
                            oh1Var2.l(function3, cancellationException, cz2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(oh1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        oh1Var = oh1Var2;
                        break;
                    }
                    this = oh1Var2;
                }
            } else {
                oh1 oh1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                cz2 cz2Var2 = new cz2(objectVolatile, (lh1) null, (Function3) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    cz2 cz2Var3 = cz2Var2;
                    Unsafe unsafe3 = k40.a;
                    oh1Var = oh1Var3;
                    boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(oh1Var, X, objectVolatile, cz2Var3);
                    cz2Var2 = cz2Var3;
                    if (zCompareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(oh1Var, j) != objectVolatile) {
                        break;
                    } else {
                        oh1Var3 = oh1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = oh1Var;
        }
    }

    @Override // defpackage.g54
    public final kotlin.coroutines.Continuation<Object> c() {
        return this.d;
    }

    @Override // defpackage.g54
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // defpackage.nh1
    public final bf e(Object obj, Function3 function3) {
        return F(obj, function3);
    }

    @Override // defpackage.g54
    public final Object f(Object obj) {
        return obj instanceof cz2 ? ((cz2) obj).a : obj;
    }

    @Override // defpackage.nh1
    public final void g(Function1 function1, Object obj) {
        C(obj, this.c, function1 != null ? new k11(function1, 3) : null);
    }

    @Override // defpackage.bf3
    public final bf3 getCallerFrame() {
        kotlin.coroutines.Continuation<Object> lc3Var = this.d;
        if (lc3Var instanceof bf3) {
            return (bf3) lc3Var;
        }
        return null;
    }

    @Override // defpackage.lc3
    public final kotlin.coroutines.CoroutineContext getContext() {
        return this.e;
    }

    @Override // defpackage.g54
    public final Object i() {
        return t();
    }

    @Override // defpackage.nh1
    public final boolean isActive() {
        return t() instanceof c08;
    }

    public final void j(lh1 lh1Var, Throwable th) {
        try {
            lh1Var.b(th);
        } catch (Throwable th2) {
            xye.d(this.e, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.nh1
    public final void k(Object obj, Function3 function3) {
        C(obj, this.c, function3);
    }

    public final void l(Function3 function3, Throwable th, Object obj) {
        kotlin.coroutines.CoroutineContext ne3Var = this.e;
        try {
            function3.invoke(th, obj, ne3Var);
        } catch (Throwable th2) {
            xye.d(ne3Var, new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void m(y8a y8aVar, Throwable th) {
        kotlin.coroutines.CoroutineContext ne3Var = this.e;
        int intVolatile = k40.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            in3.j("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            y8aVar.h(intVolatile, ne3Var);
        } catch (Throwable th2) {
            xye.d(ne3Var, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.nh1
    public final boolean n(Throwable th) {
        Throwable cancellationException;
        oh1 oh1Var;
        while (true) {
            Unsafe unsafe = k40.a;
            long j = X;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof c08)) {
                return false;
            }
            boolean z = (objectVolatile instanceof lh1) || (objectVolatile instanceof y8a);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            th1 th1Var = new th1(cancellationException, z);
            while (true) {
                Unsafe unsafe2 = k40.a;
                oh1Var = this;
                if (unsafe2.compareAndSwapObject(oh1Var, X, objectVolatile, th1Var)) {
                    c08 c08Var = (c08) objectVolatile;
                    if (c08Var instanceof lh1) {
                        oh1Var.j((lh1) objectVolatile, th);
                    } else if (c08Var instanceof y8a) {
                        oh1Var.m((y8a) objectVolatile, th);
                    }
                    if (!oh1Var.y()) {
                        oh1Var.o();
                    }
                    oh1Var.p(oh1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(oh1Var, j) != objectVolatile) {
                    break;
                }
                this = oh1Var;
            }
            this = oh1Var;
        }
    }

    public final void o() {
        Unsafe unsafe = k40.a;
        long j = g;
        w54 w54Var = (w54) unsafe.getObjectVolatile(this, j);
        if (w54Var == null) {
            return;
        }
        w54Var.a();
        unsafe.putObjectVolatile(this, j, vz7.a);
    }

    public final void p(int i) {
        while (true) {
            Unsafe unsafe = k40.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    in3.j("Already resumed");
                    return;
                }
                boolean z = i == 4;
                kotlin.coroutines.Continuation<Object> lc3Var = this.d;
                if (!z && (lc3Var instanceof e54)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        e54 e54Var = (e54) lc3Var;
                        pe3 pe3Var = e54Var.d;
                        kotlin.coroutines.CoroutineContext context = e54Var.e.getContext();
                        if (pce.f(pe3Var, context)) {
                            pce.e(pe3Var, context, this);
                            return;
                        }
                        go4 go4VarA = bmb.a();
                        if (go4VarA.c >= 4294967296L) {
                            go4VarA.z(this);
                            return;
                        }
                        go4VarA.B(true);
                        try {
                            f2f.e(this, lc3Var, true);
                            do {
                            } while (go4VarA.D());
                        } catch (Throwable th) {
                            try {
                                this.h(th);
                            } finally {
                                go4VarA.u(true);
                            }
                        }
                        return;
                    }
                }
                f2f.e(this, lc3Var, z);
                return;
            }
            oh1 oh1Var = this;
            if (unsafe.compareAndSwapInt(oh1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            } else {
                this = oh1Var;
            }
        }
    }

    public Throwable q(e76 e76Var) {
        return e76Var.getCancellationException();
    }

    @Override // defpackage.nh1
    public final void r(Object obj) {
        p(this.c);
    }

    @Override // defpackage.lc3
    public final void resumeWith(Object obj) {
        Throwable thA = ee9.a(obj);
        if (thA != null) {
            obj = new ez2(thA, false);
        }
        C(obj, this.c, null);
    }

    public final Object s() {
        s66 s66Var;
        boolean zY = y();
        while (true) {
            Unsafe unsafe = k40.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    in3.j("Already suspended");
                    return null;
                }
                if (zY) {
                    this.B();
                }
                Object objT = this.t();
                if (objT instanceof ez2) {
                    throw ((ez2) objT).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (s66Var = (s66) this.e.get(iue.f)) == null || s66Var.isActive()) {
                    return this.f(objT);
                }
                CancellationException cancellationException = s66Var.getCancellationException();
                this.b(cancellationException);
                throw cancellationException;
            }
            oh1 oh1Var = this;
            if (unsafe.compareAndSwapInt(oh1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((w54) unsafe.getObjectVolatile(oh1Var, g)) == null) {
                    oh1Var.v();
                }
                if (zY) {
                    oh1Var.B();
                }
                return af3.a;
            }
            this = oh1Var;
        }
    }

    public final Object t() {
        return k40.a.getObjectVolatile(this, X);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(A());
        sb.append('(');
        sb.append(fn3.l(this.d));
        sb.append("){");
        Object objT = t();
        if (objT instanceof c08) {
            str = "Active";
        } else {
            str = objT instanceof th1 ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(fn3.h(this));
        return sb.toString();
    }

    public final void u() {
        w54 w54VarV = v();
        if (w54VarV == null || (t() instanceof c08)) {
            return;
        }
        w54VarV.a();
        k40.a.putObjectVolatile(this, g, vz7.a);
    }

    public final w54 v() {
        s66 s66Var = (s66) this.e.get(iue.f);
        if (s66Var == null) {
            return null;
        }
        w54 w54VarK = xce.k(s66Var, true, new no2(this));
        while (true) {
            Unsafe unsafe = k40.a;
            long j = g;
            oh1 oh1Var = this;
            if (unsafe.compareAndSwapObject(oh1Var, j, (Object) null, w54VarK) || unsafe.getObjectVolatile(oh1Var, j) != null) {
                break;
            }
            this = oh1Var;
        }
        return w54VarK;
    }

    public final void w(Function1 function1) {
        x(new kh1(function1, 1));
    }

    public final void x(c08 c08Var) {
        c08 c08Var2;
        oh1 oh1Var;
        oh1 oh1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = k40.a;
            long j = X;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof cb) {
                while (true) {
                    Unsafe unsafe3 = k40.a;
                    oh1 oh1Var3 = this;
                    c08 c08Var3 = c08Var;
                    oh1Var = oh1Var3;
                    c08Var2 = c08Var3;
                    if (unsafe3.compareAndSwapObject(oh1Var3, X, objectVolatile, c08Var3)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(oh1Var, j) != objectVolatile) {
                        break;
                    }
                    this = oh1Var;
                    c08Var = c08Var2;
                }
            } else {
                c08Var2 = c08Var;
                oh1Var = this;
                if ((objectVolatile instanceof lh1) || (objectVolatile instanceof y8a)) {
                    z(c08Var2, objectVolatile);
                    throw null;
                }
                if (objectVolatile instanceof ez2) {
                    ez2 ez2Var = (ez2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(ez2Var, ez2.b, 0, 1)) {
                        z(c08Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof th1) {
                        Throwable th = ez2Var.a;
                        if (c08Var2 instanceof lh1) {
                            oh1Var.j((lh1) c08Var2, th);
                            return;
                        } else {
                            oh1Var.m((y8a) c08Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof cz2) {
                    cz2 cz2Var = (cz2) objectVolatile;
                    if (cz2Var.b != null) {
                        z(c08Var2, objectVolatile);
                        throw null;
                    }
                    if (c08Var2 instanceof y8a) {
                        return;
                    }
                    lh1 lh1Var = (lh1) c08Var2;
                    Throwable th2 = cz2Var.e;
                    if (th2 != null) {
                        oh1Var.j(lh1Var, th2);
                        return;
                    }
                    cz2 cz2VarA = cz2.a(cz2Var, lh1Var, null, 29);
                    do {
                        unsafe = k40.a;
                        if (unsafe.compareAndSwapObject(oh1Var, X, objectVolatile, cz2VarA)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(oh1Var, j) == objectVolatile);
                } else {
                    if (c08Var2 instanceof y8a) {
                        return;
                    }
                    cz2 cz2Var2 = new cz2(objectVolatile, (lh1) c08Var2, (Function3) null, (Throwable) null, 28);
                    while (true) {
                        cz2 cz2Var3 = cz2Var2;
                        Unsafe unsafe4 = k40.a;
                        oh1Var2 = oh1Var;
                        boolean zCompareAndSwapObject = unsafe4.compareAndSwapObject(oh1Var2, X, objectVolatile, cz2Var3);
                        cz2Var2 = cz2Var3;
                        if (zCompareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(oh1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            oh1Var = oh1Var2;
                        }
                    }
                }
                this = oh1Var2;
                c08Var = c08Var2;
            }
            oh1Var2 = oh1Var;
            this = oh1Var2;
            c08Var = c08Var2;
        }
    }

    public final boolean y() {
        if (this.c == 2) {
            return k40.a.getObjectVolatile((e54) this.d, e54.X) != null;
        }
        return false;
    }
}
