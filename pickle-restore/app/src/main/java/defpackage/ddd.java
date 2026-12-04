package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ddd extends ecd {
    private static final ConcurrentMap zzd = new ConcurrentHashMap();
    private int zzb;
    protected led zzc;

    public ddd() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = led.f;
    }

    public static zcd g(Class cls) {
        ConcurrentMap concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            h(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            in3.j("Default instance cannot be null.");
            return null;
        }
        if (obj instanceof zcd) {
            return (zcd) obj;
        }
        zcd zcdVar = new zcd((ddd) obj);
        return concurrentMap.replace(cls, obj, zcdVar) ? zcdVar : (zcd) concurrentMap.get(cls);
    }

    public static ddd h(Class cls) {
        ConcurrentMap concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                obj = concurrentMap.get(cls);
            } catch (ClassNotFoundException e) {
                cp4.k("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (obj == null) {
            try {
                obj = (ddd) ((ddd) ned.a.allocateInstance(cls)).c(6, null);
                if (obj == null) {
                    zq9.o();
                    return null;
                }
                concurrentMap.put(cls, obj);
            } catch (InstantiationException e2) {
                d21.q(e2);
                return null;
            }
        }
        return obj instanceof ddd ? (ddd) obj : ((zcd) obj).a;
    }

    public static void i(Class cls, ddd dddVar) {
        dddVar.n();
        zzd.put(cls, dddVar);
    }

    public static Object j(Method method, ddd dddVar, Object... objArr) {
        try {
            return method.invoke(dddVar, objArr);
        } catch (IllegalAccessException e) {
            aw7.p("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            aw7.p("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static edd k(hdd hddVar) {
        int i = ((edd) hddVar).c;
        return ((edd) hddVar).zzg(i + i);
    }

    public static final boolean o(ddd dddVar, boolean z) {
        Object objC = dddVar.c(1, null);
        if (objC != null) {
            if (objC instanceof Byte) {
                byte bByteValue = ((Byte) objC).byteValue();
                if (bByteValue != 1) {
                    if (bByteValue == 0) {
                        return false;
                    }
                }
            }
            boolean zZzl = ydd.b.a(dddVar.getClass()).zzl(dddVar);
            if (z) {
                dddVar.c(2, true == zZzl ? dddVar : null);
            }
            return zZzl;
        }
        return true;
    }

    @Override // defpackage.ecd
    public final int b(eed eedVar) {
        int iB;
        int iB2;
        if (m()) {
            if (eedVar == null) {
                iB2 = ydd.b.a(getClass()).b(this);
            } else {
                iB2 = eedVar.b(this);
            }
            if (iB2 >= 0) {
                return iB2;
            }
            in3.j(qz3.g(iB2, "serialized size must be non-negative, was ", new StringBuilder(String.valueOf(iB2).length() + 42)));
            return 0;
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        if (eedVar == null) {
            iB = ydd.b.a(getClass()).b(this);
        } else {
            iB = eedVar.b(this);
        }
        f(iB);
        return iB;
    }

    public abstract Object c(int i, ddd dddVar);

    public final ddd d() {
        return (ddd) c(4, null);
    }

    public final ycd e() {
        return (ycd) c(5, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return ydd.b.a(getClass()).g(this, (ddd) obj);
    }

    public final void f(int i) {
        if (i >= 0) {
            this.zzb = i | (this.zzb & Integer.MIN_VALUE);
        } else {
            in3.j(qz3.g(i, "serialized size must be non-negative, was ", new StringBuilder(String.valueOf(i).length() + 42)));
        }
    }

    public final int hashCode() {
        if (m()) {
            return ydd.b.a(getClass()).d(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iD = ydd.b.a(getClass()).d(this);
        this.zza = iD;
        return iD;
    }

    public final void l(gp0 gp0Var) {
        eed eedVarA = ydd.b.a(getClass());
        z76 z76Var = (z76) gp0Var.a;
        if (z76Var == null) {
            z76Var = new z76(gp0Var);
        }
        eedVarA.e(this, z76Var);
    }

    public final boolean m() {
        return this.zzb < 0;
    }

    public final void n() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = udd.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        udd.b(this, sb, 0);
        return sb.toString();
    }
}
