package defpackage;

import android.content.Context;
import android.hardware.camera2.CaptureRequest;
import android.os.PowerManager;
import android.os.Trace;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class js6 {
    public final Context a;
    public final xg9 b;
    public final kotlinx.coroutines.CoroutineScope c;
    public final MutableStateFlow<Object> d;
    public final StateFlow<Object> e;
    public final MutableStateFlow<Object> f;
    public final StateFlow<Object> g;
    public final MutableStateFlow<Object> h;
    public final StateFlow<Object> i;
    public final MutableStateFlow<Object> j;
    public final StateFlow<Object> k;
    public dh1 l;
    public boolean m;
    public kotlinx.coroutines.Job n;
    public int o;
    public fu8 p;
    public co5 q;
    public dn6 r;
    public volatile x4c s;
    public int t;
    public int u;
    public kotlinx.coroutines.Job v;
    public boolean w;
    public final PowerManager x;
    public final ExecutorService y;

    public js6(Context context, xg9 xg9Var, kotlinx.coroutines.CoroutineScope ec3Var) {
        ec3Var.getClass();
        this.a = context;
        this.b = xg9Var;
        this.c = ec3Var;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow<Object> v0bVarA = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(bool);
        this.d = v0bVarA;
        this.e = FlowKt.asStateFlow(v0bVarA);
        MutableStateFlow<Object> v0bVarA2 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(bool);
        this.f = v0bVarA2;
        this.g = FlowKt.asStateFlow(v0bVarA2);
        MutableStateFlow<Object> v0bVarA3 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this.h = v0bVarA3;
        this.i = FlowKt.asStateFlow(v0bVarA3);
        MutableStateFlow<Object> v0bVarA4 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(null);
        this.j = v0bVarA4;
        this.k = FlowKt.asStateFlow(v0bVarA4);
        this.m = true;
        this.t = 30;
        this.u = 30;
        PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
        this.x = powerManager;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        this.y = executorServiceNewSingleThreadExecutor;
        if (powerManager != null) {
            powerManager.addThermalStatusListener(new wu2(this, 1), new fs6(this, 0));
        }
        qce.f(ec3Var, null, null, new hs6(this, null, 0), 3);
    }

    public final void a(int i) {
        Range range;
        String str;
        MutableStateFlow<Object> v0bVar = this.f;
        dn6 dn6Var = this.r;
        if (dn6Var == null) {
            return;
        }
        boolean z = i == 30 && !((Boolean) v0bVar.getValue()).booleanValue() && this.m;
        Set setO = ((a45) dn6Var.a()).a.o();
        setO.getClass();
        if (setO.isEmpty()) {
            range = null;
        } else {
            Set set = setO;
            ArrayList arrayList = new ArrayList(at2.e(set, 10));
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add((Integer) ((Range) it.next()).getUpper());
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (((Integer) obj).intValue() <= i) {
                    arrayList2.add(obj);
                }
            }
            Integer num = (Integer) zs2.S(arrayList2);
            if (num == null) {
                Iterator it2 = set.iterator();
                if (!it2.hasNext()) {
                    zq9.t();
                    return;
                }
                Integer num2 = (Integer) ((Range) it2.next()).getUpper();
                while (it2.hasNext()) {
                    Integer num3 = (Integer) ((Range) it2.next()).getUpper();
                    if (num2.compareTo(num3) > 0) {
                        num2 = num3;
                    }
                }
                num = num2;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : set) {
                if (x16.d(((Range) obj2).getUpper(), num)) {
                    arrayList3.add(obj2);
                }
            }
            if (z) {
                Iterator it3 = arrayList3.iterator();
                if (!it3.hasNext()) {
                    zq9.t();
                    return;
                }
                Object next = it3.next();
                if (it3.hasNext()) {
                    Integer num4 = (Integer) ((Range) next).getLower();
                    do {
                        Object next2 = it3.next();
                        Integer num5 = (Integer) ((Range) next2).getLower();
                        if (num4.compareTo(num5) < 0) {
                            next = next2;
                            num4 = num5;
                        }
                    } while (it3.hasNext());
                }
                range = (Range) next;
            } else {
                Iterator it4 = arrayList3.iterator();
                if (!it4.hasNext()) {
                    zq9.t();
                    return;
                }
                Object next3 = it4.next();
                if (it4.hasNext()) {
                    Integer num6 = (Integer) ((Range) next3).getLower();
                    do {
                        Object next4 = it4.next();
                        Integer num7 = (Integer) ((Range) next4).getLower();
                        if (num6.compareTo(num7) > 0) {
                            next3 = next4;
                            num6 = num7;
                        }
                    } while (it4.hasNext());
                }
                range = (Range) next3;
            }
        }
        if (range == null) {
            return;
        }
        pc1 pc1Var = (pc1) ((mc) dn6Var.f()).d;
        pc1Var.getClass();
        u4f.a("CameraControl doesn't contain Camera2 implementation.", pc1Var instanceof mc1);
        r91 r91Var = ((mc1) pc1Var).f;
        uq7 uq7VarD = uq7.d();
        CaptureRequest.Key key = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
        key.getClass();
        uq7VarD.m(mee.b(key), range);
        ri9 ri9Var = new ri9(j78.b(uq7VarD), 16);
        r91Var.getClass();
        s91 s91Var = r91Var.a;
        synchronized (s91Var.a) {
            s91Var.c = new xa1(0);
        }
        s91Var.a(ri9Var);
        bhe.g(mye.b(r91Var.a.b(r91Var.d, true), "setCaptureRequestOptions"));
        this.t = i;
        dh1 dh1Var = this.l;
        if (dh1Var != null) {
            vb8 vb8Var = new vb8("fps", new vfb(((Number) range.getUpper()).intValue()));
            PowerManager powerManager = this.x;
            int currentThermalStatus = powerManager != null ? powerManager.getCurrentThermalStatus() : 0;
            if (currentThermalStatus >= 4) {
                str = "critical";
            } else if (currentThermalStatus >= 2) {
                str = "serious";
            } else {
                str = currentThermalStatus >= 1 ? "fair" : "nominal";
            }
            dh1Var.i("camera_thermal_gate", bb7.j(vb8Var, new vb8("thermal", new xfb(str)), new vb8("minimized", new ufb(((Boolean) v0bVar.getValue()).booleanValue())), new vb8("displayable", new ufb(this.m))));
        }
    }

    public final Object b(is6 is6Var) {
        oh1 oh1Var = new oh1(1, pia.c(is6Var));
        oh1Var.u();
        fu8 fu8Var = fu8.b;
        rn1 rn1VarA = e5f.a(this.a);
        rn1VarA.a(new ew1(oh1Var, rn1VarA, 1), new rj5(this, 2));
        return oh1Var.s();
    }

    public final void c(fu8 fu8Var, boolean z) {
        j();
        tf1 tf1Var = z ? tf1.b : tf1.c;
        tf1Var.getClass();
        xa1 xa1Var = new xa1(2);
        uc9 uc9Var = new uc9(zyd.a, new vc9(new Size(1280, 720)));
        gh0 gh0Var = sp5.M;
        uq7 uq7Var = xa1Var.b;
        uq7Var.m(gh0Var, uc9Var);
        uq7Var.m(ho5.b, 0);
        uq7Var.m(ho5.e, 1);
        ho5 ho5Var = new ho5(j78.b(uq7Var));
        sp5.E(ho5Var);
        co5 co5Var = new co5(ho5Var);
        co5Var.I(this.y, new m65(this, 10));
        try {
            this.r = fu8Var.a(hu8.X, tf1Var, co5Var);
            this.q = co5Var;
            this.t = 30;
            a(e());
        } catch (Exception e) {
            Log.w("LiveVideoController", "camera_bind_failed ".concat(e.getClass().getSimpleName()));
        }
    }

    public final void d() {
        this.o++;
        kotlinx.coroutines.Job wzaVar = this.n;
        if (wzaVar != null) {
            wzaVar.cancel(null);
        }
        this.n = null;
        g17 g17Var = (g17) this.j.getValue();
        boolean z = this.s != null;
        j();
        this.j.setValue(null);
        MutableStateFlow<Object> v0bVar = this.d;
        Boolean bool = Boolean.FALSE;
        v0bVar.getClass();
        v0bVar.setValue(bool);
        MutableStateFlow<Object> v0bVar2 = this.f;
        v0bVar2.getClass();
        v0bVar2.setValue(bool);
        this.s = null;
        if (g17Var == null || !z) {
            return;
        }
        g17Var.l.c();
        r07 r07Var = this.b.h().B;
        int i = r07.Q;
        r07Var.F(g17Var, true);
    }

    public final int e() {
        return Math.min(this.u, !((Boolean) this.f.getValue()).booleanValue() && this.m ? 30 : 15);
    }

    public final void f() {
        int iE;
        if (((Boolean) this.d.getValue()).booleanValue() && (iE = e()) != this.t) {
            a(iE);
        }
    }

    public final void g() {
        if (((Boolean) this.d.getValue()).booleanValue()) {
            kotlinx.coroutines.Job wzaVar = this.n;
            if (wzaVar == null || !wzaVar.isActive()) {
                boolean z = this.u < 30;
                if (this.w == z) {
                    return;
                }
                dh1 dh1Var = this.l;
                if (dh1Var != null) {
                    Map mapSingletonMap = Collections.singletonMap("degraded", new ufb(z));
                    mapSingletonMap.getClass();
                    dh1Var.i("camera_bitrate_gate", mapSingletonMap);
                }
                h();
            }
        }
    }

    public final void h() {
        if (((Boolean) this.d.getValue()).booleanValue()) {
            boolean zBooleanValue = ((Boolean) this.f.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) this.h.getValue()).booleanValue();
            j();
            this.s = null;
            this.j.setValue(null);
            MutableStateFlow<Object> v0bVar = this.d;
            Boolean bool = Boolean.FALSE;
            v0bVar.getClass();
            v0bVar.setValue(bool);
            i(zBooleanValue, zBooleanValue2);
        }
    }

    public final void i(boolean z, boolean z2) {
        if (((Boolean) this.d.getValue()).booleanValue()) {
            return;
        }
        kotlinx.coroutines.Job wzaVar = this.n;
        if (wzaVar == null || !wzaVar.isActive()) {
            int i = this.o + 1;
            this.o = i;
            this.n = qce.f(this.c, null, null, new is6(this, i, z2, z, null), 3);
        }
    }

    public final void j() {
        this.r = null;
        co5 co5Var = this.q;
        if (co5Var == null) {
            return;
        }
        this.q = null;
        synchronized (co5Var.r) {
            try {
                eo5 eo5Var = co5Var.s;
                if (eo5Var != null) {
                    eo5Var.i(null, null);
                }
                if (co5Var.u != null) {
                    co5Var.e = 2;
                    co5Var.r();
                }
                co5Var.t = null;
                co5Var.u = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        fu8 fu8Var = this.p;
        if (fu8Var != null) {
            int i = 0;
            fg1 fg1Var = fu8Var.a;
            gzb[] gzbVarArr = (gzb[]) Arrays.copyOf(new gzb[]{co5Var}, 1);
            moe.a("CX:unbind");
            try {
                aoe.h();
                fh1 fh1Var = (fh1) fg1Var.d;
                if (fh1Var != null) {
                    i9 i9Var = fh1Var.g;
                    if (i9Var == null) {
                        throw new IllegalStateException("CameraX not initialized yet.");
                    }
                    uc1 uc1Var = (uc1) i9Var.f;
                    synchronized (uc1Var.b) {
                        i = uc1Var.e;
                    }
                }
                if (i == 2) {
                    throw new UnsupportedOperationException("Unbind UseCase is not supported in concurrent camera mode, call unbindAll() first.");
                }
                hn6 hn6Var = (hn6) fg1Var.e;
                hn6Var.getClass();
                hn6Var.j(new k04(kotlin.collections.ArraysKt.filterNotNull(gzbVarArr), vj4.a), (HashSet) fg1Var.h);
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
    }
}
