package defpackage;

import androidx.compose.runtime.Composer;
import java.util.ArrayList;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class p03 implements kotlin.jvm.functions.Function2<Object, Object, Object>, Function3, s75, t75, u75, v75, w75, x75, c75, d75, f75, g75, h75, i75, j75, k75, l75, n75, o75 {
    public final int a;
    public final boolean b;
    public Object c;
    public c69 d;
    public ArrayList e;

    public p03(Object obj, boolean z, int i) {
        this.a = i;
        this.b = z;
        this.c = obj;
    }

    public final Object a(Composer composer, int i) {
        f95 f95Var = (f95) composer;
        f95Var.g0(this.a);
        k(f95Var);
        int iB = i | (f95Var.g(this) ? i5e.b(2, 0) : i5e.b(1, 0));
        Object obj = this.c;
        obj.getClass();
        iub.c(2, obj);
        Object objInvoke = ((kotlin.jvm.functions.Function2<Object, Object, Object>) obj).invoke(f95Var, Integer.valueOf(iB));
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new o03(2, this, p03.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8, 0);
        }
        return objInvoke;
    }

    public final Object c(Object obj, Composer composer, int i) {
        f95 f95Var = (f95) composer;
        f95Var.g0(this.a);
        k(f95Var);
        int iB = f95Var.g(this) ? i5e.b(2, 1) : i5e.b(1, 1);
        Object obj2 = this.c;
        obj2.getClass();
        iub.c(3, obj2);
        Object objInvoke = ((Function3) obj2).invoke(obj, f95Var, Integer.valueOf(iB | i));
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new yg(this, obj, i, 10);
        }
        return objInvoke;
    }

    public final Object d(Object obj, Object obj2, Composer composer, int i) {
        f95 f95Var = (f95) composer;
        f95Var.g0(this.a);
        k(f95Var);
        int iB = f95Var.g(this) ? i5e.b(2, 2) : i5e.b(1, 2);
        Object obj3 = this.c;
        obj3.getClass();
        iub.c(4, obj3);
        Object objInvoke = ((kotlin.jvm.functions.Function4<Object, Object, Object, Object, Object>) obj3).invoke(obj, obj2, f95Var, Integer.valueOf(iB | i));
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new xg(this, obj, obj2, i, 11);
        }
        return objInvoke;
    }

    public final Object e(Object obj, Object obj2, Object obj3, Composer composer, int i) {
        f95 f95Var = (f95) composer;
        f95Var.g0(this.a);
        k(f95Var);
        int iB = f95Var.g(this) ? i5e.b(2, 3) : i5e.b(1, 3);
        Object obj4 = this.c;
        obj4.getClass();
        iub.c(5, obj4);
        Object objM = ((t75) obj4).m(obj, obj2, obj3, f95Var, Integer.valueOf(iB | i));
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new lq0(this, obj, obj2, obj3, i);
        }
        return objM;
    }

    public final Object f(Object obj, Object obj2, Object obj3, Object obj4, Composer composer, int i) {
        f95 f95Var = (f95) composer;
        f95Var.g0(this.a);
        k(f95Var);
        int iB = f95Var.g(this) ? i5e.b(2, 4) : i5e.b(1, 4);
        Object obj5 = this.c;
        obj5.getClass();
        iub.c(6, obj5);
        Object objI = ((u75) obj5).i(obj, obj2, obj3, obj4, f95Var, Integer.valueOf(i | iB));
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new ru0(this, obj, obj2, obj3, obj4, i, 6);
        }
        return objI;
    }

    public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Composer composer, int i) {
        f95 f95Var = (f95) composer;
        f95Var.g0(this.a);
        k(f95Var);
        int iB = f95Var.g(this) ? i5e.b(2, 5) : i5e.b(1, 5);
        Object obj6 = this.c;
        obj6.getClass();
        iub.c(7, obj6);
        Object objJ = ((v75) obj6).j(obj, obj2, obj3, obj4, obj5, f95Var, Integer.valueOf(i | iB));
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new e50(this, obj, obj2, obj3, obj4, obj5, i, 5);
        }
        return objJ;
    }

    public final Object h(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Composer composer, int i) {
        f95 f95Var = (f95) composer;
        f95Var.g0(this.a);
        k(f95Var);
        int iB = f95Var.g(this) ? i5e.b(2, 6) : i5e.b(1, 6);
        Object obj7 = this.c;
        obj7.getClass();
        iub.c(8, obj7);
        Object objL = ((w75) obj7).l(obj, obj2, obj3, obj4, obj5, obj6, f95Var, Integer.valueOf(i | iB));
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new xx1(this, obj, obj2, obj3, obj4, obj5, obj6, i, 3);
        }
        return objL;
    }

    @Override // defpackage.u75
    public final /* bridge */ /* synthetic */ Object i(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return f(obj, obj2, obj3, obj4, (Composer) obj5, ((Number) obj6).intValue());
    }

    @Override // defpackage.q75
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a((Composer) obj, ((Number) obj2).intValue());
    }

    @Override // defpackage.v75
    public final /* bridge */ /* synthetic */ Object j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Integer num) {
        return g(obj, obj2, obj3, obj4, obj5, (Composer) obj6, num.intValue());
    }

    public final void k(Composer composer) {
        c69 c69VarC;
        if (!this.b || (c69VarC = ((f95) composer).C()) == null) {
            return;
        }
        c69VarC.b |= 1;
        c69 c69Var = this.d;
        if (c69Var == null || !c69Var.a() || c69Var == c69VarC || x16.d(c69Var.c, c69VarC.c)) {
            this.d = c69VarC;
            return;
        }
        ArrayList arrayList = this.e;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.e = arrayList2;
            arrayList2.add(c69VarC);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            c69 c69Var2 = (c69) arrayList.get(i);
            if (c69Var2 == null || !c69Var2.a() || c69Var2 == c69VarC || x16.d(c69Var2.c, c69VarC.c)) {
                arrayList.set(i, c69VarC);
                return;
            }
        }
        arrayList.add(c69VarC);
    }

    @Override // defpackage.w75
    public final /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, f95 f95Var, Integer num) {
        return h(obj, obj2, obj3, obj4, obj5, obj6, f95Var, num.intValue());
    }

    @Override // defpackage.t75
    public final /* bridge */ /* synthetic */ Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return e(obj, obj2, obj3, (Composer) obj4, ((Number) obj5).intValue());
    }

    public final void n(r75 r75Var) {
        if (x16.d(this.c, r75Var)) {
            return;
        }
        boolean z = this.c == null;
        this.c = r75Var;
        if (z || !this.b) {
            return;
        }
        c69 c69Var = this.d;
        if (c69Var != null) {
            q33 q33Var = c69Var.a;
            if (q33Var != null) {
                q33Var.s(c69Var, null);
            }
            this.d = null;
        }
        ArrayList arrayList = this.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                c69 c69Var2 = (c69) arrayList.get(i);
                q33 q33Var2 = c69Var2.a;
                if (q33Var2 != null) {
                    q33Var2.s(c69Var2, null);
                }
            }
            arrayList.clear();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return c(obj, (Composer) obj2, ((Number) obj3).intValue());
    }

    @Override // defpackage.s75
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return d(obj, obj2, (Composer) obj3, ((Number) obj4).intValue());
    }
}
