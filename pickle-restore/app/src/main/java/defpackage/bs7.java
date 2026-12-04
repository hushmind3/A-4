package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class bs7 extends xba implements zr7 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(bs7.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long j = k40.a.objectFieldOffset(bs7.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public bs7() {
        super(1);
        this.owner$volatile = doe.a;
    }

    public final boolean e() {
        return Math.max(k40.a.getIntVolatile(this, xba.f), 0) == 0;
    }

    public final Object f(kotlin.coroutines.Continuation<Object> lc3Var) {
        boolean zG = g();
        kxb kxbVar = kxb.a;
        if (!zG) {
            oh1 oh1VarC = gge.c(pia.c(lc3Var));
            try {
                as7 as7Var = new as7(this, oh1VarC);
                while (true) {
                    int andDecrement = xba.e.getAndDecrement(this);
                    if (andDecrement <= this.a) {
                        if (andDecrement > 0) {
                            as7Var.k(kxbVar, this.b);
                            break;
                        }
                        if (c(as7Var)) {
                            break;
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

    public final boolean g() {
        bs7 bs7Var;
        while (true) {
            Unsafe unsafe = k40.a;
            long j2 = xba.f;
            int intVolatile = unsafe.getIntVolatile(this, j2);
            if (intVolatile > this.a) {
                while (true) {
                    Unsafe unsafe2 = k40.a;
                    long j3 = xba.f;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j3);
                    int i2 = this.a;
                    if (intVolatile2 <= i2) {
                        bs7Var = this;
                        break;
                    }
                    bs7 bs7Var2 = this;
                    bs7Var = bs7Var2;
                    if (unsafe2.compareAndSwapInt(bs7Var2, j3, intVolatile2, i2)) {
                        break;
                    }
                    this = bs7Var;
                }
            } else {
                bs7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(bs7Var, j2, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(bs7Var, j, (Object) null);
                    return true;
                }
            }
            this = bs7Var;
        }
    }

    public final void h(Object obj) {
        while (this.e()) {
            Unsafe unsafe = k40.a;
            long j2 = j;
            Object objectVolatile = unsafe.getObjectVolatile(this, j2);
            bf bfVar = doe.a;
            if (objectVolatile != bfVar) {
                if (objectVolatile != obj && obj != null) {
                    mn5.w("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    Unsafe unsafe2 = k40.a;
                    bs7 bs7Var = this;
                    if (unsafe2.compareAndSwapObject(bs7Var, j, objectVolatile, bfVar)) {
                        bs7Var.d();
                        return;
                    } else {
                        if (unsafe2.getObjectVolatile(bs7Var, j2) != objectVolatile) {
                            this = bs7Var;
                            break;
                        }
                        this = bs7Var;
                    }
                }
            }
        }
        in3.j("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + fn3.h(this) + "[isLocked=" + e() + ",owner=" + k40.a.getObjectVolatile(this, j) + ']';
    }
}
