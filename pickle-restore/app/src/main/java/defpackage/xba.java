package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public class xba {
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicLongFieldUpdater d;
    public static final /* synthetic */ AtomicIntegerFieldUpdater e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public static final /* synthetic */ long h;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final int a;
    public final k11 b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = k40.a;
        g = unsafe.objectFieldOffset(xba.class.getDeclaredField("head$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(xba.class, "deqIdx$volatile");
        h = unsafe.objectFieldOffset(xba.class.getDeclaredField("tail$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(xba.class, "enqIdx$volatile");
        e = AtomicIntegerFieldUpdater.newUpdater(xba.class, "_availablePermits$volatile");
        f = unsafe.objectFieldOffset(xba.class.getDeclaredField("_availablePermits$volatile"));
    }

    public xba(int i) {
        this.a = i;
        if (i <= 0) {
            in3.m(by8.j(i, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i < 0) {
            in3.m(by8.j(i, "The number of acquired permits should be in 0.."));
            throw null;
        }
        aca acaVar = new aca(0L, null, 2);
        this.head$volatile = acaVar;
        this.tail$volatile = acaVar;
        this._availablePermits$volatile = i;
        this.b = new k11(this, 24);
    }

    public final Object b(mc3 mc3Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i;
        do {
            atomicIntegerFieldUpdater = e;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i = this.a;
        } while (andDecrement > i);
        kxb kxbVar = kxb.a;
        if (andDecrement <= 0) {
            oh1 oh1VarC = gge.c(pia.c(mc3Var));
            try {
                if (!c(oh1VarC)) {
                    while (true) {
                        int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                        if (andDecrement2 <= i) {
                            if (andDecrement2 > 0) {
                                oh1VarC.k(kxbVar, this.b);
                                break;
                            }
                            if (c(oh1VarC)) {
                                break;
                            }
                        }
                    }
                }
                Object objS = oh1VarC.s();
                af3 af3Var = af3.a;
                if (objS != af3Var) {
                    objS = kxbVar;
                }
                if (objS == af3Var) {
                    return objS;
                }
            } catch (Throwable th) {
                oh1VarC.B();
                throw th;
            }
        }
        return kxbVar;
    }

    public final boolean c(vac vacVar) {
        Object objB;
        Unsafe unsafe;
        xba xbaVar = this;
        Unsafe unsafe2 = k40.a;
        long j = h;
        aca acaVar = (aca) unsafe2.getObjectVolatile(xbaVar, j);
        long andIncrement = d.getAndIncrement(xbaVar);
        vba vbaVar = vba.a;
        long j2 = andIncrement / ((long) zba.f);
        loop0: while (true) {
            objB = pae.b(acaVar, j2, vbaVar);
            if (cad.i(objB)) {
                break;
            }
            y8a y8aVarH = cad.h(objB);
            while (true) {
                y8a y8aVar = (y8a) k40.a.getObjectVolatile(xbaVar, j);
                if (y8aVar.d >= y8aVarH.d) {
                    xbaVar = this;
                    break loop0;
                }
                if (!y8aVarH.j()) {
                    break;
                }
                do {
                    unsafe = k40.a;
                    xbaVar = this;
                    if (unsafe.compareAndSwapObject(xbaVar, h, y8aVar, y8aVarH)) {
                        if (!y8aVar.f()) {
                            break loop0;
                        }
                        y8aVar.e();
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(xbaVar, j) == y8aVar);
                if (y8aVarH.f()) {
                    y8aVarH.e();
                }
            }
            xbaVar = this;
        }
        aca acaVar2 = (aca) cad.h(objB);
        AtomicReferenceArray atomicReferenceArray = acaVar2.g;
        int i = (int) (andIncrement % ((long) zba.f));
        while (!atomicReferenceArray.compareAndSet(i, null, vacVar)) {
            if (atomicReferenceArray.get(i) != null) {
                bf bfVar = zba.b;
                bf bfVar2 = zba.c;
                while (!atomicReferenceArray.compareAndSet(i, bfVar, bfVar2)) {
                    if (atomicReferenceArray.get(i) != bfVar) {
                        return false;
                    }
                }
                ((nh1) vacVar).k(kxb.a, xbaVar.b);
                return true;
            }
        }
        vacVar.a(acaVar2, i);
        return true;
    }

    public final void d() {
        Unsafe unsafe;
        long j;
        int intVolatile;
        int i;
        Object objB;
        boolean z;
        Unsafe unsafe2;
        do {
            int andIncrement = e.getAndIncrement(this);
            int i2 = this.a;
            if (andIncrement >= i2) {
                do {
                    unsafe = k40.a;
                    j = f;
                    intVolatile = unsafe.getIntVolatile(this, j);
                    i = this.a;
                    if (intVolatile <= i) {
                        break;
                    }
                } while (!unsafe.compareAndSwapInt(this, j, intVolatile, i));
                aw7.f(i2, "The number of released permits cannot be greater than ");
                return;
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe3 = k40.a;
            long j2 = g;
            aca acaVar = (aca) unsafe3.getObjectVolatile(this, j2);
            long andIncrement2 = c.getAndIncrement(this);
            long j3 = andIncrement2 / ((long) zba.f);
            wba wbaVar = wba.a;
            while (true) {
                objB = pae.b(acaVar, j3, wbaVar);
                if (!cad.i(objB)) {
                    y8a y8aVarH = cad.h(objB);
                    while (true) {
                        y8a y8aVar = (y8a) k40.a.getObjectVolatile(this, j2);
                        if (y8aVar.d >= y8aVarH.d) {
                            break;
                        }
                        if (!y8aVarH.j()) {
                            break;
                        }
                        do {
                            unsafe2 = k40.a;
                            if (unsafe2.compareAndSwapObject(this, g, y8aVar, y8aVarH)) {
                                if (!y8aVar.f()) {
                                    break;
                                }
                                y8aVar.e();
                                break;
                            }
                        } while (unsafe2.getObjectVolatile(this, j2) == y8aVar);
                        if (y8aVarH.f()) {
                            y8aVarH.e();
                        }
                    }
                } else {
                    break;
                }
            }
            aca acaVar2 = (aca) cad.h(objB);
            AtomicReferenceArray atomicReferenceArray = acaVar2.g;
            acaVar2.a();
            z = false;
            if (acaVar2.d <= j3) {
                int i3 = (int) (andIncrement2 % ((long) zba.f));
                Object andSet = atomicReferenceArray.getAndSet(i3, zba.b);
                if (andSet == null) {
                    int i4 = zba.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= i4) {
                            bf bfVar = zba.b;
                            bf bfVar2 = zba.d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i3, bfVar, bfVar2)) {
                                    z = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i3) == bfVar);
                            z = !z;
                            break;
                        }
                        if (atomicReferenceArray.get(i3) == zba.c) {
                            z = true;
                            break;
                        }
                        i5++;
                    }
                } else if (andSet != zba.e) {
                    boolean z2 = andSet instanceof nh1;
                    kxb kxbVar = kxb.a;
                    if (z2) {
                        nh1 nh1Var = (nh1) andSet;
                        bf bfVarE = nh1Var.e(kxbVar, this.b);
                        if (bfVarE != null) {
                            nh1Var.r(bfVarE);
                            z = true;
                            break;
                            break;
                        }
                    } else if (!(andSet instanceof q9a)) {
                        lo3.f(andSet, "unexpected: ");
                        return;
                    } else if (((q9a) andSet).i(this, kxbVar) == 0) {
                        z = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z);
    }
}
