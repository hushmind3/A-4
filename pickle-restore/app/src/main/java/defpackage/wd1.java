package defpackage;

import android.hardware.camera2.CaptureResult;
import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class wd1 implements tc1, AutoCloseable {
    public final cs7 a;
    public final pe5 b;
    public final zc3 c;
    public final ud1 d;
    public final vd1 e;
    public final int f;

    public wd1(cs7 cs7Var, pe5 pe5Var, zc3 zc3Var, v55 v55Var, ud1 ud1Var, vd1 vd1Var) {
        cs7Var.getClass();
        pe5Var.getClass();
        zc3Var.getClass();
        v55Var.getClass();
        ud1Var.getClass();
        vd1Var.getClass();
        this.a = cs7Var;
        this.b = pe5Var;
        this.c = zc3Var;
        this.d = ud1Var;
        this.e = vd1Var;
        o80 o80Var = xd1.a;
        o80Var.getClass();
        this.f = o80.b.incrementAndGet(o80Var);
    }

    public static Object c(wd1 wd1Var, List list, List list2, List list3, o27 o27Var, o27 o27Var2, o27 o27Var3, pd pdVar, nn0 nn0Var, long j, long j2, mc3 mc3Var, int i) {
        List list4 = (i & 8) != 0 ? null : list;
        List list5 = (i & 16) != 0 ? null : list2;
        List list6 = (i & 32) != 0 ? null : list3;
        pd pdVar2 = (i & 512) != 0 ? null : pdVar;
        nn0 nn0Var2 = (i & 1024) != 0 ? null : nn0Var;
        if (!wd1Var.a.a()) {
            return wd1Var.c.a(list4, list5, list6, o27Var, o27Var2, o27Var3, pdVar2, nn0Var2, 60, new Long(j), new Long(j2), mc3Var);
        }
        d21.n("Cannot call lock3A on ", wd1Var, " after close.");
        return null;
    }

    public static yy2 f(wd1 wd1Var, boolean z, boolean z2, long j) {
        if (wd1Var.a.a()) {
            d21.n("Cannot call lock3AForCapture on ", wd1Var, " after close.");
            return null;
        }
        zc3 zc3Var = wd1Var.c;
        zc3Var.getClass();
        Map map = zc3.q;
        Map map2 = z ? map : zc3.p;
        xc3 xc3Var = new xc3(0, z2, z);
        hr6 hr6Var = zc3Var.d;
        yy2 yy2Var = zc3.r;
        pe5 pe5Var = zc3Var.a;
        if (pe5Var.c.f() == null) {
            return yy2Var;
        }
        if (map2 != null) {
            map = map2;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            x16.d(((Map.Entry) it.next()).getValue(), 1);
        }
        ge9 ge9Var = new ge9(xc3Var, 60, Long.valueOf(j));
        hr6Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = hr6Var.a;
        copyOnWriteArrayList.add(ge9Var);
        Log.d("CXCP", "lock3AForCapture - sending a request to trigger ae precapture metering and af.");
        if (pe5Var.e(map)) {
            pe5Var.f(zc3Var.c.a());
            return ge9Var.d;
        }
        copyOnWriteArrayList.remove(ge9Var);
        return yy2Var;
    }

    public static yy2 p(wd1 wd1Var, long j, int i) {
        Map map;
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = (i & 1) != 0 ? null : bool;
        Boolean bool3 = (i & 4) != 0 ? null : bool;
        long j2 = (i & 32) != 0 ? 3000000000L : j;
        if (wd1Var.a.a()) {
            d21.n("Cannot call unlock3A on ", wd1Var, " after close.");
            return null;
        }
        zc3 zc3Var = wd1Var.c;
        Long l = new Long(j2);
        yy2 yy2Var = zc3.r;
        pe5 pe5Var = zc3Var.a;
        ke1 ke1Var = le1.o;
        le1 le1Var = zc3Var.b;
        ke1Var.getClass();
        Boolean bool4 = !ke1.a(le1Var) ? null : bool;
        if (!x16.d(bool2, bool) && !x16.d(bool4, bool) && !x16.d(bool3, bool)) {
            return n.a(new fe9(0, null));
        }
        if (pe5Var.c.f() == null) {
            return yy2Var;
        }
        if (x16.d(bool4, bool)) {
            Log.d("CXCP", "unlock3A - sending a request to unlock af first.");
            if (!pe5Var.e(zc3.o)) {
                Log.d("CXCP", "unlock3A - failed to send a request to unlock af first.");
                return yy2Var;
            }
            xe5.b(zc3Var.c, null, null, null, null, null, null, null, null, Boolean.FALSE, null, 767);
        }
        boolean zD = x16.d(bool2, bool);
        boolean zD2 = x16.d(bool4, bool);
        boolean zD3 = x16.d(bool3, bool);
        if (zD || zD2 || zD3) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (zD) {
                linkedHashMap.put(CaptureResult.CONTROL_AE_STATE, zc3.s);
            }
            if (zD2) {
                linkedHashMap.put(CaptureResult.CONTROL_AF_STATE, zc3.t);
            }
            if (zD3) {
                linkedHashMap.put(CaptureResult.CONTROL_AWB_STATE, zc3.u);
            }
            map = linkedHashMap;
        } else {
            map = wj4.a;
        }
        ge9 ge9Var = new ge9(new s82(2, map), 60, l);
        hr6 hr6Var = zc3Var.d;
        hr6Var.getClass();
        hr6Var.a.add(ge9Var);
        Boolean bool5 = x16.d(bool2, bool) ? Boolean.FALSE : null;
        Boolean bool6 = x16.d(bool3, bool) ? Boolean.FALSE : null;
        if (bool5 != null || bool6 != null) {
            Log.d("CXCP", "unlock3A - updating graph state, aeLock=" + bool5 + ", awbLock=" + bool6);
            xe5.b(zc3Var.c, null, null, null, null, null, null, null, bool5, null, bool6, 383);
        }
        pe5Var.f(zc3Var.c.a());
        return ge9Var.d;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.d.a) {
        }
        synchronized (this.e.a) {
        }
        this.a.b();
    }

    public final yy2 h() {
        pd pdVar = null;
        if (this.a.a()) {
            d21.n("Cannot call setTorchOn on ", this, " after close.");
            return null;
        }
        zc3 zc3Var = this.c;
        pd pdVar2 = ((o0b) zc3Var.c.a.a).a;
        List list = pd.b;
        if ((pdVar2 == null || pdVar2.a != 1) && (pdVar2 == null || pdVar2.a != 0)) {
            pdVar = new pd(1);
        }
        return zc3.b(zc3Var, pdVar, null, null, new py4(2), null, null, null, 118);
    }

    public final void i() {
        if (this.a.a()) {
            d21.n("Cannot call stopRepeating on ", this, " after close.");
        } else {
            this.b.d(null);
        }
    }

    public final void l(ArrayList arrayList) {
        Object obj;
        if (this.a.a()) {
            d21.n("Cannot call submit on ", this, " after close.");
            return;
        }
        if (arrayList.isEmpty()) {
            in3.j("Cannot call submit with an empty list of Requests!");
            return;
        }
        pe5 pe5Var = this.b;
        pe5Var.getClass();
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i);
                i++;
            }
        } while (((sb9) obj).f == null);
        sb9 sb9Var = (sb9) obj;
        if (sb9Var == null || pe5Var.b.d != null) {
            oe5 oe5Var = pe5Var.c;
            if (oe5Var.g.T(new ce5(arrayList))) {
                return;
            }
            oe5Var.a(arrayList);
            return;
        }
        StringBuilder sb = new StringBuilder("Cannot submit ");
        sb.append(sb9Var);
        zu5 zu5Var = sb9Var.f;
        sb.append(" with input request ");
        sb.append(zu5Var);
        sb.append(" to ");
        sb.append(pe5Var);
        sb.append(" because CameraGraph was not configured to support reprocessing");
        throw new IllegalStateException(sb.toString().toString());
    }

    public final yy2 s(boolean z) {
        if (this.a.a()) {
            d21.n("Cannot call unlock3APostCapture on ", this, " after close.");
            return null;
        }
        yy2 yy2Var = zc3.r;
        zc3 zc3Var = this.c;
        pe5 pe5Var = zc3Var.a;
        if (pe5Var.c.f() != null) {
            Log.d("CXCP", "unlock3APostCapture - sending a request to reset af and ae precapture metering.");
            if (pe5Var.e(z ? zc3.z : zc3.y)) {
                ge9 ge9Var = z ? new ge9(zc3.A, null, null) : new ge9(wj4.a);
                hr6 hr6Var = zc3Var.d;
                hr6Var.getClass();
                hr6Var.a.add(ge9Var);
                pe5Var.f(zc3Var.c.a());
                return ge9Var.d;
            }
        }
        return yy2Var;
    }

    public final String toString() {
        return "CameraGraph.Session-" + this.f;
    }
}
