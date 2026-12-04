package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e76 implements s66, qo2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = k40.a;
        b = unsafe.objectFieldOffset(e76.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(e76.class.getDeclaredField("_parentHandle$volatile"));
    }

    public e76(boolean z) {
        this._state$volatile = z ? lke.g : lke.f;
    }

    public static po2 V(p27 p27Var) {
        while (p27Var.j()) {
            p27Var = p27Var.i();
        }
        while (true) {
            p27Var = p27Var.h();
            if (!p27Var.j()) {
                if (p27Var instanceof po2) {
                    return (po2) p27Var;
                }
                if (p27Var instanceof mz7) {
                    return null;
                }
            }
        }
    }

    public static String c0(Object obj) {
        if (!(obj instanceof x66)) {
            if (obj instanceof ts5) {
                return ((ts5) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof ez2 ? "Cancelled" : "Completed";
        }
        x66 x66Var = (x66) obj;
        if (x66Var.d()) {
            return "Cancelling";
        }
        return x66Var.e() ? "Completing" : "Active";
    }

    public static CancellationException d0(e76 e76Var, Throwable th) {
        e76Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new JobCancellationException(e76Var.A(), th, e76Var) : cancellationException;
    }

    public String A() {
        return "Job was cancelled";
    }

    public boolean B(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return x(th) && H();
    }

    public final void C(ts5 ts5Var, Object obj) {
        Unsafe unsafe = k40.a;
        long j = a;
        oo2 oo2Var = (oo2) unsafe.getObjectVolatile(this, j);
        if (oo2Var != null) {
            oo2Var.a();
            unsafe.putObjectVolatile(this, j, vz7.a);
        }
        CompletionHandlerException completionHandlerException = null;
        ez2 ez2Var = obj instanceof ez2 ? (ez2) obj : null;
        Throwable th = ez2Var != null ? ez2Var.a : null;
        if (ts5Var instanceof u66) {
            try {
                ((u66) ts5Var).m(th);
                return;
            } catch (Throwable th2) {
                N(new CompletionHandlerException("Exception in completion handler " + ts5Var + " for " + this, th2));
                return;
            }
        }
        mz7 mz7VarC = ts5Var.c();
        if (mz7VarC != null) {
            mz7VarC.d(new hq6(1), 1);
            Object objG = mz7VarC.g();
            objG.getClass();
            for (p27 p27VarH = (p27) objG; !p27VarH.equals(mz7VarC); p27VarH = p27VarH.h()) {
                if (p27VarH instanceof u66) {
                    try {
                        ((u66) p27VarH).m(th);
                    } catch (Throwable th3) {
                        if (completionHandlerException != null) {
                            a5f.b(completionHandlerException, th3);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + p27VarH + " for " + this, th3);
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                N(completionHandlerException);
            }
        }
    }

    public final Throwable D(Object obj) {
        Throwable thB;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(A(), null, this) : th;
        }
        obj.getClass();
        e76 e76Var = (e76) obj;
        Object objL = e76Var.L();
        if (objL instanceof x66) {
            thB = ((x66) objL).b();
        } else if (objL instanceof ez2) {
            thB = ((ez2) objL).a;
        } else {
            if (objL instanceof ts5) {
                lo3.f(objL, "Cannot be cancelling child in this state: ");
                return null;
            }
            thB = null;
        }
        CancellationException cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
        return cancellationException == null ? new JobCancellationException("Parent job is ".concat(c0(objL)), thB, e76Var) : cancellationException;
    }

    public final Object E(x66 x66Var, Object obj) throws Throwable {
        Throwable th;
        e76 e76Var;
        x66 x66Var2;
        ez2 ez2Var = obj instanceof ez2 ? (ez2) obj : null;
        Throwable th2 = ez2Var != null ? ez2Var.a : null;
        synchronized (x66Var) {
            try {
                x66Var.d();
                ArrayList arrayListF = x66Var.f(th2);
                Throwable thG = G(x66Var, arrayListF);
                if (thG != null) {
                    try {
                        if (arrayListF.size() > 1) {
                            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                            int size = arrayListF.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayListF.get(i);
                                i++;
                                Throwable th3 = (Throwable) obj2;
                                if (th3 != thG && th3 != thG && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                                    a5f.b(thG, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                if (thG != null && thG != th2) {
                    obj = new ez2(thG, false);
                }
                if (thG != null && (z(thG) || M(thG))) {
                    obj.getClass();
                    k40.a.compareAndSwapInt((ez2) obj, ez2.b, 0, 1);
                }
                X(obj);
                Object us5Var = obj instanceof ts5 ? new us5((ts5) obj) : obj;
                while (true) {
                    Unsafe unsafe = k40.a;
                    long j = b;
                    e76Var = this;
                    x66Var2 = x66Var;
                    if (unsafe.compareAndSwapObject(e76Var, j, x66Var2, us5Var) || unsafe.getObjectVolatile(e76Var, j) != x66Var2) {
                        break;
                    }
                    this = e76Var;
                    x66Var = x66Var2;
                }
                e76Var.C(x66Var2, obj);
                return obj;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public final Object F() throws Throwable {
        Object objL = L();
        if (objL instanceof ts5) {
            in3.j("This job has not completed yet");
            return null;
        }
        if (objL instanceof ez2) {
            throw ((ez2) objL).a;
        }
        return lke.e(objL);
    }

    public final Throwable G(x66 x66Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (x66Var.d()) {
                return new JobCancellationException(A(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
        } while (((Throwable) obj) instanceof CancellationException);
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean H() {
        return true;
    }

    public final ft7 I() {
        b76 b76Var = b76.a;
        iub.c(3, b76Var);
        c76 c76Var = c76.a;
        iub.c(3, c76Var);
        return new ft7(this, b76Var, c76Var, null, 10);
    }

    public boolean J() {
        return this instanceof yy2;
    }

    public final mz7 K(ts5 ts5Var) {
        mz7 mz7VarC = ts5Var.c();
        if (mz7VarC != null) {
            return mz7VarC;
        }
        if (ts5Var instanceof qj4) {
            return new mz7();
        }
        if (ts5Var instanceof u66) {
            a0((u66) ts5Var);
            return null;
        }
        lo3.f(ts5Var, "State should have list: ");
        return null;
    }

    public final Object L() {
        return k40.a.getObjectVolatile(this, b);
    }

    public boolean M(Throwable th) {
        return false;
    }

    public final void O(s66 s66Var) {
        long j = a;
        vz7 vz7Var = vz7.a;
        if (s66Var == null) {
            k40.a.putObjectVolatile(this, j, vz7Var);
            return;
        }
        s66Var.start();
        oo2 oo2VarAttachChild = s66Var.attachChild(this);
        Unsafe unsafe = k40.a;
        unsafe.putObjectVolatile(this, j, oo2VarAttachChild);
        if (Q()) {
            oo2VarAttachChild.a();
            unsafe.putObjectVolatile(this, j, vz7Var);
        }
    }

    public final w54 P(boolean z, u66 u66Var) {
        e76 e76Var;
        u66 u66Var2;
        boolean zD;
        u66Var.d = this;
        loop0: while (true) {
            Object objL = this.L();
            if (!(objL instanceof qj4)) {
                e76Var = this;
                u66Var2 = u66Var;
                boolean z2 = objL instanceof ts5;
                vz7 vz7Var = vz7.a;
                if (z2) {
                    ts5 ts5Var = (ts5) objL;
                    mz7 mz7VarC = ts5Var.c();
                    if (mz7VarC == null) {
                        e76Var.a0((u66) objL);
                    } else {
                        if (u66Var2.l()) {
                            x66 x66Var = ts5Var instanceof x66 ? (x66) ts5Var : null;
                            Throwable thB = x66Var != null ? x66Var.b() : null;
                            if (thB == null) {
                                zD = mz7VarC.d(u66Var2, 5);
                            } else if (z) {
                                u66Var2.m(thB);
                                return vz7Var;
                            }
                        } else {
                            zD = mz7VarC.d(u66Var2, 1);
                        }
                        if (zD) {
                            break;
                        }
                    }
                    this = e76Var;
                    u66Var = u66Var2;
                } else if (z) {
                    Object objL2 = e76Var.L();
                    ez2 ez2Var = objL2 instanceof ez2 ? (ez2) objL2 : null;
                    u66Var2.m(ez2Var != null ? ez2Var.a : null);
                }
                return vz7Var;
            }
            qj4 qj4Var = (qj4) objL;
            if (qj4Var.a) {
                while (true) {
                    Unsafe unsafe = k40.a;
                    long j = b;
                    e76Var = this;
                    u66Var2 = u66Var;
                    if (unsafe.compareAndSwapObject(e76Var, j, objL, u66Var2)) {
                        break loop0;
                    }
                    if (unsafe.getObjectVolatile(e76Var, j) != objL) {
                        break;
                    }
                    this = e76Var;
                    u66Var = u66Var2;
                }
            } else {
                e76Var = this;
                u66Var2 = u66Var;
                e76Var.Z(qj4Var);
            }
            this = e76Var;
            u66Var = u66Var2;
        }
        return u66Var2;
    }

    public final boolean Q() {
        return !(L() instanceof ts5);
    }

    public boolean R() {
        return this instanceof tv0;
    }

    public final boolean S(Object obj) {
        Object objE0;
        do {
            objE0 = e0(L(), obj);
            if (objE0 == lke.a) {
                return false;
            }
            if (objE0 == lke.b) {
                return true;
            }
        } while (objE0 == lke.c);
        q(objE0);
        return true;
    }

    public final Object T(Object obj) {
        Object objE0;
        do {
            objE0 = e0(L(), obj);
            if (objE0 == lke.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                ez2 ez2Var = obj instanceof ez2 ? (ez2) obj : null;
                throw new IllegalStateException(str, ez2Var != null ? ez2Var.a : null);
            }
        } while (objE0 == lke.c);
        return objE0;
    }

    public String U() {
        return getClass().getSimpleName();
    }

    public final void W(mz7 mz7Var, Throwable th) {
        mz7Var.d(new hq6(4), 4);
        Object objG = mz7Var.g();
        objG.getClass();
        CompletionHandlerException completionHandlerException = null;
        for (p27 p27VarH = (p27) objG; !p27VarH.equals(mz7Var); p27VarH = p27VarH.h()) {
            if ((p27VarH instanceof u66) && ((u66) p27VarH).l()) {
                try {
                    ((u66) p27VarH).m(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        a5f.b(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + p27VarH + " for " + this, th2);
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            N(completionHandlerException);
        }
        z(th);
    }

    public final void Z(qj4 qj4Var) {
        mz7 mz7Var = new mz7();
        Object js5Var = qj4Var.a ? mz7Var : new js5(mz7Var);
        while (true) {
            Unsafe unsafe = k40.a;
            long j = b;
            e76 e76Var = this;
            qj4 qj4Var2 = qj4Var;
            if (unsafe.compareAndSwapObject(e76Var, j, qj4Var2, js5Var) || unsafe.getObjectVolatile(e76Var, j) != qj4Var2) {
                return;
            }
            this = e76Var;
            qj4Var = qj4Var2;
        }
    }

    public final void a0(u66 u66Var) {
        u66 u66Var2;
        e76 e76Var;
        mz7 mz7Var = new mz7();
        Unsafe unsafe = k40.a;
        unsafe.putObjectVolatile(mz7Var, p27.b, u66Var);
        long j = p27.a;
        unsafe.putObjectVolatile(mz7Var, j, u66Var);
        loop0: while (true) {
            if (u66Var.g() != u66Var) {
                u66Var2 = u66Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = k40.a;
                u66Var2 = u66Var;
                if (unsafe2.compareAndSwapObject(u66Var2, p27.a, u66Var, mz7Var)) {
                    mz7Var.f(u66Var2);
                    break loop0;
                }
                e76Var = this;
                u66Var = u66Var2;
                if (unsafe2.getObjectVolatile(u66Var2, j) != u66Var2) {
                    break;
                } else {
                    this = e76Var;
                }
            }
            this = e76Var;
        }
        p27 p27VarH = u66Var2.h();
        while (true) {
            Unsafe unsafe3 = k40.a;
            long j2 = b;
            e76 e76Var2 = this;
            if (unsafe3.compareAndSwapObject(e76Var2, j2, u66Var2, p27VarH) || unsafe3.getObjectVolatile(e76Var2, j2) != u66Var2) {
                return;
            } else {
                this = e76Var2;
            }
        }
    }

    @Override // defpackage.s66
    public final oo2 attachChild(qo2 qo2Var) {
        e76 e76Var;
        po2 po2Var = new po2(qo2Var);
        po2Var.d = this;
        loop0: while (true) {
            Object objL = this.L();
            if (objL instanceof qj4) {
                qj4 qj4Var = (qj4) objL;
                if (qj4Var.a) {
                    while (true) {
                        Unsafe unsafe = k40.a;
                        long j = b;
                        e76Var = this;
                        if (unsafe.compareAndSwapObject(e76Var, j, objL, po2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(e76Var, j) != objL) {
                            break;
                        }
                        this = e76Var;
                    }
                } else {
                    e76Var = this;
                    e76Var.Z(qj4Var);
                }
                this = e76Var;
            } else {
                e76Var = this;
                boolean z = objL instanceof ts5;
                vz7 vz7Var = vz7.a;
                Throwable thB = null;
                if (!z) {
                    Object objL2 = e76Var.L();
                    ez2 ez2Var = objL2 instanceof ez2 ? (ez2) objL2 : null;
                    po2Var.m(ez2Var != null ? ez2Var.a : null);
                    return vz7Var;
                }
                mz7 mz7VarC = ((ts5) objL).c();
                if (mz7VarC != null) {
                    if (mz7VarC.d(po2Var, 7)) {
                        break;
                    }
                    boolean zD = mz7VarC.d(po2Var, 3);
                    Object objL3 = e76Var.L();
                    if (objL3 instanceof x66) {
                        thB = ((x66) objL3).b();
                    } else {
                        ez2 ez2Var2 = objL3 instanceof ez2 ? (ez2) objL3 : null;
                        if (ez2Var2 != null) {
                            thB = ez2Var2.a;
                        }
                    }
                    po2Var.m(thB);
                    if (zD) {
                        break;
                    }
                    return vz7Var;
                }
                e76Var.a0((u66) objL);
                this = e76Var;
            }
        }
        return po2Var;
    }

    public final int b0(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof qj4;
        long j = b;
        if (!z) {
            e76 e76Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof js5)) {
                return 0;
            }
            mz7 mz7Var = ((js5) obj2).a;
            do {
                e76 e76Var2 = e76Var;
                unsafe = k40.a;
                Object obj3 = obj2;
                boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(e76Var2, b, obj3, mz7Var);
                e76Var = e76Var2;
                obj2 = obj3;
                if (zCompareAndSwapObject) {
                    e76Var.Y();
                    return 1;
                }
            } while (unsafe.getObjectVolatile(e76Var, j) == obj2);
            return -1;
        }
        if (((qj4) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = k40.a;
            e76 e76Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(e76Var3, b, obj4, lke.g)) {
                e76Var3.Y();
                return 1;
            }
            if (unsafe2.getObjectVolatile(e76Var3, j) != obj4) {
                return -1;
            }
            this = e76Var3;
            obj = obj4;
        }
    }

    @Override // defpackage.s66
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(A(), null, this);
        }
        y(cancellationException);
    }

    public final Object e0(Object obj, Object obj2) {
        if (!(obj instanceof ts5)) {
            return lke.a;
        }
        if ((!(obj instanceof qj4) && !(obj instanceof u66)) || (obj instanceof po2) || (obj2 instanceof ez2)) {
            e76 e76Var = this;
            ts5 ts5Var = (ts5) obj;
            mz7 mz7VarK = e76Var.K(ts5Var);
            if (mz7VarK == null) {
                return lke.c;
            }
            x66 x66Var = ts5Var instanceof x66 ? (x66) ts5Var : null;
            if (x66Var == null) {
                x66Var = new x66(mz7VarK, null);
            }
            x66 x66Var2 = x66Var;
            synchronized (x66Var2) {
                if (x66Var2.e()) {
                    return lke.a;
                }
                k40.a.putIntVolatile(x66Var2, x66.c, 1);
                if (x66Var2 != ts5Var) {
                    while (true) {
                        Unsafe unsafe = k40.a;
                        long j = b;
                        e76 e76Var2 = e76Var;
                        e76Var = e76Var2;
                        if (unsafe.compareAndSwapObject(e76Var2, j, ts5Var, x66Var2)) {
                            break;
                        }
                        if (unsafe.getObjectVolatile(e76Var, j) != ts5Var) {
                            return lke.c;
                        }
                    }
                }
                boolean zD = x66Var2.d();
                ez2 ez2Var = obj2 instanceof ez2 ? (ez2) obj2 : null;
                if (ez2Var != null) {
                    x66Var2.a(ez2Var.a);
                }
                Throwable thB = zD ? null : x66Var2.b();
                if (thB != null) {
                    e76Var.W(mz7VarK, thB);
                }
                po2 po2VarV = V(mz7VarK);
                if (po2VarV != null && e76Var.f0(x66Var2, po2VarV, obj2)) {
                    return lke.b;
                }
                mz7VarK.d(new hq6(2), 2);
                po2 po2VarV2 = V(mz7VarK);
                return (po2VarV2 == null || !e76Var.f0(x66Var2, po2VarV2, obj2)) ? e76Var.E(x66Var2, obj2) : lke.b;
            }
        }
        ts5 ts5Var2 = (ts5) obj;
        Object us5Var = obj2 instanceof ts5 ? new us5((ts5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = k40.a;
            long j2 = b;
            e76 e76Var3 = this;
            if (unsafe2.compareAndSwapObject(e76Var3, j2, ts5Var2, us5Var)) {
                e76Var3.X(obj2);
                e76Var3.C(ts5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(e76Var3, j2) != ts5Var2) {
                return lke.c;
            }
            this = e76Var3;
        }
    }

    public final boolean f0(x66 x66Var, po2 po2Var, Object obj) {
        while (xce.k(po2Var.e, false, new w66(this, x66Var, po2Var, obj)) == vz7.a) {
            po2Var = V(po2Var);
            if (po2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.ne3
    public final Object fold(Object obj, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var) {
        return q75Var.invoke(obj, this);
    }

    @Override // defpackage.ne3
    public final le3 get(me3 me3Var) {
        return nye.o(this, me3Var);
    }

    @Override // defpackage.s66
    public final CancellationException getCancellationException() {
        Object objL = L();
        if (!(objL instanceof x66)) {
            if (!(objL instanceof ts5)) {
                return objL instanceof ez2 ? d0(this, ((ez2) objL).a) : new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            lo3.f(this, "Job is still new or active: ");
            return null;
        }
        Throwable thB = ((x66) objL).b();
        if (thB == null) {
            lo3.f(this, "Job is still new or active: ");
            return null;
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
        return cancellationException == null ? new JobCancellationException(strConcat, thB, this) : cancellationException;
    }

    @Override // defpackage.s66
    public final ica getChildren() {
        return new ft2(new a76(null, this), 2);
    }

    public Object getCompleted() {
        return F();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object objL = L();
        if (objL instanceof ts5) {
            in3.j("This job has not completed yet");
            return null;
        }
        ez2 ez2Var = objL instanceof ez2 ? (ez2) objL : null;
        if (ez2Var != null) {
            return ez2Var.a;
        }
        return null;
    }

    @Override // defpackage.le3
    public final me3 getKey() {
        return iue.f;
    }

    public n9a getOnAwait() {
        return I();
    }

    @Override // defpackage.s66
    public final m9a getOnJoin() {
        iub.c(3, d76.a);
        return new e96(this);
    }

    @Override // defpackage.s66
    public final w54 invokeOnCompletion(boolean z, boolean z2, Function1 function1) {
        return P(z2, z ? new k26(function1) : new l26(function1));
    }

    @Override // defpackage.s66
    public boolean isActive() {
        Object objL = L();
        return (objL instanceof ts5) && ((ts5) objL).isActive();
    }

    @Override // defpackage.s66
    public final boolean isCancelled() {
        Object objL = L();
        if (objL instanceof ez2) {
            return true;
        }
        return (objL instanceof x66) && ((x66) objL).d();
    }

    @Override // defpackage.s66
    public final Object join(kotlin.coroutines.Continuation<Object> lc3Var) {
        Object objL;
        kxb kxbVar;
        do {
            objL = L();
            boolean z = objL instanceof ts5;
            kxbVar = kxb.a;
            if (!z) {
                xce.h(lc3Var.getContext());
                return kxbVar;
            }
        } while (b0(objL) < 0);
        oh1 oh1Var = new oh1(1, pia.c(lc3Var));
        oh1Var.u();
        oh1Var.x(new kh1(xce.k(this, true, new oe9(oh1Var)), 2));
        Object objS = oh1Var.s();
        af3 af3Var = af3.a;
        if (objS != af3Var) {
            objS = kxbVar;
        }
        return objS == af3Var ? objS : kxbVar;
    }

    @Override // defpackage.ne3
    public final kotlin.coroutines.CoroutineContext minusKey(me3 me3Var) {
        return nye.A(this, me3Var);
    }

    @Override // defpackage.ne3
    public final kotlin.coroutines.CoroutineContext plus(kotlin.coroutines.CoroutineContext ne3Var) {
        return nye.C(this, ne3Var);
    }

    @Override // defpackage.s66
    public final boolean start() {
        int iB0;
        do {
            iB0 = b0(L());
            if (iB0 == 0) {
                return false;
            }
        } while (iB0 != 1);
        return true;
    }

    public final String toString() {
        return (U() + '{' + c0(L()) + '}') + '@' + fn3.h(this);
    }

    public void v(Object obj) {
        q(obj);
    }

    public final Object w(kotlin.coroutines.Continuation<Object> lc3Var) {
        Object objL;
        do {
            objL = L();
            if (!(objL instanceof ts5)) {
                if (objL instanceof ez2) {
                    throw ((ez2) objL).a;
                }
                return lke.e(objL);
            }
        } while (b0(objL) < 0);
        v66 v66Var = new v66(pia.c(lc3Var), this);
        v66Var.u();
        v66Var.x(new kh1(xce.k(this, true, new ne9(v66Var)), 2));
        return v66Var.s();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a A[PHI: r0
  0x003a: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:37:0x0079, B:35:0x006f, B:36:0x0073), top: B:85:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062 A[Catch: all -> 0x005f, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:37:0x0079, B:35:0x006f, B:36:0x0073), top: B:85:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006f A[Catch: all -> 0x005f, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:37:0x0079, B:35:0x006f, B:36:0x0073), top: B:85:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cb A[LOOP:2: B:56:0x00b2->B:63:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:85:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x003e, please report this as an issue */
    public final boolean x(Object obj) {
        e76 e76Var;
        Throwable thD;
        Object objL;
        Throwable thB;
        bf bfVar;
        Object objE0;
        ts5 ts5Var;
        mz7 mz7VarK;
        x66 x66Var;
        Unsafe unsafe;
        long j;
        Object objE1 = lke.a;
        if (J()) {
            do {
                Object objL2 = L();
                if (!(objL2 instanceof ts5) || ((objL2 instanceof x66) && ((x66) objL2).e())) {
                    objE1 = lke.a;
                    break;
                }
                objE1 = e0(objL2, new ez2(D(obj), false));
            } while (objE1 == lke.c);
            if (objE1 != lke.b) {
                if (objE1 == lke.a) {
                    thD = null;
                    loop1: while (true) {
                        objL = this.L();
                        if (objL instanceof x66) {
                            if (objL instanceof ts5) {
                                if (thD == null) {
                                    thD = this.D(obj);
                                }
                                ts5Var = (ts5) objL;
                                if (ts5Var.isActive()) {
                                    mz7VarK = this.K(ts5Var);
                                    if (mz7VarK == null) {
                                        e76Var = this;
                                    } else {
                                        x66Var = new x66(mz7VarK, thD);
                                        while (true) {
                                            unsafe = k40.a;
                                            j = b;
                                            e76Var = this;
                                            if (unsafe.compareAndSwapObject(e76Var, j, ts5Var, x66Var)) {
                                                e76Var.W(mz7VarK, thD);
                                                objE0 = lke.a;
                                            } else if (unsafe.getObjectVolatile(e76Var, j) != ts5Var) {
                                                this = e76Var;
                                            }
                                        }
                                    }
                                    this = e76Var;
                                } else {
                                    e76Var = this;
                                    objE0 = e76Var.e0(objL, new ez2(thD, false));
                                    if (objE0 != lke.a) {
                                        lo3.f(objL, "Cannot happen in ");
                                        return false;
                                    }
                                    if (objE0 != lke.c) {
                                        this = e76Var;
                                    }
                                }
                            } else {
                                e76Var = this;
                                objE0 = lke.d;
                            }
                            objE1 = objE0;
                            break;
                        }
                        synchronized (objL) {
                            if (k40.a.getObjectVolatile((x66) objL, x66.b) == lke.e) {
                                bfVar = lke.d;
                            } else {
                                boolean zD = ((x66) objL).d();
                                if (obj == null || !zD) {
                                    if (thD == null) {
                                        thD = this.D(obj);
                                    }
                                    ((x66) objL).a(thD);
                                }
                                thB = zD ? null : ((x66) objL).b();
                                if (thB != null) {
                                    this.W(((x66) objL).a, thB);
                                }
                                bfVar = lke.a;
                            }
                        }
                        e76Var = this;
                        objE1 = bfVar;
                        break;
                    }
                }
                e76Var = this;
                if (objE1 != lke.a && objE1 != lke.b) {
                    if (objE1 == lke.d) {
                        return false;
                    }
                    e76Var.q(objE1);
                    return true;
                }
            }
        } else {
            if (objE1 == lke.a) {
                thD = null;
                loop1: while (true) {
                    objL = this.L();
                    if (objL instanceof x66) {
                        if (objL instanceof ts5) {
                            if (thD == null) {
                                thD = this.D(obj);
                            }
                            ts5Var = (ts5) objL;
                            if (ts5Var.isActive()) {
                                mz7VarK = this.K(ts5Var);
                                if (mz7VarK == null) {
                                    e76Var = this;
                                } else {
                                    x66Var = new x66(mz7VarK, thD);
                                    while (true) {
                                        unsafe = k40.a;
                                        j = b;
                                        e76Var = this;
                                        if (unsafe.compareAndSwapObject(e76Var, j, ts5Var, x66Var)) {
                                            e76Var.W(mz7VarK, thD);
                                            objE0 = lke.a;
                                        } else if (unsafe.getObjectVolatile(e76Var, j) != ts5Var) {
                                            this = e76Var;
                                        }
                                    }
                                }
                                this = e76Var;
                            } else {
                                e76Var = this;
                                objE0 = e76Var.e0(objL, new ez2(thD, false));
                                if (objE0 != lke.a) {
                                    lo3.f(objL, "Cannot happen in ");
                                    return false;
                                }
                                if (objE0 != lke.c) {
                                    this = e76Var;
                                }
                            }
                        } else {
                            e76Var = this;
                            objE0 = lke.d;
                        }
                        objE1 = objE0;
                        break;
                    }
                    synchronized (objL) {
                        if (k40.a.getObjectVolatile((x66) objL, x66.b) == lke.e) {
                            bfVar = lke.d;
                        } else {
                            boolean zD2 = ((x66) objL).d();
                            if (obj == null) {
                                if (thD == null) {
                                    thD = this.D(obj);
                                }
                                ((x66) objL).a(thD);
                            } else {
                                if (thD == null) {
                                    thD = this.D(obj);
                                }
                                ((x66) objL).a(thD);
                            }
                            if (zD2) {
                            }
                            if (thB != null) {
                                this.W(((x66) objL).a, thB);
                            }
                            bfVar = lke.a;
                        }
                        e76Var = this;
                        objE1 = bfVar;
                        break;
                    }
                }
            }
            e76Var = this;
            if (objE1 != lke.a) {
                if (objE1 == lke.d) {
                    return false;
                }
                e76Var.q(objE1);
                return true;
            }
        }
        return true;
    }

    public void y(Throwable th) {
        x(th);
    }

    public final boolean z(Throwable th) {
        if (R()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        oo2 oo2Var = (oo2) k40.a.getObjectVolatile(this, a);
        if (oo2Var == null || oo2Var == vz7.a) {
            return z;
        }
        return oo2Var.b(th) || z;
    }

    @Override // defpackage.s66
    public final w54 invokeOnCompletion(Function1 function1) {
        return P(true, new l26(function1));
    }

    public void Y() {
    }

    public void N(CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }

    public void X(Object obj) {
    }

    public void q(Object obj) {
    }
}
