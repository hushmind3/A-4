package defpackage;

import android.app.NotificationManager;
import com.google.crypto.tink.shaded.protobuf.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class c53 {
    public kotlinx.coroutines.Job A;
    public final uqb B;
    public boolean C;
    public yg9 D;
    public final dha E;
    public final o10 a;
    public final p9 b;
    public final String c;
    public final MutableStateFlow<Object> d;
    public final StateFlow<Object> e;
    public yh9 f;
    public String g;
    public kotlin.jvm.functions.Function0<Object> h;
    public jl6 i;
    public kotlin.jvm.functions.Function0<Object> j;
    public final ArrayList k;
    public hr0 l;
    public vb8 m;
    public final ArrayList n;
    public kotlinx.coroutines.Job o;
    public boolean p;
    public kotlinx.coroutines.Job q;
    public v36 r;
    public final zz9 s;
    public final lo2 t;
    public final n81 u;
    public final zc0 v;
    public boolean w;
    public boolean x;
    public boolean y;
    public kotlinx.coroutines.Job z;

    public c53(o10 o10Var, p9 p9Var, String str, boolean z) {
        Object value;
        u43 u43Var;
        t43 t43Var;
        String str2;
        kp1 kp1VarX;
        kp1 kp1Var;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String strD;
        str.getClass();
        this.a = o10Var;
        this.b = p9Var;
        this.c = str;
        MutableStateFlow<Object> v0bVarA = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new u43(z, 3967));
        this.d = v0bVarA;
        this.e = FlowKt.asStateFlow(v0bVarA);
        this.g = "";
        this.h = new hl1(23);
        this.k = new ArrayList();
        this.n = new ArrayList();
        kotlinx.coroutines.CoroutineScope ec3Var = o10Var.c;
        this.s = new zz9(ec3Var);
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        this.t = new lo2(ec3Var, o10Var, p9Var, new ea(this, lc3Var, 6), new uq1(this, lc3Var, 21));
        this.u = new n81(this, o10Var);
        this.v = new zc0(17);
        np1 np1Var = o10Var.P0;
        mp1 mp1VarA = np1Var.a(str);
        o10 o10Var2 = np1Var.a.a;
        do {
            value = v0bVarA.getValue();
            u43Var = (u43) value;
            t43Var = u43Var.l;
            String str9 = this.c;
            str9.getClass();
            List list = np1.b;
            String strD2 = o10Var2.d.d.d(bie.i("character.name", str9));
            str2 = strD2 == null ? "Pickle" : strD2;
            if (mp1VarA != null) {
                String str10 = mp1VarA.a;
                kp1.b.getClass();
                kp1VarX = gr2.x(str10);
            } else {
                kp1VarX = t43Var.r;
            }
            kp1Var = kp1VarX;
            str3 = mp1VarA != null ? mp1VarA.b : t43Var.s;
            str4 = mp1VarA != null ? mp1VarA.c : t43Var.t;
            str5 = mp1VarA != null ? mp1VarA.d : t43Var.u;
            str6 = mp1VarA != null ? mp1VarA.e : t43Var.v;
            String str11 = this.c;
            str11.getClass();
            String strD3 = o10Var2.d.d.d(bie.i("character.bubble_tint", str11));
            str7 = strD3 == null ? "" : strD3;
            String str12 = this.c;
            str12.getClass();
            String strD4 = o10Var2.d.d.d(bie.i("character.body_tint_dark", str12));
            str8 = strD4 == null ? "" : strD4;
            e96 e96Var = this.a.Q0;
            String str13 = this.c;
            e96Var.getClass();
            str13.getClass();
            strD = ((jz) e96Var.b).a.d.d.d("profile.display_name.".concat(str13));
        } while (!v0bVarA.compareAndSet(value, u43.a(u43Var, null, null, null, false, false, false, false, null, false, null, t43.a(t43Var, null, null, false, null, 0, null, null, null, null, null, str2, null, null, null, null, kp1Var, str3, str4, str5, str6, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, strD == null ? "" : strD, null, null, null, null, null, null, false, null, null, str7, str8, -4065281, -8388609, 1), 2047)));
        if (x16.d(mp1VarA != null ? mp1VarA.a : null, "jaum")) {
            String str14 = mp1VarA.b;
            v36 v36Var = str14.length() == 0 ? null : new v36(str14, mp1VarA.c, mp1VarA.d);
            if (v36Var != null) {
                v56.B.o(this.a.a).k(v36Var, new pm2(12));
            }
        }
        int i = 0;
        this.B = new uqb(new b10(this.a, lc3Var, i));
        this.C = true;
        this.D = yg9.NONE;
        o10 o10Var3 = this.a;
        this.E = new dha(o10Var3.U, o10Var3.X, o10Var3.j, new fg1(new pm2(13), new pm2(14), new rs1(this, 5), new bi2(16), new pm2(15), new bi2(15), new o43(this, i), new rs1(this, 1), new o43(this, 4), new o43(this, 6), new o43(this, 7)), o10Var3.c);
    }

    public final void a() {
        boolean z;
        if (!this.w || this.x) {
            return;
        }
        o10 o10Var = this.a;
        ArrayList arrayListD = o10Var.o0.D();
        int i = 0;
        if (this.u.a.i()) {
            z = true;
        } else {
            Iterator it = new mb7(arrayListD).iterator();
            while (true) {
                ListIterator listIterator = (ListIterator) ((gf9) it).b;
                if (listIterator.hasPrevious()) {
                    ry9 ry9Var = (ry9) listIterator.previous();
                    if (ry9Var == dx9.b) {
                        z = true;
                    } else {
                        ry9Var.getClass();
                        if ((ry9Var instanceof cx9) || ry9Var == sw9.b) {
                        }
                    }
                }
                z = false;
            }
        }
        if (z == this.y) {
            return;
        }
        this.y = z;
        kotlinx.coroutines.Job wzaVar = this.A;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        if (wzaVar != null) {
            wzaVar.cancel(null);
        }
        this.A = null;
        if (!z) {
            this.A = qce.f(o10Var.c, null, null, new v43(this, lc3Var, i), 3);
            return;
        }
        xg9 xg9Var = o10Var.X;
        if (xg9Var.C) {
            return;
        }
        xg9Var.C = true;
        xg9Var.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum b(mc3 mc3Var) {
        w43 w43Var;
        Object objW;
        af3 af3Var;
        if (mc3Var instanceof w43) {
            w43Var = (w43) mc3Var;
            int i = w43Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                w43Var.c = i - Integer.MIN_VALUE;
            } else {
                w43Var = new w43(this, mc3Var);
            }
        } else {
            w43Var = new w43(this, mc3Var);
        }
        Object obj = w43Var.a;
        int i2 = w43Var.c;
        if (i2 != 0 && i2 != 1) {
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ac5.d(obj);
        do {
            MutableStateFlow<Object> v0bVar = this.d;
            if (((u43) v0bVar.getValue()).i != s43.a || !((u43) v0bVar.getValue()).h || this.x) {
                return ((u43) v0bVar.getValue()).i;
            }
            kotlinx.coroutines.CompletableDeferred<Object> yy2VarB = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(null);
            this.k.add(yy2VarB);
            w43Var.c = 1;
            objW = yy2VarB.await(w43Var);
            af3Var = af3.a;
        } while (objW != af3Var);
        return af3Var;
    }

    public final void c() {
        ArrayList arrayList = this.k;
        List listO0 = zs2.o0(arrayList);
        arrayList.clear();
        Iterator it = listO0.iterator();
        while (it.hasNext()) {
            ((kotlinx.coroutines.CompletableDeferred<Object>) ((kotlinx.coroutines.CompletableDeferred<Object>) it.next())).complete(kotlin.Unit.INSTANCE);
        }
    }

    public final void d() {
        dha dhaVar = this.E;
        dhaVar.h = true;
        dhaVar.n.b(bga.a);
        o10 o10Var = this.a;
        vp vpVar = o10Var.Q;
        vpVar.c = null;
        vpVar.d = null;
        NotificationManager notificationManager = (NotificationManager) vpVar.b;
        if (notificationManager != null) {
            notificationManager.cancel(4002);
        }
        o10Var.X.f();
    }

    public final void e() {
        n81 n81Var = this.u;
        if (n81Var.i != null || n81Var.a.e || !this.w || this.x) {
            return;
        }
        dha dhaVar = this.E;
        boolean z = dhaVar.f;
        tea teaVar = dhaVar.n;
        if (!z || dhaVar.h || x16.d(teaVar.c.a, sga.a)) {
            return;
        }
        o10 o10Var = this.a;
        o10Var.V.h();
        teaVar.b(mfa.a);
        o14 o14Var = this.t.i;
        if (o14Var != null) {
            o14Var.a(false);
        }
        qce.f(o10Var.c, null, null, new v43(this, null, 19), 3);
        dh1 dh1Var = o10Var.j;
        Map mapSingletonMap = Collections.singletonMap("phase", new xfb("suspend"));
        mapSingletonMap.getClass();
        dh1Var.i("session_background_suspend", mapSingletonMap);
    }

    public final void f(r43 r43Var) {
        s43 s43Var;
        Object value;
        kotlin.jvm.functions.Function0<Object> w77Var;
        r43Var.getClass();
        MutableStateFlow<Object> v0bVar = this.d;
        s43 s43Var2 = ((u43) v0bVar.getValue()).i;
        s43 s43Var3 = s43.b;
        if (s43Var2 == s43Var3) {
            return;
        }
        boolean z = r43Var.b;
        lo2 lo2Var = this.t;
        if (z) {
            lo2Var.k = true;
        }
        boolean z2 = lo2Var.k;
        Map map = c73.a;
        if (r43Var.a) {
            s43Var = s43Var3;
        } else {
            s43Var = (!z2 || z || r43Var.c) ? s43.a : s43.c;
        }
        if (s43Var == ((u43) v0bVar.getValue()).i) {
            return;
        }
        do {
            value = v0bVar.getValue();
        } while (!v0bVar.compareAndSet(value, u43.a((u43) value, null, null, null, false, false, false, false, s43Var, false, null, null, 3839)));
        c();
        if (s43Var != s43Var3 || (w77Var = this.j) == null) {
            return;
        }
        w77Var.invoke();
    }

    public final void g(Function1 function1) {
        MutableStateFlow<Object> v0bVar;
        Object value;
        u43 u43Var;
        do {
            v0bVar = this.d;
            value = v0bVar.getValue();
            u43Var = (u43) value;
        } while (!v0bVar.compareAndSet(value, u43.a(u43Var, null, null, null, false, false, false, false, null, false, null, (t43) function1.invoke(u43Var.l), 2047)));
    }
}
