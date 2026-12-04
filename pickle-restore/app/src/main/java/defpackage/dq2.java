package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class dq2 implements ha6, up2 {
    public static final Map b;
    public final Class a;

    static {
        List listK = at2.k(b75.class, Function1.class, q75.class, Function3.class, s75.class, t75.class, u75.class, v75.class, w75.class, x75.class, c75.class, d75.class, e75.class, f75.class, g75.class, h75.class, i75.class, j75.class, k75.class, l75.class, n75.class, o75.class, p75.class);
        ArrayList arrayList = new ArrayList(at2.e(listK, 10));
        int i = 0;
        for (Object obj : listK) {
            int i2 = i + 1;
            if (i < 0) {
                at2.p();
                throw null;
            }
            arrayList.add(new vb8((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = bb7.r(arrayList);
    }

    public dq2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // defpackage.up2
    public final Class e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof dq2) && sde.f(this).equals(sde.f((ha6) obj));
    }

    public final String f() {
        String strB;
        Class cls = this.a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strB2 = kpe.b(cls.getName());
            return strB2 == null ? cls.getCanonicalName() : strB2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (strB = kpe.b(componentType.getName())) != null) {
            strConcat = strB.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final String g() {
        String strG;
        Class cls = this.a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strG2 = kpe.g(cls.getName());
                return strG2 == null ? cls.getSimpleName() : strG2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strG = kpe.g(componentType.getName())) != null) {
                strConcat = strG.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return d4b.g0(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return d4b.f0('$', simpleName, simpleName);
        }
        return d4b.g0(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean h(Object obj) {
        Class clsF = this.a;
        clsF.getClass();
        Map map = b;
        map.getClass();
        Integer num = (Integer) map.get(clsF);
        if (num != null) {
            return iub.f(num.intValue(), obj);
        }
        if (clsF.isPrimitive()) {
            clsF = sde.f(j89.a(clsF));
        }
        return clsF.isInstance(obj);
    }

    public final int hashCode() {
        return sde.f(this).hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
