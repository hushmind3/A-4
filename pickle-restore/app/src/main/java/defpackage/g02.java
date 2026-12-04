package defpackage;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class g02 {
    public final kotlinx.coroutines.flow.MutableStateFlow<Object> a;
    public final kotlinx.coroutines.flow.MutableStateFlow<Object> b;
    public q92 c;
    public wn2 d;
    public ie3 e;
    public ie3 f;
    public ie3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ltb k;

    public g02() {
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVarA = m1f.a(new a02(0, 31));
        this.a = v0bVarA;
        this.b = v0bVarA;
    }

    public static zz1 g(g02 g02Var) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        zoneIdSystemDefault.getClass();
        List list = g02Var.e().d;
        y10.b.getClass();
        y10 y10Var = y10.c;
        ltb ltbVar = g02Var.k;
        if (ltbVar != null && ((Number) ltbVar.a).intValue() == g02Var.j && ltbVar.b == y10Var) {
            return (zz1) ltbVar.c;
        }
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ms1 ms1Var = ((ns1) obj).a;
            if (ms1Var == ms1.c || ms1Var == ms1.d) {
                arrayList.add(obj);
            }
        }
        o96 o96VarH = kje.h(arrayList, zoneIdSystemDefault, new ty0(16));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            ms1 ms1Var2 = ((ns1) obj2).a;
            if (ms1Var2 == ms1.a || ms1Var2 == ms1.b) {
                arrayList2.add(obj2);
            }
        }
        zz1 zz1Var = new zz1(o96VarH, kje.h(arrayList2, zoneIdSystemDefault, new ty0(17)));
        g02Var.k = new ltb(Integer.valueOf(g02Var.j), y10Var, zz1Var);
        return zz1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(boolean z, mc3 mc3Var) {
        b02 b02Var;
        Serializable ce9Var;
        String str;
        if (mc3Var instanceof b02) {
            b02Var = (b02) mc3Var;
            int i = b02Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                b02Var.c = i - Integer.MIN_VALUE;
            } else {
                b02Var = new b02(this, mc3Var);
            }
        } else {
            b02Var = new b02(this, mc3Var);
        }
        Object objX = b02Var.a;
        int i2 = b02Var.c;
        try {
            if (i2 == 0) {
                ac5.d(objX);
                q92 q92Var = this.c;
                if (q92Var == null || (str = e().e) == null) {
                    return null;
                }
                b02Var.c = 1;
                objX = q92Var.x(new k42(z ? "min(at)" : "max(at)", str, 5), b02Var);
                af3 af3Var = af3.a;
                if (objX == af3Var) {
                    return af3Var;
                }
            } else {
                if (i2 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(objX);
            }
            ce9Var = (Double) objX;
        } catch (Throwable th) {
            ce9Var = new ce9(th);
        }
        xce.h(b02Var.getContext());
        if (ce9Var instanceof ce9) {
            return null;
        }
        return ce9Var;
    }

    public final void b() {
        wn2 wn2Var;
        if (!this.h || e().b || (wn2Var = this.d) == null) {
            return;
        }
        wn2Var.d();
    }

    public final void c() {
        this.h = true;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Serializable d(LocalDate localDate, ZoneId zoneId, mc3 mc3Var) {
        c02 c02Var;
        Serializable ce9Var;
        String str;
        if (mc3Var instanceof c02) {
            c02Var = (c02) mc3Var;
            int i = c02Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02Var.c = i - Integer.MIN_VALUE;
            } else {
                c02Var = new c02(this, mc3Var);
            }
        } else {
            c02Var = new c02(this, mc3Var);
        }
        c02 c02Var2 = c02Var;
        Object objX = c02Var2.a;
        int i2 = c02Var2.c;
        try {
            if (i2 == 0) {
                ac5.d(objX);
                q92 q92Var = this.c;
                if (q92Var == null || (str = e().e) == null) {
                    return null;
                }
                double epochSecond = localDate.atStartOfDay(zoneId).toEpochSecond();
                double epochSecond2 = localDate.plusDays(1L).atStartOfDay(zoneId).toEpochSecond();
                c02Var2.c = 1;
                objX = q92Var.x(new e82(str, epochSecond, epochSecond2, 0), c02Var2);
                af3 af3Var = af3.a;
                if (objX == af3Var) {
                    return af3Var;
                }
            } else {
                if (i2 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(objX);
            }
            ce9Var = (String) objX;
        } catch (Throwable th) {
            ce9Var = new ce9(th);
        }
        xce.h(c02Var2.getContext());
        if (ce9Var instanceof ce9) {
            return null;
        }
        return ce9Var;
    }

    public final a02 e() {
        return (a02) this.a.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, mc3 mc3Var) {
        d02 d02Var;
        Object ce9Var;
        String str2;
        if (mc3Var instanceof d02) {
            d02Var = (d02) mc3Var;
            int i = d02Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                d02Var.c = i - Integer.MIN_VALUE;
            } else {
                d02Var = new d02(this, mc3Var);
            }
        } else {
            d02Var = new d02(this, mc3Var);
        }
        Object objX = d02Var.a;
        int i2 = d02Var.c;
        vj4 vj4Var = vj4.a;
        try {
            if (i2 == 0) {
                ac5.d(objX);
                q92 q92Var = this.c;
                if (q92Var == null || (str2 = e().e) == null) {
                    return vj4Var;
                }
                d02Var.c = 1;
                String string = d4b.p0(str).toString();
                objX = string.length() == 0 ? vj4Var : q92Var.x(new k42(string, str2, 4), d02Var);
                af3 af3Var = af3.a;
                if (objX == af3Var) {
                    return af3Var;
                }
            } else {
                if (i2 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(objX);
            }
            ce9Var = (List) objX;
        } catch (Throwable th) {
            ce9Var = new ce9(th);
        }
        xce.h(d02Var.getContext());
        return ce9Var instanceof ce9 ? vj4Var : ce9Var;
    }

    public final void h() {
        String str;
        q92 q92Var = this.c;
        if (q92Var == null || (str = e().e) == null) {
            return;
        }
        this.g = q92Var.t(new zk7(str, pia.h("messages")), e72.a, new c82(q92Var, str, 4), new yz1(this, 2));
    }

    public final void i() {
        ie3 ie3Var = this.e;
        if (ie3Var != null) {
            ie3Var.j();
        }
        this.e = null;
        ie3 ie3Var2 = this.f;
        if (ie3Var2 != null) {
            ie3Var2.j();
        }
        this.f = null;
        ie3 ie3Var3 = this.g;
        if (ie3Var3 != null) {
            ie3Var3.j();
        }
        this.g = null;
        wn2 wn2Var = this.d;
        if (wn2Var != null) {
            wn2Var.l = null;
        }
        this.d = null;
        this.c = null;
        this.j++;
        this.a.k(null, new a02(e().a + 1, 30));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable j(mc3 mc3Var) {
        e02 e02Var;
        Object ce9Var;
        Object ce9Var2;
        String str;
        if (mc3Var instanceof e02) {
            e02Var = (e02) mc3Var;
            int i = e02Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                e02Var.c = i - Integer.MIN_VALUE;
            } else {
                e02Var = new e02(this, mc3Var);
            }
        } else {
            e02Var = new e02(this, mc3Var);
        }
        Object objX = e02Var.a;
        int i2 = e02Var.c;
        try {
            if (i2 == 0) {
                ac5.d(objX);
                q92 q92Var = this.c;
                if (q92Var != null && (str = e().e) != null) {
                    e02Var.c = 1;
                    objX = q92Var.x(new ty(str, 18), e02Var);
                    af3 af3Var = af3.a;
                    if (objX == af3Var) {
                        return af3Var;
                    }
                }
                return wj4.a;
            }
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objX);
            ce9Var = (Map) objX;
        } catch (Throwable th) {
            ce9Var = new ce9(th);
        }
        xce.h(e02Var.getContext());
        if (ce9Var instanceof ce9) {
            ce9Var = null;
        }
        Map map = (Map) ce9Var;
        if (map != null) {
            HashMap map2 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                List listC0 = d4b.c0(str2, new char[]{'-'}, 6);
                ArrayList arrayList = new ArrayList();
                Iterator it = listC0.iterator();
                while (it.hasNext()) {
                    Integer numB = k4b.B((String) it.next());
                    if (numB != null) {
                        arrayList.add(numB);
                    }
                }
                if (arrayList.size() == 3) {
                    try {
                        ce9Var2 = LocalDate.of(((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(1)).intValue(), ((Number) arrayList.get(2)).intValue());
                    } catch (Throwable th2) {
                        ce9Var2 = new ce9(th2);
                    }
                    if (ce9Var2 instanceof ce9) {
                        ce9Var2 = null;
                    }
                    LocalDate localDate = (LocalDate) ce9Var2;
                    if (localDate != null) {
                        map2.put(localDate, new Integer(iIntValue));
                    }
                }
            }
            return map2;
        }
        return wj4.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object k(String str, int i, int i2, mc3 mc3Var) {
        f02 f02Var;
        String str2;
        Throwable th;
        t92 t92Var;
        Object ce9Var;
        if (mc3Var instanceof f02) {
            f02Var = (f02) mc3Var;
            int i3 = f02Var.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                f02Var.d = i3 - Integer.MIN_VALUE;
            } else {
                f02Var = new f02(this, mc3Var);
            }
        } else {
            f02Var = new f02(this, mc3Var);
        }
        f02 f02Var2 = f02Var;
        Object objX = f02Var2.b;
        int i4 = f02Var2.d;
        if (i4 == 0) {
            ac5.d(objX);
            t92 t92Var2 = new t92(vj4.a, false, true);
            q92 q92Var = this.c;
            if (q92Var == null || (str2 = e().e) == null) {
                return t92Var2;
            }
            try {
                f02Var2.a = t92Var2;
                f02Var2.d = 1;
                try {
                    objX = q92Var.x(new z42(str, i, i2, q92Var, str2), f02Var2);
                    af3 af3Var = af3.a;
                    if (objX == af3Var) {
                        return af3Var;
                    }
                    t92Var = t92Var2;
                } catch (Throwable th2) {
                    th = th2;
                    t92Var = t92Var2;
                    ce9Var = new ce9(th);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            if (i4 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t92Var = f02Var2.a;
            try {
                ac5.d(objX);
            } catch (Throwable th4) {
                th = th4;
                ce9Var = new ce9(th);
            }
        }
        ce9Var = (t92) objX;
        xce.h(f02Var2.getContext());
        return ce9Var instanceof ce9 ? t92Var : ce9Var;
    }
}
