package defpackage;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ki6 {
    public final int a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ki6(int i) {
        this.c = new q45(8);
        this.d = new t67(0);
        this.e = new HashMap();
        this.f = new HashMap();
        this.a = i;
    }

    public long a(int i, int i2) {
        int i3;
        af4 af4Var = (af4) this.c;
        int[] iArr = af4Var.a;
        if (i2 == 1) {
            i3 = iArr[i];
        } else {
            int i4 = (i2 + i) - 1;
            int[] iArr2 = af4Var.b;
            i3 = (iArr2[i4] + iArr[i4]) - iArr2[i];
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 < 0) {
            iu5.a("width must be >= 0");
        }
        return ha3.h(i3, i3, 0, Integer.MAX_VALUE);
    }

    public void b(int i, Class cls) {
        NavigableMap navigableMapH = h(cls);
        Integer num = (Integer) navigableMapH.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapH.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapH.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public void c(int i) {
        while (this.b > i) {
            Object objG = ((q45) this.c).G();
            n4f.c(objG);
            z21 z21VarE = e(objG.getClass());
            this.b -= z21VarE.b() * z21VarE.a(objG);
            b(z21VarE.a(objG), objG.getClass());
            if (Log.isLoggable(z21VarE.c(), 2)) {
                Log.v(z21VarE.c(), "evicted: " + z21VarE.a(objG));
            }
        }
    }

    public synchronized Object d(int i, Class cls) {
        s67 s67Var;
        int i2;
        try {
            Integer num = (Integer) h(cls).ceilingKey(Integer.valueOf(i));
            boolean z = num != null && ((i2 = this.b) == 0 || this.a / i2 >= 2 || num.intValue() <= i * 8);
            t67 t67Var = (t67) this.d;
            if (z) {
                int iIntValue = num.intValue();
                sp8 sp8VarA0 = (sp8) ((ArrayDeque) t67Var.a).poll();
                if (sp8VarA0 == null) {
                    sp8VarA0 = t67Var.A0();
                }
                s67Var = (s67) sp8VarA0;
                s67Var.b = iIntValue;
                s67Var.c = cls;
            } else {
                sp8 sp8VarA1 = (sp8) ((ArrayDeque) t67Var.a).poll();
                if (sp8VarA1 == null) {
                    sp8VarA1 = t67Var.A0();
                }
                s67Var = (s67) sp8VarA1;
                s67Var.b = i;
                s67Var.c = cls;
            }
        } catch (Throwable th) {
            throw th;
        }
        return g(s67Var, cls);
    }

    public z21 e(Class cls) {
        z21 z21Var;
        HashMap map = (HashMap) this.f;
        z21 z21Var2 = (z21) map.get(cls);
        if (z21Var2 != null) {
            return z21Var2;
        }
        if (cls.equals(int[].class)) {
            z21Var = new z21(1);
        } else {
            if (!cls.equals(byte[].class)) {
                in3.n("No array pool found for: ".concat(cls.getSimpleName()));
                return null;
            }
            z21Var = new z21(0);
        }
        map.put(cls, z21Var);
        return z21Var;
    }

    public qi6 f(int i) {
        o35 o35VarP = ((uqb) this.f).p(i);
        int i2 = o35VarP.a;
        int size = o35VarP.b.size();
        int i3 = 0;
        pi6[] pi6VarArr = new pi6[size];
        int i4 = 0;
        int i5 = (size == 0 || i2 + size == this.a) ? 0 : this.b;
        while (true) {
            List list = o35VarP.b;
            if (i3 >= size) {
                return new qi6(i, pi6VarArr, (af4) this.d, list, i5);
            }
            int i6 = (int) ((rf5) list.get(i3)).a;
            int i7 = i5;
            pi6 pi6VarA0 = ((ji6) this.e).A0(i2 + i3, i4, i6, i7, a(i4, i6));
            i5 = i7;
            i4 += i6;
            pi6VarArr[i3] = pi6VarA0;
            i3++;
        }
    }

    public Object g(s67 s67Var, Class cls) {
        z21 z21VarE = e(cls);
        Object objA = ((q45) this.c).A(s67Var);
        if (objA != null) {
            this.b -= z21VarE.b() * z21VarE.a(objA);
            b(z21VarE.a(objA), cls);
        }
        if (objA != null) {
            return objA;
        }
        if (Log.isLoggable(z21VarE.c(), 2)) {
            Log.v(z21VarE.c(), "Allocated " + s67Var.b + " bytes");
        }
        int i = s67Var.b;
        switch (z21VarE.a) {
            case 0:
                return new byte[i];
            default:
                return new int[i];
        }
    }

    public NavigableMap h(Class cls) {
        HashMap map = (HashMap) this.e;
        NavigableMap navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    public synchronized void i(Object obj) {
        Class<?> cls = obj.getClass();
        z21 z21VarE = e(cls);
        int iA = z21VarE.a(obj);
        int iB = z21VarE.b() * iA;
        if (iB <= this.a / 2) {
            t67 t67Var = (t67) this.d;
            sp8 sp8VarA0 = (sp8) ((ArrayDeque) t67Var.a).poll();
            if (sp8VarA0 == null) {
                sp8VarA0 = t67Var.A0();
            }
            s67 s67Var = (s67) sp8VarA0;
            s67Var.b = iA;
            s67Var.c = cls;
            ((q45) this.c).F(s67Var, obj);
            NavigableMap navigableMapH = h(cls);
            Integer num = (Integer) navigableMapH.get(Integer.valueOf(s67Var.b));
            Integer numValueOf = Integer.valueOf(s67Var.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapH.put(numValueOf, Integer.valueOf(iIntValue));
            this.b += iB;
            c(this.a);
        }
    }

    public ki6(af4 af4Var, int i, int i2, ji6 ji6Var, uqb uqbVar) {
        this.d = af4Var;
        this.c = af4Var;
        this.a = i;
        this.b = i2;
        this.e = ji6Var;
        this.f = uqbVar;
    }
}
