package defpackage;

import java.util.ArrayList;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class x66 implements ts5 {
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    public static final /* synthetic */ long d;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;
    public final mz7 a;

    static {
        Unsafe unsafe = k40.a;
        c = unsafe.objectFieldOffset(x66.class.getDeclaredField("_isCompleting$volatile"));
        d = unsafe.objectFieldOffset(x66.class.getDeclaredField("_rootCause$volatile"));
        b = unsafe.objectFieldOffset(x66.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public x66(mz7 mz7Var, Throwable th) {
        this.a = mz7Var;
        this._rootCause$volatile = th;
    }

    public final void a(Throwable th) {
        Throwable thB = b();
        if (thB == null) {
            k40.a.putObjectVolatile(this, d, th);
            return;
        }
        if (th == thB) {
            return;
        }
        Unsafe unsafe = k40.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            unsafe.putObjectVolatile(this, j, th);
            return;
        }
        if (!(objectVolatile instanceof Throwable)) {
            if (objectVolatile instanceof ArrayList) {
                ((ArrayList) objectVolatile).add(th);
                return;
            } else {
                lo3.f(objectVolatile, "State is ");
                return;
            }
        }
        if (th == objectVolatile) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(objectVolatile);
        arrayList.add(th);
        unsafe.putObjectVolatile(this, j, arrayList);
    }

    public final Throwable b() {
        return (Throwable) k40.a.getObjectVolatile(this, d);
    }

    @Override // defpackage.ts5
    public final mz7 c() {
        return this.a;
    }

    public final boolean d() {
        return b() != null;
    }

    public final boolean e() {
        return k40.a.getIntVolatile(this, c) == 1;
    }

    public final ArrayList f(Throwable th) {
        ArrayList arrayList;
        Unsafe unsafe = k40.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            arrayList = new ArrayList(4);
        } else if (objectVolatile instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(objectVolatile);
            arrayList = arrayList2;
        } else {
            if (!(objectVolatile instanceof ArrayList)) {
                lo3.f(objectVolatile, "State is ");
                return null;
            }
            arrayList = (ArrayList) objectVolatile;
        }
        Throwable thB = b();
        if (thB != null) {
            arrayList.add(0, thB);
        }
        if (th != null && !th.equals(thB)) {
            arrayList.add(th);
        }
        unsafe.putObjectVolatile(this, j, lke.e);
        return arrayList;
    }

    @Override // defpackage.ts5
    public final boolean isActive() {
        return b() == null;
    }

    public final String toString() {
        return "Finishing[cancelling=" + d() + ", completing=" + e() + ", rootCause=" + b() + ", exceptions=" + k40.a.getObjectVolatile(this, b) + ", list=" + this.a + ']';
    }
}
