package defpackage;

import androidx.compose.runtime.j;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class hz5 {
    public static final qi B = new qi(new l83(12));
    public final HashSet A;
    public final js0 a;
    public final ma b;
    public final gi0 c;
    public final k21 d;
    public final w75 e;
    public final kotlinx.coroutines.CoroutineScope f;
    public final v7 g;
    public final q45 h;
    public final fz5 i;
    public final xd0 j;
    public final pz5 k;
    public final cv5 l;
    public final String m;
    public final zfc n;
    public kv9 o;
    public Function3 p;
    public gy5 q;
    public hw9 r;
    public Map s;
    public final LinkedHashSet t;
    public final dq7 u;
    public final HashMap v;
    public boolean w;
    public boolean x;
    public final HashMap y;
    public boolean z;

    public hz5(js0 js0Var, ma maVar, gi0 gi0Var, k21 k21Var, w75 w75Var, kotlinx.coroutines.CoroutineScope ec3Var, LinkedHashSet linkedHashSet, Set set, Set set2, Set set3, q45 q45Var, fz5 fz5Var, xd0 xd0Var, pz5 pz5Var, int i) {
        int i2 = i & 64;
        Set set4 = zj4.a;
        Set set5 = i2 != 0 ? set4 : linkedHashSet;
        Set set6 = (i & 128) != 0 ? set4 : set;
        Set set7 = (i & 256) != 0 ? set4 : set2;
        set4 = (i & 512) == 0 ? set3 : set4;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        q45 q45Var2 = (i & 1024) != 0 ? null : q45Var;
        fz5 fz5Var2 = (i & 2048) != 0 ? null : fz5Var;
        xd0 xd0Var2 = (i & 4096) != 0 ? null : xd0Var;
        pz5 pz5Var2 = (i & 8192) != 0 ? null : pz5Var;
        w75Var.getClass();
        ec3Var.getClass();
        set6.getClass();
        set7.getClass();
        set4.getClass();
        this.a = js0Var;
        this.b = maVar;
        this.c = gi0Var;
        this.d = k21Var;
        this.e = w75Var;
        this.f = ec3Var;
        this.g = new v7(17, ec3Var);
        this.h = q45Var2 == null ? new q45(set5) : q45Var2;
        this.i = fz5Var2 == null ? new fz5(set6, set7, set4) : fz5Var2;
        this.j = xd0Var2 == null ? new xd0(3) : xd0Var2;
        this.k = pz5Var2 == null ? new pz5() : pz5Var2;
        int i3 = 1;
        int i4 = 0;
        this.l = new cv5(1, (byte) 0);
        this.m = ig0.e();
        this.n = new zfc();
        this.s = wj4.a;
        this.t = new LinkedHashSet();
        this.u = j.c(0);
        this.v = new HashMap();
        this.y = new HashMap();
        this.A = new HashSet();
        js0Var.s = new jf2(this, 6);
        for (y07 y07Var : js0Var.g.values()) {
            y07Var.getClass();
            if (y07Var.c == null) {
                y07Var.c = new e96(21, (byte) 0);
            }
        }
        for (y07 y07Var2 : js0Var.h.values()) {
            y07Var2.getClass();
            if (y07Var2.c == null) {
                y07Var2.c = new e96(21, (byte) 0);
            }
        }
        y07 y07Var3 = js0Var.n;
        y07Var3.getClass();
        if (y07Var3.c == null) {
            y07Var3.c = new e96(21, (byte) 0);
        }
        ma maVar2 = this.b;
        maVar2.d = this.g;
        maVar2.r = this.l;
        maVar2.e = this.h;
        maVar2.f = this.i;
        maVar2.g = this.j;
        maVar2.h = this.k;
        int i5 = 7;
        maVar2.i = new jf2(this, i5);
        maVar2.j = new gz5(this, i4);
        maVar2.l = new gz5(this, i3);
        maVar2.m = new jf2(this, 8);
        maVar2.n = new fa(this, lc3Var, i5);
    }

    public final void a() {
        if (this.w) {
            return;
        }
        boolean z = this.z;
        HashSet hashSet = this.A;
        if (z) {
            b();
        } else if (!hashSet.isEmpty()) {
            c(zs2.t0(hashSet));
        }
        this.z = false;
        hashSet.clear();
    }

    public final void b() {
        if (this.w) {
            return;
        }
        by8.q((era) this.u, 1);
    }

    public final void c(Set set) {
        set.getClass();
        if (this.w) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            str.getClass();
            HashMap map = this.v;
            Object objC = map.get(str);
            if (objC == null) {
                objC = j.c(0);
                map.put(str, objC);
            }
            by8.q((era) ((dq7) objC), 1);
        }
    }

    public final void d(Set set, boolean z) {
        set.getClass();
        if (this.w) {
            return;
        }
        if (z || this.x) {
            c(set);
        } else {
            this.A.addAll(set);
        }
    }

    public final void e(boolean z) {
        if (this.w) {
            return;
        }
        if (z || this.x) {
            b();
        } else {
            this.z = true;
        }
    }

    public final void f(String str, d dVar, androidx.compose.animation.core.FiniteAnimationSpec uw4Var) {
        b bVarA;
        str.getClass();
        dVar.getClass();
        js0 js0Var = this.a;
        y07 y07Var = (y07) js0Var.g.get(str);
        if (y07Var == null) {
            return;
        }
        MutableStateFlow<Object> v0bVar = (MutableStateFlow<Object>) (MutableStateFlow<?>) y07Var.a;
        if (uw4Var == null || r5f.h((b) v0bVar.getValue(), dVar)) {
            js0Var.h(str, dVar, null);
            return;
        }
        HashMap map = this.y;
        Object t2cVar = map.get(str);
        if (t2cVar == null) {
            t2cVar = new t2c(this.f, new cg4(y07Var, 5));
            map.put(str, t2cVar);
        }
        t2c t2cVar2 = (t2c) t2cVar;
        s2c s2cVar = y07Var.b;
        double dB = s2cVar != null ? t2cVar2.b(s2cVar, (b) v0bVar.getValue()) : 0.0d;
        s2c s2cVar2 = y07Var.b;
        if (s2cVar2 == null || (bVarA = s2cVar2.a((b) v0bVar.getValue())) == null) {
            bVarA = (b) v0bVar.getValue();
        }
        js0Var.h(str, dVar, t2cVar2.a(bVarA, dVar, dB, uw4Var));
    }

    public final void g(boolean z) {
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            return;
        }
        this.z = false;
        this.A.clear();
        by8.q((era) this.u, 1);
    }
}
