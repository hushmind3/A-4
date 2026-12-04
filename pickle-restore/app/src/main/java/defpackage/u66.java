package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u66 extends p27 implements w54, ts5 {
    public e76 d;

    @Override // defpackage.w54
    public final void a() {
        u66 u66Var;
        Unsafe unsafe;
        long j;
        e76 e76VarK = k();
        while (true) {
            Object objL = e76VarK.L();
            if (objL instanceof u66) {
                if (objL != this) {
                    return;
                }
                do {
                    unsafe = k40.a;
                    j = e76.b;
                    if (unsafe.compareAndSwapObject(e76VarK, j, objL, lke.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(e76VarK, j) == objL);
            } else {
                if (!(objL instanceof ts5) || ((ts5) objL).c() == null) {
                    return;
                }
                while (true) {
                    Object objG = this.g();
                    if (objG instanceof xa9) {
                        return;
                    }
                    if (objG == this) {
                        return;
                    }
                    objG.getClass();
                    p27 p27Var = (p27) objG;
                    Unsafe unsafe2 = k40.a;
                    long j2 = p27.c;
                    xa9 xa9Var = (xa9) unsafe2.getObjectVolatile(p27Var, j2);
                    if (xa9Var == null) {
                        xa9Var = new xa9(p27Var);
                        unsafe2.putObjectVolatile(p27Var, j2, xa9Var);
                    }
                    xa9 xa9Var2 = xa9Var;
                    while (true) {
                        Unsafe unsafe3 = k40.a;
                        long j3 = p27.a;
                        u66Var = this;
                        if (unsafe3.compareAndSwapObject(u66Var, j3, objG, xa9Var2)) {
                            p27Var.e();
                            return;
                        } else if (unsafe3.getObjectVolatile(u66Var, j3) != objG) {
                            break;
                        } else {
                            this = u66Var;
                        }
                    }
                    this = u66Var;
                }
            }
        }
    }

    @Override // defpackage.ts5
    public final mz7 c() {
        return null;
    }

    public s66 getParent() {
        return k();
    }

    @Override // defpackage.ts5
    public final boolean isActive() {
        return true;
    }

    public final e76 k() {
        e76 e76Var = this.d;
        if (e76Var != null) {
            return e76Var;
        }
        x16.j("job");
        throw null;
    }

    public abstract boolean l();

    public abstract void m(Throwable th);

    @Override // defpackage.p27
    public final String toString() {
        return getClass().getSimpleName() + '@' + fn3.h(this) + "[job@" + fn3.h(k()) + ']';
    }
}
