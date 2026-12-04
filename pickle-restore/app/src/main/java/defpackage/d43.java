package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d43 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = k40.a;
        a = unsafe.objectFieldOffset(d43.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(d43.class.getDeclaredField("_prev$volatile"));
    }

    public d43(y8a y8aVar) {
        this._prev$volatile = y8aVar;
    }

    public final void a() {
        k40.a.putObjectVolatile(this, b, (Object) null);
    }

    public final d43 c() {
        Object objectVolatile = k40.a.getObjectVolatile(this, a);
        if (objectVolatile == pae.a) {
            return null;
        }
        return (d43) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        d43 d43Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = k40.a;
            long j = b;
            d43 d43Var2 = (d43) unsafe2.getObjectVolatile(this, j);
            while (d43Var2 != null && d43Var2.d()) {
                d43Var2 = (d43) k40.a.getObjectVolatile(d43Var2, j);
            }
            d43 d43VarC = c();
            d43VarC.getClass();
            do {
                d43Var = d43VarC;
                if (!d43Var.d()) {
                    break;
                } else {
                    d43VarC = d43Var.c();
                }
            } while (d43VarC != null);
            while (true) {
                Object objectVolatile = k40.a.getObjectVolatile(d43Var, j);
                d43 d43Var3 = ((d43) objectVolatile) == null ? null : d43Var2;
                while (true) {
                    unsafe = k40.a;
                    if (unsafe.compareAndSwapObject(d43Var, b, objectVolatile, d43Var3)) {
                        break;
                    } else if (unsafe.getObjectVolatile(d43Var, j) != objectVolatile) {
                    }
                }
            }
            if (d43Var2 != null) {
                unsafe.putObjectVolatile(d43Var2, a, d43Var);
            }
            if (!d43Var.d() || d43Var.c() == null) {
                if (d43Var2 == null || !d43Var2.d()) {
                    return;
                }
            }
        }
    }
}
