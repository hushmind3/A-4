package defpackage;

import com.pickle.client.platform.audio.BgmLibraryStore.DownloadError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g53 {
    public static final void a(c53 c53Var) {
        String str;
        c53Var.getClass();
        o10 o10Var = c53Var.a;
        ne0 ne0Var = o10Var.b0;
        n81 n81Var = c53Var.u;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        f81 f81Var = ((u43) c53Var.e.getValue()).g ? n81Var.h : null;
        if (x16.d(n81Var.i, f81Var)) {
            return;
        }
        boolean z = n81Var.i == null && f81Var != null;
        n81Var.i = f81Var;
        if (z) {
            n81Var.j = false;
            n81Var.o = true;
            zv1 zv1Var = n81Var.a;
            kotlinx.coroutines.Job wzaVar = zv1Var.k;
            if (wzaVar != null) {
                wzaVar.cancel(null);
            }
            zv1Var.k = null;
            if (!ne0Var.c) {
                ne0Var.c = true;
                ne0Var.a();
            }
            aq5 aq5Var = o10Var.e0;
            MutableStateFlow<Object> v0bVar = (MutableStateFlow<Object>) aq5Var.b;
            Boolean boolValueOf = Boolean.valueOf(aq5Var.g());
            v0bVar.getClass();
            v0bVar.setValue(boolValueOf);
        }
        b(c53Var);
        t61 t61Var = o10Var.a0;
        boolean z2 = f81Var != null;
        if (t61Var.j != z2) {
            t61Var.j = z2;
            if (z2) {
                kotlinx.coroutines.Job wzaVar2 = t61Var.q;
                if (wzaVar2 != null) {
                    wzaVar2.cancel(null);
                }
                t61Var.q = null;
                t61Var.h.setValue(null);
                String string = UUID.randomUUID().toString();
                string.getClass();
                String lowerCase = string.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                t61Var.k = lowerCase;
                t61Var.m = t61Var.l;
                t61Var.l = null;
                t61Var.e = p61.b;
                t61Var.f = false;
                t61Var.g = null;
                t61Var.b.a.set(false);
                t61Var.C = ((Number) t61Var.A.invoke()).doubleValue();
                rs1 rs1Var = t61Var.t;
                if (rs1Var != null) {
                    rs1Var.invoke(o61.RINGING);
                }
                t61Var.e(lowerCase, true);
            } else if (t61Var.e != p61.a && (str = t61Var.k) != null) {
                t61Var.b();
                qce.f(t61Var.c, null, null, new r1(t61Var, str, lc3Var, 18), 3);
            }
        }
        if (f81Var == null) {
            n81Var.o = false;
            ne0Var.d();
        }
        n81Var.a();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0038  */
    public static final void b(c53 c53Var) {
        c53Var.getClass();
        n81 n81Var = c53Var.u;
        f81 f81Var = n81Var.i;
        boolean zP = c73.p(c53Var);
        hj7 hj7Var = hj7.a;
        if (!zP && f81Var != null && f81Var.a == e81.Live) {
            if (n81Var.j) {
                hj7Var = hj7.b;
            } else {
                zv1 zv1Var = n81Var.a;
                if (!zv1Var.e || (zv1Var.b.a0.c() == o61.ACTIVE && !zv1Var.f)) {
                    hj7Var = hj7.c;
                } else {
                    hj7Var = hj7.b;
                }
            }
        }
        n81Var.n = qce.f(c53Var.a.c, null, null, new lj1(c53Var, hj7Var, null, 26), 3);
    }

    public static final void c(c53 c53Var) {
        f81 f81Var;
        f81 f81Var2;
        c53Var.getClass();
        o10 o10Var = c53Var.a;
        ArrayList arrayListD = o10Var.o0.D();
        sv2 sv2Var = (sv2) o10Var.l0.j.getValue();
        n81 n81Var = c53Var.u;
        boolean zI = n81Var.a.i();
        yg9 yg9VarG = ye6.g(arrayListD, zI, sv2Var);
        if (yg9VarG != c53Var.D) {
            c53Var.D = yg9VarG;
            dha dhaVar = c53Var.E;
            dhaVar.getClass();
            if (dhaVar.f && !dhaVar.h) {
                dhaVar.g = yg9VarG;
                dhaVar.n.b(new vfa(yg9VarG));
            }
        }
        if (!zI) {
            Iterator it = new mb7(arrayListD).iterator();
            while (true) {
                ListIterator listIterator = (ListIterator) ((gf9) it).b;
                if (listIterator.hasPrevious()) {
                    ry9 ry9Var = (ry9) listIterator.previous();
                    wx3 wx3VarC = ry9Var.c(sv2Var);
                    if (wx3VarC != null && (f81Var2 = wx3VarC.k) != null) {
                        f81Var = f81Var2;
                        break;
                    } else if ((ry9Var instanceof cx9) || ry9Var == sw9.b) {
                    }
                }
                f81Var = null;
                break;
            }
        } else {
            f81Var = new f81(e81.Live);
        }
        n81Var.h = f81Var;
        a(c53Var);
        boolean z = true;
        if (!n81Var.a.i()) {
            Iterator it2 = new mb7(arrayListD).iterator();
            while (true) {
                ListIterator listIterator2 = (ListIterator) ((gf9) it2).b;
                if (listIterator2.hasPrevious()) {
                    ry9 ry9Var2 = (ry9) listIterator2.previous();
                    if (ry9Var2 == dx9.b) {
                        break;
                    }
                    ry9Var2.getClass();
                    if ((ry9Var2 instanceof cx9) || ry9Var2 == sw9.b) {
                    }
                }
                z = false;
                break;
            }
        }
        if (n81Var.m != z) {
            n81Var.m = z;
            zz6 zz6Var = o10Var.h0;
            if (zz6Var.i != z) {
                zz6Var.i = z;
                zz6Var.a();
            }
        }
        c53Var.a();
    }

    public static final a d(c53 c53Var, List list) {
        c53Var.getClass();
        list.getClass();
        com.pickle.client.platform.audio.a aVar = c53Var.a.g0;
        ArrayList arrayList = new ArrayList(at2.e(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zq0 zq0Var = (zq0) it.next();
            zq0Var.getClass();
            String str = zq0Var.a;
            String str2 = zq0Var.e;
            aVar.getClass();
            boolean z = aVar.c(str, str2) != null;
            MutableStateFlow<Object> v0bVar = aVar.h;
            Double d = (Double) ((cr0) v0bVar.getValue()).c.get(str);
            boolean zContains = ((cr0) v0bVar.getValue()).d.contains(str);
            vb8 vb8Var = new vb8("name", f86.c(str));
            vb8 vb8Var2 = new vb8("title", f86.c(zq0Var.b));
            vb8 vb8Var3 = new vb8("emoji", f86.c(zq0Var.c));
            Long l = zq0Var.f;
            arrayList.add(new c(bb7.j(vb8Var, vb8Var2, vb8Var3, new vb8("bytes", f86.b(Double.valueOf(l != null ? l.longValue() : 0L))), new vb8("local", f86.a(Boolean.valueOf(z))), new vb8("downloading", f86.a(Boolean.valueOf(d != null))), new vb8("download_progress", f86.b(Double.valueOf(d != null ? d.doubleValue() : 0.0d))), new vb8("download_failed", f86.a(Boolean.valueOf(zContains))))));
        }
        return new a(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(c53 c53Var, String str, mc3 mc3Var) {
        d53 d53Var;
        if (mc3Var instanceof d53) {
            d53Var = (d53) mc3Var;
            int i = d53Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                d53Var.b = i - Integer.MIN_VALUE;
            } else {
                d53Var = new d53(mc3Var);
            }
        } else {
            d53Var = new d53(mc3Var);
        }
        Object obj = d53Var.a;
        int i2 = d53Var.b;
        try {
            if (i2 == 0) {
                ac5.d(obj);
                zq0 zq0VarA = c53Var.a.f0.a(str);
                String str2 = zq0VarA != null ? zq0VarA.e : null;
                com.pickle.client.platform.audio.a aVar = c53Var.a.g0;
                d53Var.b = 1;
                Object objA = aVar.a(str, str2, d53Var);
                af3 af3Var = af3.a;
                if (objA == af3Var) {
                    return af3Var;
                }
            } else {
                if (i2 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
            }
            return zx5.e;
        } catch (BgmLibraryStore$DownloadError e) {
            if (e.equals(BgmLibraryStore$DownloadError.Offline.a)) {
                e2f e2fVar = zx5.d;
                return e2f.n("offline");
            }
            if (e.equals(BgmLibraryStore$DownloadError.HashMismatch.a)) {
                e2f e2fVar2 = zx5.d;
                return e2f.n("hash_mismatch");
            }
            e2f e2fVar3 = zx5.d;
            return e2f.n("failed");
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            e2f e2fVar4 = zx5.d;
            return e2f.n("failed");
        }
    }

    public static final void f(c53 c53Var, boolean z, String str, String str2) {
        c53Var.getClass();
        o10 o10Var = c53Var.a;
        n81 n81Var = c53Var.u;
        if (n81Var.a.i()) {
            n81Var.a.f();
            if (z) {
                p(c53Var);
                return;
            }
            return;
        }
        if (h(c53Var)) {
            return;
        }
        if (c73.p(c53Var)) {
            n(c53Var);
            return;
        }
        if (((u43) c53Var.e.getValue()).f) {
            o10Var.a0.i(xpc.b.a());
            n81Var.a();
            return;
        }
        bz0 bz0Var = new bz0(c53Var, z, str, str2);
        fg1 fg1Var = o10Var.u;
        int iOrdinal = fg1Var.l(gh8.X).ordinal();
        if (iOrdinal == 0) {
            n81Var.q = false;
            bz0Var.invoke();
            return;
        }
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        if (iOrdinal == 1) {
            n81Var.s.setValue(Boolean.TRUE);
            if (n81Var.q) {
                return;
            }
            n81Var.q = true;
            l(c53Var, "microphone", false, false);
            return;
        }
        if (iOrdinal != 2) {
            d21.g();
        } else {
            if (n81Var.p) {
                return;
            }
            n81Var.p = true;
            qce.f(o10Var.c, null, null, new uq1(fg1Var, c53Var, bz0Var, lc3Var, 22), 3);
        }
    }

    public static final boolean g(c53 c53Var) {
        c53Var.getClass();
        return c53Var.a.a0.e == p61.c;
    }

    public static final boolean h(c53 c53Var) {
        c53Var.getClass();
        return c53Var.u.a.i() || c53Var.a.o0.w().contains(dx9.b);
    }

    public static final void i(c53 c53Var) {
        c53Var.getClass();
        zv1 zv1Var = c53Var.u.a;
        if (zv1Var.i()) {
            zv1Var.d();
        } else if (!zv1Var.b.o0.w().contains(dx9.b)) {
            return;
        } else {
            zv1Var.e();
        }
        j(c53Var);
    }

    public static final void j(c53 c53Var) {
        c53Var.getClass();
        n81 n81Var = c53Var.u;
        o10 o10Var = c53Var.a;
        if (!o10Var.k1 || o10Var.l1) {
            return;
        }
        n81Var.h = null;
        a(c53Var);
        yg9 yg9VarG = ye6.g(o10Var.o0.D(), n81Var.a.i(), (sv2) o10Var.l0.j.getValue());
        if (yg9VarG != c53Var.D) {
            c53Var.D = yg9VarG;
            dha dhaVar = c53Var.E;
            dhaVar.getClass();
            if (dhaVar.f && !dhaVar.h) {
                dhaVar.g = yg9VarG;
                dhaVar.n.b(new vfa(yg9VarG));
            }
        }
        c53Var.e();
    }

    public static final void k(c53 c53Var) {
        c53Var.getClass();
        o10 o10Var = c53Var.a;
        hr0 hr0Var = c53Var.l;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        String str = hr0Var != null ? hr0Var.e : null;
        if (hr0Var != null) {
            String str2 = hr0Var.g;
            if (str != null) {
                com.pickle.client.platform.audio.a aVar = o10Var.g0;
                aVar.getClass();
                if (aVar.c(str, str2) != null) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (x16.d(c53Var.m, new vb8(str, str2))) {
                        return;
                    }
                    c53Var.m = new vb8(str, str2);
                    qce.f(o10Var.c, null, null, new e53(c53Var, str, lc3Var, 0), 3);
                    return;
                }
                return;
            }
        }
        c53Var.m = null;
    }

    public static final void l(c53 c53Var, String str, boolean z, boolean z2) {
        c53Var.getClass();
        c53Var.a.j.i("permission_outcome", bb7.j(new vb8("source", new xfb(str)), new vb8("state", new xfb(z ? "granted" : "denied")), new vb8("prompted", new ufb(z2)), new vb8("context", new xfb("session"))));
    }

    public static final void m(c53 c53Var) {
        c53Var.getClass();
        n81 n81Var = c53Var.u;
        if (((u43) c53Var.e.getValue()).l.k0) {
            List listN = c53Var.a.o0.n();
            if (listN == null || !listN.isEmpty()) {
                Iterator it = listN.iterator();
                while (it.hasNext()) {
                    if (((pz9) it.next()).b == dx9.b) {
                        return;
                    }
                }
            }
            if (n81Var.a.i()) {
                return;
            }
            c53Var.g(new bi2(18));
        }
    }

    public static final void n(c53 c53Var) {
        String strE;
        c53Var.getClass();
        tg3 tg3Var = ((u43) c53Var.e.getValue()).l.k;
        if (tg3Var != null) {
            LinkedHashMap linkedHashMap = o10.X1;
            String str = tg3Var.d;
            y10.b.getClass();
            strE = f00.e(str, y10.c);
        } else {
            strE = "";
        }
        c53Var.a.a0.i((x16.d(tg3Var != null ? tg3Var.k : null, "day") ? new r20(by8.m("You've used today's credits. They refill on ", strE, "."), by8.m("오늘 크레딧을 다 썼어요. ", strE, "에 다시 채워져요."), by8.m("今日のクレジットを使い切りました。", strE, "に補充されます。")) : new r20(by8.m("You've used this week's credits. They refill on ", strE, "."), by8.m("이번 주 크레딧을 다 썼어요. ", strE, "에 다시 채워져요."), by8.m("今週のクレジットを使い切りました。", strE, "に補充されます。"))).a());
        c53Var.u.a();
    }

    public static final void o(c53 c53Var) {
        o10 o10Var = c53Var.a;
        fg1 fg1Var = o10Var.u;
        int iOrdinal = fg1Var.l(gh8.f).ordinal();
        if (iOrdinal == 0) {
            o10Var.i0.i(false, true);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                d21.g();
            } else {
                qce.f(o10Var.c, null, null, new lj1(fg1Var, c53Var, null, 28), 3);
            }
        }
    }

    public static final void p(c53 c53Var) {
        c53Var.getClass();
        if (((u43) c53Var.e.getValue()).l.r != kp1.CRITTER || ((Boolean) c53Var.a.i0.e.getValue()).booleanValue()) {
            return;
        }
        o(c53Var);
    }
}
