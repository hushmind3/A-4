package defpackage;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o43 implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ c53 b;

    public /* synthetic */ o43(c53 c53Var, int i) {
        this.a = i;
        this.b = c53Var;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0356  */
    /* JADX WARN: Code duplicated, block: B:208:0x045f  */
    /* JADX WARN: Code duplicated, block: B:210:0x0466  */
    /* JADX WARN: Code duplicated, block: B:214:0x047a  */
    /* JADX WARN: Code duplicated, block: B:249:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:252:0x0518  */
    /* JADX WARN: Code duplicated, block: B:322:0x063a  */
    /* JADX WARN: Code duplicated, block: B:392:0x04d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x0472 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x04d1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.b75
    public final Object invoke() {
        List listO0;
        boolean z;
        boolean z2;
        boolean zBooleanValue;
        boolean z3;
        boolean z4;
        yw2 yw2Var;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        ArrayList arrayList;
        int size;
        int i;
        ti2 ti2Var;
        ta4 ta4Var;
        q43 q43Var;
        int i2 = 3;
        Map map = null;
        boolean z11 = false;
        switch (this.a) {
            case 0:
                jl6 jl6Var = this.b.i;
                if (jl6Var != null) {
                    jl6Var.invoke();
                }
                return kotlin.Unit.INSTANCE;
            case 1:
                c73.D(this.b);
                return kotlin.Unit.INSTANCE;
            case 2:
                c53 c53Var = this.b;
                tu9 tu9Var = c53Var.s.b;
                for (vu9 vu9Var : tu9Var.e.values()) {
                    vu9Var.a.k(null, Integer.valueOf(vu9Var.a() + 1));
                }
                tu9Var.m(new im7(tu9Var, 26));
                k83.t(c53Var, k83.a);
                p9 p9Var = c53Var.b;
                synchronized (p9Var.d) {
                    try {
                        HashMap map2 = p9Var.e;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map2.entrySet()) {
                            if (((j9) entry.getValue()).d != null) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        listO0 = zs2.o0(linkedHashMap.keySet());
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator it = listO0.iterator();
                while (it.hasNext()) {
                    qce.f(p9Var.b, null, null, new p1(p9Var, (UUID) it.next(), null, i2), 3);
                }
                Map map3 = c73.a;
                c53Var.a.r0.p(true, true);
                lo2 lo2Var = c53Var.t;
                lo2Var.e.j();
                xn6 xn6Var = lo2Var.a;
                for (Object obj : xn6Var.a.values()) {
                    obj.getClass();
                    ((dj8) obj).b.clear();
                }
                if (lo2Var.b) {
                    c53Var.s.b.k(new l53(xn6Var, 2));
                }
                li8 li8Var = lo2Var.c;
                Iterator it2 = zs2.o0(li8Var.d.c).iterator();
                while (it2.hasNext()) {
                    li8Var.d((String) it2.next());
                }
                lo2Var.c.b();
                qce.f(c53Var.a.c, null, null, new v43(c53Var, null, 1), 3);
                t61 t61Var = c53Var.a.a0;
                String str = t61Var.k;
                if (str != null && t61Var.j && !t61Var.o) {
                    t61Var.e(str, false);
                }
                yk3 yk3Var = c53Var.a.y;
                kotlinx.coroutines.Job wzaVar = (kotlinx.coroutines.Job) yk3Var.i;
                if (wzaVar != null) {
                    wzaVar.cancel(null);
                }
                yk3Var.i = qce.f((kotlinx.coroutines.CoroutineScope) yk3Var.d, null, null, new v48(yk3Var, false, null), 3);
                return kotlin.Unit.INSTANCE;
            case 3:
                c53 c53Var2 = this.b;
                c53Var2.getClass();
                o10 o10Var = c53Var2.a;
                qce.f(o10Var.c, null, null, new lj1(c53Var2, o10Var.g0.f(), null, 27), 3);
                return kotlin.Unit.INSTANCE;
            case 4:
                g53.a(this.b);
                return kotlin.Unit.INSTANCE;
            case 5:
                c53 c53Var3 = this.b;
                o10 o10Var2 = c53Var3.a;
                zk7 zk7Var = o10Var2.n0;
                ArrayList arrayList2 = ((sv2) o10Var2.l0.j.getValue()).g;
                if (arrayList2.isEmpty()) {
                    z = false;
                } else {
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            Object obj2 = arrayList2.get(i3);
                            i3++;
                            dx2 dx2Var = (dx2) obj2;
                            if (!dx2Var.e && zk7Var.C(dx2Var.a)) {
                                z = true;
                            }
                        } else {
                            z = false;
                        }
                    }
                }
                wz9 wz9Var = c53Var3.a.o0;
                o10 o10Var3 = c53Var3.a;
                boolean z12 = !o10Var3.k1;
                kotlin.jvm.functions.Function0<Object> w77Var = o10Var3.d1;
                if (w77Var != null) {
                    zBooleanValue = ((Boolean) w77Var.invoke()).booleanValue();
                    z2 = z12;
                } else {
                    z2 = z12;
                    zBooleanValue = false;
                }
                if (wz9Var.C().isEmpty()) {
                    ArrayList arrayListA = wz9Var.s().a(wz9Var.f());
                    if (arrayListA.isEmpty() || (arrayListA.size() == 1 && ((pz9) arrayListA.get(0)).f)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                boolean z13 = !wz9Var.l() && wz9Var.s == 0.0f && ((ta4Var = wz9Var.t) == null || ta4Var.k == null) && !wz9Var.A();
                ArrayList arrayList3 = nn7.a;
                if (arrayList3 == null || !arrayList3.isEmpty()) {
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList3.get(i4);
                            i4++;
                            ov9 ov9Var = (ov9) obj3;
                            if (ov9Var.b.a.d()) {
                                hz5 hz5Var = ov9Var.b;
                                fz5 fz5Var = hz5Var.i;
                                if (fz5Var.a > 0 || fz5Var.b || ((jy5) ((kotlinx.coroutines.flow.MutableStateFlow<Object>) hz5Var.j.c).getValue()) != null) {
                                    z4 = z;
                                } else {
                                    z4 = z;
                                    eo4 eo4Var = new eo4(hz5Var.a, map, 6);
                                    Iterator it3 = fz5Var.h().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            String str2 = (String) it3.next();
                                            if (((Set) fz5Var.d).contains(str2) || ((Set) fz5Var.e).contains(str2) || ((yw2Var = (yw2) ov9Var.f.get(str2)) != null && a16.z(yw2Var, eo4Var))) {
                                            }
                                        } else {
                                            ArrayList arrayList4 = ov9Var.g;
                                            if (arrayList4 == null || !arrayList4.isEmpty()) {
                                                int size4 = arrayList4.size();
                                                int i5 = 0;
                                                while (true) {
                                                    if (i5 < size4) {
                                                        Object obj4 = arrayList4.get(i5);
                                                        i5++;
                                                        if (((qv2) obj4).a(eo4Var)) {
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                z4 = z;
                            }
                            map = null;
                            z = z4;
                        } else {
                            z4 = z;
                            arrayList = ln7.a;
                            if (arrayList != null || !arrayList.isEmpty()) {
                                size = arrayList.size();
                                i = 0;
                                while (true) {
                                    if (i < size) {
                                        Object obj5 = arrayList.get(i);
                                        i++;
                                        ti2Var = (ti2) obj5;
                                        if (ti2Var.H) {
                                            if (ti2Var.y.a() && ((bg2) ((androidx.compose.runtime.MutableState<Object>) ti2Var.x).getValue()) == null && ti2Var.e.d() == null && ((ny1) ((androidx.compose.runtime.MutableState<Object>) ti2Var.f).getValue()) == null && ti2Var.d() == null) {
                                                wz1 wz1Var = (wz1) ((androidx.compose.runtime.MutableState<Object>) ti2Var.B).getValue();
                                                b90 b90Var = wz1Var != null ? (b90) ti2Var.c.invoke(wz1Var.a) : null;
                                                if (x16.d(b90Var, z80.a) || (b90Var instanceof a90) || ((te2) ((androidx.compose.runtime.MutableState<Object>) ti2Var.D).getValue()) != null) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            z5 = false;
                        }
                        z5 = true;
                    }
                } else {
                    z4 = z;
                    arrayList = ln7.a;
                    if (arrayList != null) {
                        size = arrayList.size();
                        i = 0;
                        while (true) {
                            if (i < size) {
                                Object obj6 = arrayList.get(i);
                                i++;
                                ti2Var = (ti2) obj6;
                                if (ti2Var.H) {
                                    if (ti2Var.y.a()) {
                                    }
                                    z5 = true;
                                }
                            } else {
                                z5 = false;
                            }
                        }
                    } else {
                        size = arrayList.size();
                        i = 0;
                        while (true) {
                            if (i < size) {
                                Object obj7 = arrayList.get(i);
                                i++;
                                ti2Var = (ti2) obj7;
                                if (ti2Var.H) {
                                    if (ti2Var.y.a()) {
                                    }
                                    z5 = true;
                                }
                            } else {
                                z5 = false;
                            }
                        }
                    }
                }
                boolean z14 = z4 || !((HashSet) zk7Var.c).isEmpty();
                if (c53Var3.a.a0.e == p61.a) {
                    n81 n81Var = c53Var3.u;
                    if (n81Var.h != null || n81Var.a.i()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                } else {
                    z6 = true;
                }
                o10 o10Var4 = c53Var3.a;
                if (((Number) o10Var4.T0.b.a.getValue()).doubleValue() <= 0.0d) {
                    Context context = o10Var4.J;
                    if (context == null) {
                        context = o10Var4.a;
                    }
                    InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService(InputMethodManager.class);
                    if (inputMethodManager == null || !inputMethodManager.isAcceptingText()) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                } else {
                    z7 = true;
                }
                o10 o10Var5 = c53Var3.a;
                Collection<ie9> collectionValues = o10Var5.b.a.values();
                collectionValues.getClass();
                int i6 = 0;
                for (ie9 ie9Var : collectionValues) {
                    Collection collectionValues2 = ie9Var.a.values();
                    collectionValues2.getClass();
                    Iterator it4 = collectionValues2.iterator();
                    int iIntValue = 0;
                    while (it4.hasNext()) {
                        iIntValue = ((Number) it4.next()).intValue() + iIntValue;
                    }
                    i6 += iIntValue + ie9Var.b;
                }
                if (i6 > 0 || ((kotlinx.coroutines.CompletableDeferred<Object>) o10Var5.u.h) != null) {
                    z8 = true;
                } else {
                    en8 en8Var = o10Var5.M0;
                    if ((!en8Var.n || en8Var.s == null) && ((String) o10Var5.S0.f) == null) {
                        v7 v7Var = o10Var5.I0;
                        synchronized (v7Var.d) {
                            z9 = ((kotlinx.coroutines.CompletableDeferred<Object>) v7Var.e) != null;
                        }
                        if (z9) {
                            z8 = true;
                        } else {
                            tz9 tz9Var = o10Var5.q0.h;
                            synchronized (tz9Var.c) {
                                z10 = ((kr9) tz9Var.d) != null;
                            }
                            if (z10 || !((Collection) o10Var5.Z0.a.getValue()).isEmpty() || ((mv8) o10Var5.E0.d.getValue()).a || ((Boolean) ((kotlinx.coroutines.flow.StateFlow<Object>) o10Var5.F0.d).getValue()).booleanValue() || ((uc6) o10Var5.q0.n.getValue()).b() || !c0b.a.isEmpty() || ((Boolean) c53Var3.u.s.getValue()).booleanValue() || ((Boolean) c53Var3.u.t.getValue()).booleanValue()) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                        }
                    } else {
                        z8 = true;
                    }
                }
                return new av3(z2, zBooleanValue, z3, z13, z5, z14, z6, z7, z8);
            case 6:
                this.b.a.l.b(true);
                return kotlin.Unit.INSTANCE;
            case 7:
                c53 c53Var4 = this.b;
                tea teaVar = c53Var4.E.n;
                qea qeaVar = teaVar.c;
                qea qeaVar2 = teaVar.c;
                uga ugaVar = qeaVar.a;
                if (x16.d(ugaVar, new lga(rda.a))) {
                    q43Var = q43.d;
                } else if (x16.d(ugaVar, new lga(rda.b))) {
                    q43Var = q43.b;
                } else {
                    q43Var = qeaVar2.e ? q43.c : q43.a;
                }
                q43 q43Var2 = q43Var;
                boolean z15 = x16.d(ugaVar, iga.a) || x16.d(ugaVar, nga.a);
                Object[] objArr = z15 != ((u43) c53Var4.e.getValue()).g;
                kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = c53Var4.d;
                while (true) {
                    Object value = v0bVar.getValue();
                    if (v0bVar.compareAndSet(value, u43.a((u43) value, q43Var2, qeaVar2.b, ugaVar, (qeaVar2.d && qeaVar2.h()) ? true : z11, x16.d(ugaVar, rga.a), !qeaVar2.q, z15, null, false, null, null, 3968))) {
                        if (objArr != false) {
                            g53.a(c53Var4);
                        }
                        return kotlin.Unit.INSTANCE;
                    }
                    z11 = false;
                }
                break;
            case 8:
                c53 c53Var5 = this.b;
                c53Var5.getClass();
                c53Var5.u.a.j();
                return kotlin.Unit.INSTANCE;
            case 9:
                g53.i(this.b);
                return kotlin.Unit.INSTANCE;
            case 10:
                c53 c53Var6 = this.b;
                c53Var6.u.a.c();
                g53.j(c53Var6);
                c53Var6.u.a();
                return kotlin.Unit.INSTANCE;
            case 11:
                zv1 zv1Var = this.b.u.a;
                zv1Var.b.a0.i(xpc.b.a());
                zv1Var.c();
                g53.j(zv1Var.a);
                return kotlin.Unit.INSTANCE;
            case 12:
                this.b.u.a();
                return kotlin.Unit.INSTANCE;
            case 13:
                c53 c53Var7 = this.b;
                c53Var7.a.i0.d();
                c53Var7.g(new bi2(17));
                g53.m(c53Var7);
                n81 n81Var2 = c53Var7.u;
                n81Var2.a.m();
                n81Var2.a();
                return kotlin.Unit.INSTANCE;
            case 14:
                Boolean bool = (Boolean) ((kotlinx.coroutines.flow.StateFlow<Object>) this.b.a.e0.c).getValue();
                bool.getClass();
                return bool;
            case 15:
                c53 c53Var8 = this.b;
                n81 n81Var3 = c53Var8.u;
                n81Var3.j = !n81Var3.j;
                g53.b(c53Var8);
                zv1 zv1Var2 = n81Var3.a;
                zv1Var2.r(zv1Var2.b.a0.c());
                n81Var3.a();
                return kotlin.Unit.INSTANCE;
            case 16:
                c81 c81Var = this.b.a.b0.b;
                c81Var.f = Boolean.valueOf(!((Boolean) ((kotlinx.coroutines.flow.MutableStateFlow<Object>) c81Var.j).getValue()).booleanValue());
                c81Var.b = false;
                c81Var.f();
                return kotlin.Unit.INSTANCE;
            case 17:
                g53.i(this.b);
                return kotlin.Unit.INSTANCE;
            case 18:
                this.b.u.a.j();
                return kotlin.Unit.INSTANCE;
            case 19:
                this.b.u.a.f();
                return kotlin.Unit.INSTANCE;
            case 20:
                c53 c53Var9 = this.b;
                c53Var9.getClass();
                if (g53.h(c53Var9)) {
                    zv1 zv1Var3 = c53Var9.u.a;
                    if (zv1Var3.i()) {
                        boolean zG = zv1Var3.g();
                        if (zv1Var3.h() && ((Boolean) ((androidx.compose.runtime.MutableState<Object>) zv1Var3.j).getValue()).booleanValue() != zG) {
                            zv1Var3.q(zG);
                            zv1Var3.b();
                        }
                    } else {
                        zv1Var3.j();
                    }
                }
                return kotlin.Unit.INSTANCE;
            case 21:
                tg3 tg3Var = ((u43) this.b.e.getValue()).l.k;
                if (tg3Var == null || !x16.d(tg3Var.f, Boolean.TRUE)) {
                    return null;
                }
                return tg3Var;
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                c53 c53Var10 = this.b;
                c53Var10.getClass();
                c73.T(c53Var10);
                o10 o10Var6 = c53Var10.a;
                o10Var6.b();
                String strQ = c73.q(c53Var10);
                if (strQ != null) {
                    dl2 dl2Var = (dl2) ((HashMap) o10Var6.N0.i).get(strQ);
                    boolean zD = x16.d(dl2Var != null ? dl2Var.b.g().b : null, strQ);
                    c73.B(c53Var10, strQ);
                    if (zD) {
                        o10Var6.r0.o(strQ, true);
                    } else {
                        o10Var6.r0.o(strQ, true);
                        fi7 fi7Var = o10Var6.K0;
                        Set setH = pia.h(strQ);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        fi7Var.getClass();
                        if (!setH.isEmpty()) {
                            fi7Var.a(jCurrentTimeMillis, new ei7(fi7Var, setH, 0));
                        }
                    }
                }
                return kotlin.Unit.INSTANCE;
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                c53 c53Var11 = this.b;
                c53Var11.getClass();
                c53Var11.g(new xb2(c53Var11.t.e, 16));
                return kotlin.Unit.INSTANCE;
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                c53 c53Var12 = this.b;
                String strQ2 = c73.q(c53Var12);
                return Boolean.valueOf(strQ2 == null || strQ2.equals(c53Var12.a.r0.h()));
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                c53 c53Var13 = this.b;
                String strT = c53Var13.a.o0.t();
                if (strT == null) {
                    strT = "chat";
                }
                g53.f(c53Var13, false, strT, null);
                return kotlin.Unit.INSTANCE;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return Boolean.valueOf(((u43) this.b.e.getValue()).l.c);
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return Boolean.valueOf(((u43) this.b.e.getValue()).h);
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return Boolean.valueOf(this.b.u.a.i());
            default:
                return Boolean.valueOf(((u43) this.b.e.getValue()).j);
        }
    }
}
