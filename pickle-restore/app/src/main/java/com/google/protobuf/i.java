package com.google.protobuf;

import defpackage.aw5;
import defpackage.d57;
import defpackage.i41;
import defpackage.mn5;
import defpackage.rl6;
import defpackage.tt9;
import defpackage.zl3;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final Class a;
    public static final k b;
    public static final k c;
    public static final m d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = v(false);
        c = v(true);
        d = new m();
    }

    public static void A(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                dVar.r(i, 1);
                dVar.o(jDoubleToRawLongBits);
                i2++;
            }
            return;
        }
        dVar.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        dVar.s(i3);
        while (i2 < list.size()) {
            dVar.o(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void B(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                dVar.r(i, 0);
                dVar.p(iIntValue);
            }
            return;
        }
        dVar.r(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += d.f(((Integer) list.get(i3)).intValue());
        }
        dVar.s(iF);
        for (int i4 = 0; i4 < list.size(); i4++) {
            dVar.p(((Integer) list.get(i4)).intValue());
        }
    }

    public static void C(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                dVar.r(i, 5);
                dVar.n(iIntValue);
                i2++;
            }
            return;
        }
        dVar.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        dVar.s(i3);
        while (i2 < list.size()) {
            dVar.n(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void D(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                dVar.r(i, 1);
                dVar.o(jLongValue);
                i2++;
            }
            return;
        }
        dVar.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        dVar.s(i3);
        while (i2 < list.size()) {
            dVar.o(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void E(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iFloatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                dVar.r(i, 5);
                dVar.n(iFloatToRawIntBits);
                i2++;
            }
            return;
        }
        dVar.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        dVar.s(i3);
        while (i2 < list.size()) {
            dVar.n(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void F(int i, List list, zl3 zl3Var, tt9 tt9Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zl3Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            zl3Var.R(i, list.get(i2), tt9Var);
        }
    }

    public static void G(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                dVar.r(i, 0);
                dVar.p(iIntValue);
            }
            return;
        }
        dVar.r(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += d.f(((Integer) list.get(i3)).intValue());
        }
        dVar.s(iF);
        for (int i4 = 0; i4 < list.size(); i4++) {
            dVar.p(((Integer) list.get(i4)).intValue());
        }
    }

    public static void H(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                dVar.r(i, 0);
                dVar.t(jLongValue);
            }
            return;
        }
        dVar.r(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += d.j(((Long) list.get(i3)).longValue());
        }
        dVar.s(iJ);
        for (int i4 = 0; i4 < list.size(); i4++) {
            dVar.t(((Long) list.get(i4)).longValue());
        }
    }

    public static void I(int i, List list, zl3 zl3Var, tt9 tt9Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zl3Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            zl3Var.U(i, list.get(i2), tt9Var);
        }
    }

    public static void J(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                dVar.r(i, 5);
                dVar.n(iIntValue);
                i2++;
            }
            return;
        }
        dVar.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        dVar.s(i3);
        while (i2 < list.size()) {
            dVar.n(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void K(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                dVar.r(i, 1);
                dVar.o(jLongValue);
                i2++;
            }
            return;
        }
        dVar.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        dVar.s(i3);
        while (i2 < list.size()) {
            dVar.o(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void L(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                dVar.r(i, 0);
                dVar.s((iIntValue >> 31) ^ (iIntValue << 1));
            }
            return;
        }
        dVar.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int iIntValue2 = ((Integer) list.get(i4)).intValue();
            i3 += d.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        dVar.s(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            int iIntValue3 = ((Integer) list.get(i5)).intValue();
            dVar.s((iIntValue3 >> 31) ^ (iIntValue3 << 1));
        }
    }

    public static void M(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                dVar.r(i, 0);
                dVar.t((jLongValue >> 63) ^ (jLongValue << 1));
            }
            return;
        }
        dVar.r(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iJ += d.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        dVar.s(iJ);
        for (int i4 = 0; i4 < list.size(); i4++) {
            long jLongValue3 = ((Long) list.get(i4)).longValue();
            dVar.t((jLongValue3 >> 63) ^ (jLongValue3 << 1));
        }
    }

    public static void N(int i, List list, zl3 zl3Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        int i2 = 0;
        if (!(list instanceof rl6)) {
            while (i2 < list.size()) {
                String str = (String) list.get(i2);
                dVar.r(i, 2);
                dVar.q(str);
                i2++;
            }
            return;
        }
        rl6 rl6Var = (rl6) list;
        while (i2 < list.size()) {
            Object objG = rl6Var.g(i2);
            if (objG instanceof String) {
                dVar.r(i, 2);
                dVar.q((String) objG);
            } else {
                dVar.r(i, 2);
                dVar.m((i41) objG);
            }
            i2++;
        }
    }

    public static void O(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                dVar.r(i, 0);
                dVar.s(iIntValue);
            }
            return;
        }
        dVar.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += d.i(((Integer) list.get(i4)).intValue());
        }
        dVar.s(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            dVar.s(((Integer) list.get(i5)).intValue());
        }
    }

    public static void P(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                dVar.r(i, 0);
                dVar.t(jLongValue);
            }
            return;
        }
        dVar.r(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += d.j(((Long) list.get(i3)).longValue());
        }
        dVar.s(iJ);
        for (int i4 = 0; i4 < list.size(); i4++) {
            dVar.t(((Long) list.get(i4)).longValue());
        }
    }

    public static int a(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = d.h(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            iH += d.b((i41) list.get(i2));
        }
        return iH;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (d.h(i) * size) + c(list);
    }

    public static int c(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aw5)) {
            int iF = 0;
            while (i < size) {
                iF += d.f(((Integer) list.get(i)).intValue());
                i++;
            }
            return iF;
        }
        aw5 aw5Var = (aw5) list;
        int iF2 = 0;
        while (i < size) {
            aw5Var.f(i);
            iF2 += d.f(aw5Var.b[i]);
            i++;
        }
        return iF2;
    }

    public static int d(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return d.c(i) * size;
    }

    public static int e(List list) {
        return list.size() * 4;
    }

    public static int f(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return d.d(i) * size;
    }

    public static int g(List list) {
        return list.size() * 8;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (d.h(i) * size) + i(list);
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aw5)) {
            int iF = 0;
            while (i < size) {
                iF += d.f(((Integer) list.get(i)).intValue());
                i++;
            }
            return iF;
        }
        aw5 aw5Var = (aw5) list;
        int iF2 = 0;
        while (i < size) {
            aw5Var.f(i);
            iF2 += d.f(aw5Var.b[i]);
            i++;
        }
        return iF2;
    }

    public static int j(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (d.h(i) * list.size()) + k(list);
    }

    public static int k(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof d57) {
            d57 d57Var = (d57) list;
            if (size <= 0) {
                return 0;
            }
            d57Var.f(0);
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += d.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static int l(int i, List list, tt9 tt9Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = d.h(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            int iA = ((a) list.get(i2)).a(tt9Var);
            iH += d.i(iA) + iA;
        }
        return iH;
    }

    public static int m(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (d.h(i) * size) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aw5)) {
            int i2 = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                i2 += d.i((iIntValue >> 31) ^ (iIntValue << 1));
                i++;
            }
            return i2;
        }
        aw5 aw5Var = (aw5) list;
        int i3 = 0;
        while (i < size) {
            aw5Var.f(i);
            int i4 = aw5Var.b[i];
            i3 += d.i((i4 >> 31) ^ (i4 << 1));
            i++;
        }
        return i3;
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (d.h(i) * size) + p(list);
    }

    public static int p(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof d57) {
            d57 d57Var = (d57) list;
            if (size <= 0) {
                return 0;
            }
            d57Var.f(0);
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iJ += d.j((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iJ;
    }

    public static int q(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iH = d.h(i) * size;
        if (!(list instanceof rl6)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof i41) {
                    int size2 = ((i41) obj).size();
                    iH = d.i(size2) + size2 + iH;
                } else {
                    iH = d.g((String) obj) + iH;
                }
                i2++;
            }
            return iH;
        }
        rl6 rl6Var = (rl6) list;
        while (i2 < size) {
            Object objG = rl6Var.g(i2);
            if (objG instanceof i41) {
                int size3 = ((i41) objG).size();
                iH = d.i(size3) + size3 + iH;
            } else {
                iH = d.g((String) objG) + iH;
            }
            i2++;
        }
        return iH;
    }

    public static int r(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (d.h(i) * size) + s(list);
    }

    public static int s(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aw5)) {
            int i2 = 0;
            while (i < size) {
                i2 += d.i(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        aw5 aw5Var = (aw5) list;
        int i3 = 0;
        while (i < size) {
            aw5Var.f(i);
            i3 += d.i(aw5Var.b[i]);
            i++;
        }
        return i3;
    }

    public static int t(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (d.h(i) * size) + u(list);
    }

    public static int u(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof d57) {
            d57 d57Var = (d57) list;
            if (size <= 0) {
                return 0;
            }
            d57Var.f(0);
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += d.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static k v(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (k) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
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
    public static void w(k kVar, Object obj, Object obj2) {
        ((m) kVar).getClass();
        e eVar = (e) obj;
        l lVar = eVar.unknownFields;
        l lVar2 = ((e) obj2).unknownFields;
        l lVar3 = l.f;
        if (!lVar3.equals(lVar2)) {
            if (lVar3.equals(lVar)) {
                int i = lVar.a + lVar2.a;
                int[] iArrCopyOf = Arrays.copyOf(lVar.b, i);
                System.arraycopy(lVar2.b, 0, iArrCopyOf, lVar.a, lVar2.a);
                Object[] objArrCopyOf = Arrays.copyOf(lVar.c, i);
                System.arraycopy(lVar2.c, 0, objArrCopyOf, lVar.a, lVar2.a);
                lVar = new l(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                lVar.getClass();
                if (!lVar2.equals(lVar3)) {
                    if (!lVar.e) {
                        mn5.e();
                        return;
                    }
                    int i2 = lVar.a + lVar2.a;
                    lVar.a(i2);
                    System.arraycopy(lVar2.b, 0, lVar.b, lVar.a, lVar2.a);
                    System.arraycopy(lVar2.c, 0, lVar.c, lVar.a, lVar2.a);
                    lVar.a = i2;
                }
            }
        }
        eVar.unknownFields = lVar;
    }

    public static boolean x(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void y(int i, List list, zl3 zl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        d dVar = (d) zl3Var.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                dVar.r(i, 0);
                dVar.k(zBooleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        dVar.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        dVar.s(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            dVar.k(((Boolean) list.get(i5)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static void z(int i, List list, zl3 zl3Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zl3Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            d dVar = (d) zl3Var.b;
            i41 i41Var = (i41) list.get(i2);
            dVar.r(i, 2);
            dVar.m(i41Var);
        }
    }
}
