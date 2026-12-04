package com.google.protobuf;

import defpackage.aw7;
import defpackage.by8;
import defpackage.cp4;
import defpackage.d21;
import defpackage.in3;
import defpackage.ix5;
import defpackage.jyb;
import defpackage.tt9;
import defpackage.u95;
import defpackage.zl3;
import defpackage.zq9;
import defpackage.zx8;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, e> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected l unknownFields;

    public e() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = l.f;
    }

    public static void d(e eVar) throws InvalidProtocolBufferException {
        if (!i(eVar, true)) {
            throw new InvalidProtocolBufferException(new UninitializedMessageException().getMessage());
        }
    }

    public static e g(Class cls) {
        e eVar = defaultInstanceMap.get(cls);
        if (eVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                eVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                cp4.k("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (eVar != null) {
            return eVar;
        }
        try {
            e eVar2 = (e) ((e) jyb.a.allocateInstance(cls)).f(6);
            if (eVar2 != null) {
                defaultInstanceMap.put(cls, eVar2);
                return eVar2;
            }
            zq9.o();
            return null;
        } catch (InstantiationException e2) {
            d21.q(e2);
            return null;
        }
    }

    public static Object h(Method method, e eVar, Object... objArr) {
        try {
            return method.invoke(eVar, objArr);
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

    public static final boolean i(e eVar, boolean z) {
        byte bByteValue = ((Byte) eVar.f(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        zx8 zx8Var = zx8.c;
        zx8Var.getClass();
        boolean zC = zx8Var.a(eVar.getClass()).c(eVar);
        if (z) {
            eVar.f(2);
        }
        return zC;
    }

    public static ix5 m(ix5 ix5Var) {
        int size = ix5Var.size();
        return ix5Var.d(size == 0 ? 10 : size * 2);
    }

    public static void o(Class cls, e eVar) {
        eVar.l();
        defaultInstanceMap.put(cls, eVar);
    }

    @Override // com.google.protobuf.a
    public final int a(tt9 tt9Var) {
        int i;
        int i2;
        if (j()) {
            if (tt9Var == null) {
                zx8 zx8Var = zx8.c;
                zx8Var.getClass();
                i2 = zx8Var.a(getClass()).i(this);
            } else {
                i2 = tt9Var.i(this);
            }
            if (i2 >= 0) {
                return i2;
            }
            in3.j(by8.j(i2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i3 = this.memoizedSerializedSize;
        if ((i3 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i3 & Integer.MAX_VALUE;
        }
        if (tt9Var == null) {
            zx8 zx8Var2 = zx8.c;
            zx8Var2.getClass();
            i = zx8Var2.a(getClass()).i(this);
        } else {
            i = tt9Var.i(this);
        }
        p(i);
        return i;
    }

    @Override // com.google.protobuf.a
    public final void c(d dVar) {
        zx8 zx8Var = zx8.c;
        zx8Var.getClass();
        tt9 tt9VarA = zx8Var.a(getClass());
        zl3 zl3Var = dVar.a;
        if (zl3Var == null) {
            zl3Var = new zl3(dVar);
        }
        tt9VarA.g(this, zl3Var);
    }

    public final u95 e() {
        return (u95) f(5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        zx8 zx8Var = zx8.c;
        zx8Var.getClass();
        return zx8Var.a(getClass()).j(this, (e) obj);
    }

    public abstract Object f(int i);

    public final int hashCode() {
        if (j()) {
            zx8 zx8Var = zx8.c;
            zx8Var.getClass();
            return zx8Var.a(getClass()).h(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        zx8 zx8Var2 = zx8.c;
        zx8Var2.getClass();
        int iH = zx8Var2.a(getClass()).h(this);
        this.memoizedHashCode = iH;
        return iH;
    }

    public final boolean j() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void k() {
        zx8 zx8Var = zx8.c;
        zx8Var.getClass();
        zx8Var.a(getClass()).b(this);
        l();
    }

    public final void l() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final e n() {
        return (e) f(4);
    }

    public final void p(int i) {
        if (i < 0) {
            in3.j(by8.j(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final u95 q() {
        u95 u95Var = (u95) f(5);
        if (u95Var.a.equals(this)) {
            return u95Var;
        }
        u95Var.g();
        u95.h(u95Var.b, this);
        return u95Var;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = f.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        f.c(this, sb, 0);
        return sb.toString();
    }
}
