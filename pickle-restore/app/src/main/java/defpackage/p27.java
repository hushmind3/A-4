package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p27 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = k40.a;
        a = unsafe.objectFieldOffset(p27.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(p27.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(p27.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean d(p27 p27Var, int i) {
        p27 p27Var2;
        p27 p27Var3;
        while (true) {
            p27 p27VarI = this.i();
            if (p27VarI instanceof hq6) {
                return (((hq6) p27VarI).d & i) == 0 && p27VarI.d(p27Var, i);
            }
            Unsafe unsafe = k40.a;
            unsafe.putObjectVolatile(p27Var, b, p27VarI);
            long j = a;
            unsafe.putObjectVolatile(p27Var, j, this);
            while (true) {
                Unsafe unsafe2 = k40.a;
                p27Var2 = this;
                p27Var3 = p27Var;
                if (unsafe2.compareAndSwapObject(p27VarI, a, p27Var2, p27Var3)) {
                    p27Var3.f(p27Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(p27VarI, j) != p27Var2) {
                    break;
                }
                this = p27Var2;
                p27Var = p27Var3;
            }
            this = p27Var2;
            p27Var = p27Var3;
        }
    }

    public final p27 e() {
        while (true) {
            Unsafe unsafe = k40.a;
            long j = b;
            p27 p27Var = (p27) unsafe.getObjectVolatile(this, j);
            p27 p27Var2 = null;
            p27 p27Var3 = p27Var;
            while (true) {
                if (p27Var3 == null) {
                    aw7.a();
                    return null;
                }
                Unsafe unsafe2 = k40.a;
                long j2 = a;
                Object objectVolatile = unsafe2.getObjectVolatile(p27Var3, j2);
                if (objectVolatile == this) {
                    if (p27Var != p27Var3) {
                        while (true) {
                            Unsafe unsafe3 = k40.a;
                            p27 p27Var4 = this;
                            boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(p27Var4, b, p27Var, p27Var3);
                            p27 p27Var5 = p27Var;
                            this = p27Var4;
                            if (!zCompareAndSwapObject) {
                                if (unsafe3.getObjectVolatile(this, j) != p27Var5) {
                                    break;
                                }
                                this = this;
                                p27Var = p27Var5;
                            }
                        }
                    }
                    return p27Var3;
                }
                p27Var = p27Var;
                this = this;
                if (this.j()) {
                    return null;
                }
                if (!(objectVolatile instanceof xa9)) {
                    objectVolatile.getClass();
                    p27Var2 = p27Var3;
                    p27Var3 = (p27) objectVolatile;
                } else if (p27Var2 != null) {
                    p27 p27Var6 = ((xa9) objectVolatile).a;
                    while (true) {
                        p27 p27Var7 = p27Var3;
                        Unsafe unsafe4 = k40.a;
                        boolean zCompareAndSwapObject2 = unsafe4.compareAndSwapObject(p27Var2, a, p27Var7, p27Var6);
                        p27Var3 = p27Var7;
                        if (zCompareAndSwapObject2) {
                            p27Var3 = p27Var2;
                            p27Var2 = null;
                            break;
                        }
                        if (unsafe4.getObjectVolatile(p27Var2, j2) != p27Var3) {
                            break;
                        }
                    }
                } else {
                    if (p27Var3 == null) {
                        aw7.a();
                        return null;
                    }
                    p27Var3 = (p27) unsafe2.getObjectVolatile(p27Var3, j);
                }
            }
            this = this;
        }
    }

    public final void f(p27 p27Var) {
        p27 p27Var2;
        while (true) {
            Unsafe unsafe = k40.a;
            long j = b;
            p27 p27Var3 = (p27) unsafe.getObjectVolatile(p27Var, j);
            if (this.g() != p27Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = k40.a;
                p27Var2 = this;
                p27 p27Var4 = p27Var;
                if (unsafe2.compareAndSwapObject(p27Var4, b, p27Var3, p27Var2)) {
                    if (p27Var2.j()) {
                        p27Var4.e();
                        return;
                    }
                    return;
                } else {
                    p27Var = p27Var4;
                    if (unsafe2.getObjectVolatile(p27Var4, j) != p27Var3) {
                        break;
                    } else {
                        this = p27Var2;
                    }
                }
            }
            this = p27Var2;
        }
    }

    public final Object g() {
        return k40.a.getObjectVolatile(this, a);
    }

    public final p27 h() {
        Object objG = g();
        xa9 xa9Var = objG instanceof xa9 ? (xa9) objG : null;
        if (xa9Var != null) {
            return xa9Var.a;
        }
        objG.getClass();
        return (p27) objG;
    }

    public final p27 i() {
        p27 p27VarE = e();
        if (p27VarE != null) {
            return p27VarE;
        }
        Unsafe unsafe = k40.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            p27 p27Var = (p27) objectVolatile;
            if (!p27Var.j()) {
                return p27Var;
            }
            objectVolatile = k40.a.getObjectVolatile(p27Var, j);
        }
    }

    public boolean j() {
        return g() instanceof xa9;
    }

    public String toString() {
        return new gi6(1, 4, fn3.class, this, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;") + '@' + fn3.h(this);
    }
}
