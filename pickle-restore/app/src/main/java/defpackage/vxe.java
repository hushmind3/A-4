package defpackage;

import android.os.Bundle;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vxe {
    public static final wn6 a = new wn6(8);
    public static final ys6 b;
    public static final fu6 c;

    static {
        int i = 8;
        b = new ys6(i);
        c = new fu6(i);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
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
    public static final void a(androidx.compose.runtime.ProvidedValue<?> value, kotlin.jvm.functions.Function2<? super Composer, ? super Integer, ?> content, Composer composer, int changed) {
        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(value, (kotlin.jvm.functions.Function2) content, composer, changed);
    }

    public static final void b(androidx.compose.runtime.ProvidedValue<?>[] values, kotlin.jvm.functions.Function2<? super Composer, ? super Integer, ?> content, Composer composer, int changed) {
        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(values, (kotlin.jvm.functions.Function2) content, composer, changed);
    }

    public static final long c(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final es9 d(tf3 tf3Var) {
        es9 es9Var;
        os9 os9Var = (os9) tf3Var.a(a);
        Bundle bundle = null;
        if (os9Var == null) {
            in3.n("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        q8c q8cVar = (q8c) tf3Var.a(b);
        if (q8cVar == null) {
            in3.n("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) tf3Var.a(c);
        String str = (String) tf3Var.a(zl3.g);
        if (str == null) {
            in3.n("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        ks9 ks9VarB = os9Var.getSavedStateRegistry().b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        hs9 hs9Var = ks9VarB instanceof hs9 ? (hs9) ks9VarB : null;
        if (hs9Var == null) {
            in3.j("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = f(q8cVar).a;
        es9 es9Var2 = (es9) linkedHashMap.get(str);
        if (es9Var2 != null) {
            return es9Var2;
        }
        hs9Var.b();
        Bundle bundle3 = hs9Var.c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = kde.b((vb8[]) Arrays.copyOf(new vb8[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                hs9Var.c = null;
            }
            bundle = bundle4;
        }
        if (bundle != null) {
            bundle2 = bundle;
        }
        if (bundle2 == null) {
            es9Var = new es9();
        } else {
            ClassLoader classLoader = es9.class.getClassLoader();
            classLoader.getClass();
            bundle2.setClassLoader(classLoader);
            y87 y87Var = new y87(bundle2.size());
            for (String str2 : bundle2.keySet()) {
                str2.getClass();
                y87Var.put(str2, bundle2.get(str2));
            }
            es9Var = new es9(y87Var.b());
        }
        linkedHashMap.put(str, es9Var);
        return es9Var;
    }

    public static final void e(os9 os9Var) {
        ym6 ym6Var = ((tn6) os9Var.getLifecycle()).d;
        if (ym6Var != ym6.b && ym6Var != ym6.c) {
            in3.n("Failed requirement.");
        } else if (os9Var.getSavedStateRegistry().b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            hs9 hs9Var = new hs9(os9Var.getSavedStateRegistry(), (q8c) os9Var);
            os9Var.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", hs9Var);
            os9Var.getLifecycle().a(new p69(hs9Var, 5));
        }
    }

    public static final is9 f(q8c q8cVar) {
        zl3 zl3VarK = z86.k(q8cVar, new hu3(1), 4);
        return (is9) ((ft7) zl3VarK.b).y(j89.a(is9.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v10, types: [vj4] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    public static boolean g(String str, Set set, Set set2, boolean z) {
        int iIntValue;
        int length;
        Object arrayList;
        int[] array = str.codePoints().toArray();
        array.getClass();
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            int[] array2 = ((String) it.next()).codePoints().toArray();
            array2.getClass();
            if (array.length > array2.length) {
                int length2 = array2.length;
                if (length2 < 0) {
                    in3.m(xf6.f(length2, "Requested element count ", " is less than zero."));
                    return false;
                }
                if (length2 == 0) {
                    arrayList = vj4.a;
                } else {
                    int length3 = array.length;
                    if (length2 >= length3) {
                        arrayList = kotlin.collections.ArraysKt.toList(array);
                    } else if (length2 == 1) {
                        arrayList = at2.j(Integer.valueOf(array[length3 - 1]));
                    } else {
                        arrayList = new ArrayList(length2);
                        for (int i = length3 - length2; i < length3; i++) {
                            arrayList.add(Integer.valueOf(array[i]));
                        }
                    }
                }
                if (arrayList.equals(kotlin.collections.ArraysKt.toList(array2))) {
                    int length4 = array.length - array2.length;
                    d3d.b(length4, array.length);
                    array = Arrays.copyOfRange(array, 0, length4);
                    array.getClass();
                }
            }
        }
        if (z) {
            iIntValue = ((Number) kt7.g.getValue()).intValue();
            length = array.length;
        } else {
            iIntValue = ((Number) kt7.g.getValue()).intValue();
            length = array.length - 1;
        }
        int iMin = Math.min(iIntValue, length);
        if (1 <= iMin) {
            int i2 = 1;
            while (true) {
                int length5 = array.length - i2;
                if (set.contains(new String(array, length5, array.length - length5))) {
                    return true;
                }
                if (i2 == iMin) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }
}
