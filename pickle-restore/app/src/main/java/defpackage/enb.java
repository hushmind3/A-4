package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class enb {
    public Object a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;

    static {
        je3.t(0, 1, 2, 3, 4);
        m1c.C(5);
        m1c.C(6);
    }

    public enb() {
        kc kcVar = kc.c;
    }

    public final long a(int i, int i2) {
        ic icVarA = kc.c.a(i);
        if (icVarA.a != -1) {
            return icVarA.e[i2];
        }
        return -9223372036854775807L;
    }

    public final int b(long j) {
        ic icVarA;
        int i;
        kc kcVar = kc.c;
        long j2 = this.d;
        int i2 = kcVar.a;
        if (j != Long.MIN_VALUE && (j2 == -9223372036854775807L || j < j2)) {
            int i3 = 0;
            while (i3 < i2) {
                kcVar.a(i3).getClass();
                kcVar.a(i3).getClass();
                if (0 > j && ((i = (icVarA = kcVar.a(i3)).a) == -1 || icVarA.a(-1) < i)) {
                    break;
                }
                i3++;
            }
            if (i3 < i2) {
                if (j2 != -9223372036854775807L) {
                    kcVar.a(i3).getClass();
                    if (0 <= j2) {
                    }
                }
                return i3;
            }
        }
        return -1;
    }

    public final int c(long j) {
        kc kcVar = kc.c;
        int i = kcVar.a;
        int i2 = i - 1;
        if (i2 == i - 1) {
            kcVar.a(i2).getClass();
        }
        while (i2 >= 0 && j != Long.MIN_VALUE) {
            kcVar.a(i2).getClass();
            if (j >= 0) {
                break;
            }
            i2--;
        }
        if (i2 >= 0) {
            ic icVarA = kcVar.a(i2);
            int i3 = icVarA.a;
            if (i3 != -1) {
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = icVarA.d[i4];
                    if (i5 != 0 && i5 != 1) {
                    }
                }
            }
            return i2;
        }
        return -1;
    }

    public final long d(int i) {
        kc.c.a(i).getClass();
        return 0L;
    }

    public final int e(int i) {
        return kc.c.a(i).a(-1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !enb.class.equals(obj.getClass())) {
            return false;
        }
        enb enbVar = (enb) obj;
        if (!Objects.equals(this.a, enbVar.a) || !Objects.equals(this.b, enbVar.b) || this.c != enbVar.c || this.d != enbVar.d || this.e != enbVar.e || this.f != enbVar.f) {
            return false;
        }
        kc kcVar = kc.c;
        return kcVar.equals(kcVar);
    }

    public final boolean f(int i) {
        kc kcVar = kc.c;
        int i2 = kcVar.a;
        if (i != i2 - 1 || i != i2 - 1) {
            return false;
        }
        kcVar.a(i).getClass();
        return false;
    }

    public final boolean g(int i) {
        kc.c.a(i).getClass();
        return false;
    }

    public final void h(Object obj, Object obj2, int i, long j, long j2, boolean z) {
        kc kcVar = kc.c;
        this.a = obj;
        this.b = obj2;
        this.c = i;
        this.d = j;
        this.e = j2;
        this.f = z;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
        long j = this.d;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        return kc.c.hashCode() + ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31);
    }
}
