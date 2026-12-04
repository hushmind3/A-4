package defpackage;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.runtime.j;
import com.pickle.client.platform.audio.CallForegroundService;
import java.io.File;
import java.util.Set;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class zv1 {
    public final c53 a;
    public final o10 b;
    public final MutableStateFlow<Object> c;
    public final StateFlow<Object> d;
    public boolean e;
    public boolean f;
    public final androidx.compose.runtime.MutableState<Object> g;
    public final androidx.compose.runtime.MutableState<Object> h;
    public final androidx.compose.runtime.MutableState<Object> i;
    public final androidx.compose.runtime.MutableState<Object> j;
    public kotlinx.coroutines.Job k;
    public kotlinx.coroutines.Job l;
    public kotlinx.coroutines.Job m;
    public boolean n;

    public zv1(c53 c53Var, o10 o10Var) {
        this.a = c53Var;
        this.b = o10Var;
        MutableStateFlow<Object> v0bVarA = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(0L);
        this.c = v0bVarA;
        this.d = FlowKt.asStateFlow(v0bVarA);
        Boolean bool = Boolean.FALSE;
        this.g = j.f(bool);
        this.h = j.f(bool);
        this.i = j.f(bool);
        this.j = j.f(bool);
    }

    public final void a() {
        kotlinx.coroutines.Job wzaVar;
        o10 o10Var = this.b;
        kotlinx.coroutines.CoroutineScope ec3Var = o10Var.c;
        kotlinx.coroutines.Job wzaVar2 = this.k;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        if (wzaVar2 != null) {
            wzaVar2.cancel(null);
        }
        this.k = qce.f(ec3Var, null, null, new db(this, lc3Var, 17), 3);
        e17 e17Var = o10Var.d0;
        if (e17Var.k == null) {
            e17Var.l = false;
            e17Var.k = e17Var.d();
        }
        m81 m81Var = o10Var.c0;
        String strH = k83.h(this.a);
        m81Var.getClass();
        e91 e91Var = (e91) m81Var.e;
        if (e91Var != null && ((wzaVar = (kotlinx.coroutines.Job) m81Var.g) == null || !wzaVar.isActive())) {
            int i = m81Var.a + 1;
            m81Var.a = i;
            m81Var.b = false;
            ne0 ne0Var = (ne0) m81Var.c;
            ne0Var.d = le0.b;
            ne0Var.e = null;
            ne0Var.a();
            Uri uriFromParts = Uri.fromParts("sip", strH.length() == 0 ? "pickle" : strH, null);
            uriFromParts.getClass();
            kotlinx.coroutines.Job wzaVarF = qce.f((kotlinx.coroutines.CoroutineScope) m81Var.d, null, cf3.b, new e90(e91Var, new f61(uriFromParts, strH), i, m81Var, (kotlin.coroutines.Continuation<Object>) null, 2), 1);
            m81Var.g = wzaVarF;
            wzaVarF.start();
        }
        ne0 ne0Var2 = o10Var.b0;
        if (!ne0Var2.c) {
            ne0Var2.c = true;
            ne0Var2.a();
        }
        r(o61.RINGING);
        kotlinx.coroutines.Job wzaVar3 = this.l;
        if (wzaVar3 != null) {
            wzaVar3.cancel(null);
        }
        this.l = qce.f(ec3Var, null, null, new lj1(this, lc3Var, 6), 3);
        b();
    }

    public final void b() {
        MutableStateFlow<Object> v0bVar = this.c;
        v0bVar.setValue(Long.valueOf(((Number) v0bVar.getValue()).longValue() + 1));
    }

    public final void c() {
        if (i()) {
            d();
        } else if (this.b.o0.w().contains(dx9.b)) {
            e();
        }
    }

    public final void d() {
        kotlinx.coroutines.Job wzaVar = this.m;
        if (wzaVar != null) {
            wzaVar.cancel(null);
        }
        this.m = null;
        this.n = false;
        p(false);
        n(false);
        o(false);
        q(false);
        b();
        wz9 wz9Var = this.b.o0;
        ty0 ty0Var = new ty0(23);
        Set set = wz9.B;
        wz9Var.L(ty0Var, true);
        c53 c53Var = this.a;
        c53Var.u.getClass();
        n81 n81Var = c53Var.u;
        if (this.e && n81Var.i == null) {
            n81Var.h = null;
            g53.a(c53Var);
            m();
        }
        g53.m(c53Var);
    }

    public final void e() {
        wz9 wz9Var = this.b.o0;
        ty0 ty0Var = new ty0(22);
        Set set = wz9.B;
        wz9Var.L(ty0Var, true);
        c53 c53Var = this.a;
        c53Var.u.getClass();
        n81 n81Var = c53Var.u;
        if (this.e && n81Var.i == null) {
            n81Var.h = null;
            g53.a(c53Var);
            m();
        }
        g53.m(c53Var);
    }

    public final void f() {
        if (i()) {
            kotlinx.coroutines.Job wzaVar = this.m;
            kotlin.coroutines.Continuation<Object> lc3Var = null;
            if (wzaVar != null) {
                wzaVar.cancel(null);
            }
            this.n = true;
            n(false);
            o(true);
            b();
            this.m = qce.f(this.b.c, null, null, new xv(k(0.4d, "expand_hold"), this, lc3Var, 1), 3);
        }
    }

    public final boolean g() {
        wz9 wz9Var = this.b.o0;
        yx3 yx3VarI = wz9Var.i();
        if (yx3VarI == null) {
            return true;
        }
        return !x16.d(wz9Var.f(), yx3VarI.a);
    }

    public final boolean h() {
        return ((Boolean) ((androidx.compose.runtime.MutableState<Object>) this.h).getValue()).booleanValue();
    }

    public final boolean i() {
        return ((Boolean) ((androidx.compose.runtime.MutableState<Object>) this.g).getValue()).booleanValue();
    }

    public final void j() {
        kotlinx.coroutines.Job wzaVar;
        if (i()) {
            if (!this.n || (wzaVar = this.m) == null) {
                return;
            }
            wzaVar.cancel(null);
            this.m = null;
            this.n = false;
            q(g());
            n(true);
            b();
            return;
        }
        o10 o10Var = this.b;
        wz9 wz9Var = o10Var.o0;
        if (wz9Var.w().contains(dx9.b)) {
            kotlinx.coroutines.Job wzaVar2 = this.m;
            if (wzaVar2 != null) {
                wzaVar2.cancel(null);
            }
            n(false);
            q(false);
            o(false);
            p(true);
            b();
            this.m = qce.f(o10Var.c, null, null, new l9(k(0.05d, "mount_hold"), this, wz9Var, null, 1), 3);
        }
    }

    public final double k(double d, String str) {
        Double d2;
        en7 en7Var = (en7) ((sv2) this.b.l0.j.getValue()).c.a.get("call-card-fold");
        return (en7Var == null || (d2 = (Double) en7Var.c.get(str)) == null) ? d : d2.doubleValue();
    }

    public final void l(String str) {
        o10 o10Var = this.b;
        t61 t61Var = o10Var.a0;
        t61Var.getClass();
        if (!t61Var.j && t61Var.e == p61.a) {
            t61Var.l = str;
            t61Var.g = null;
        }
        this.e = true;
        c81 c81Var = o10Var.b0.b;
        c81Var.a();
        c81Var.f = Boolean.TRUE;
        c81Var.b = true;
        c81Var.f();
    }

    public final void m() {
        boolean z;
        kotlinx.coroutines.Job wzaVar = this.k;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        if (wzaVar != null) {
            wzaVar.cancel(null);
        }
        this.k = null;
        kotlinx.coroutines.Job wzaVar2 = this.l;
        if (wzaVar2 != null) {
            wzaVar2.cancel(null);
        }
        this.l = null;
        o10 o10Var = this.b;
        e17 e17Var = o10Var.d0;
        File file = e17.m;
        e17Var.e(null);
        this.f = false;
        kotlinx.coroutines.Job wzaVar3 = this.m;
        if (wzaVar3 != null) {
            wzaVar3.cancel(null);
        }
        this.m = null;
        this.n = false;
        boolean z2 = true;
        if (i() || h() || ((Boolean) ((androidx.compose.runtime.MutableState<Object>) this.i).getValue()).booleanValue() || ((Boolean) ((androidx.compose.runtime.MutableState<Object>) this.j).getValue()).booleanValue()) {
            p(false);
            n(false);
            o(false);
            q(false);
            z = true;
        } else {
            z = false;
        }
        if (this.e) {
            this.e = false;
            CallForegroundService.a = null;
            Application application = o10Var.a;
            application.stopService(new Intent(application, (Class<?>) CallForegroundService.class));
            o10Var.b0.d();
            m81 m81Var = o10Var.c0;
            androidx.core.telecom.CallControlScope n61Var = (androidx.core.telecom.CallControlScope) m81Var.h;
            kotlinx.coroutines.Job wzaVar4 = (kotlinx.coroutines.Job) m81Var.g;
            m81Var.g = null;
            m81Var.h = null;
            m81Var.a++;
            if (wzaVar4 != null && wzaVar4.isActive()) {
                ne0 ne0Var = (ne0) m81Var.c;
                if (ne0Var.c) {
                    ne0Var.d = le0.e;
                    ne0Var.e = null;
                    ne0Var.a();
                }
            }
            if (n61Var != null) {
                qce.f((kotlinx.coroutines.CoroutineScope) m81Var.d, null, null, new r1(m81Var, n61Var, wzaVar4, lc3Var, 22), 3);
            }
        } else {
            z2 = z;
        }
        if (z2) {
            b();
        }
    }

    public final void n(boolean z) {
        ((androidx.compose.runtime.MutableState<Object>) this.h).setValue(Boolean.valueOf(z));
    }

    public final void o(boolean z) {
        ((androidx.compose.runtime.MutableState<Object>) this.i).setValue(Boolean.valueOf(z));
    }

    public final void p(boolean z) {
        ((androidx.compose.runtime.MutableState<Object>) this.g).setValue(Boolean.valueOf(z));
    }

    public final void q(boolean z) {
        ((androidx.compose.runtime.MutableState<Object>) this.j).setValue(Boolean.valueOf(z));
    }

    public final void r(o61 o61Var) {
        Double d;
        if (this.e) {
            o10 o10Var = this.b;
            Application application = o10Var.a;
            t61 t61Var = o10Var.a0;
            if (o61Var == o61.NONE) {
                yv1 yv1Var = CallForegroundService.a;
                application.stopService(new Intent(application, (Class<?>) CallForegroundService.class));
                return;
            }
            CallForegroundService.a = new yv1(this, 0);
            c53 c53Var = this.a;
            String strH = k83.h(c53Var);
            Long lValueOf = null;
            o61 o61Var2 = o61.ACTIVE;
            if (o61Var == o61Var2 && (d = t61Var.g) != null) {
                lValueOf = Long.valueOf((long) d.doubleValue());
            }
            String strA = o61Var == o61Var2 ? xpc.d.a() : xpc.a.a();
            Intent intentPutExtra = new Intent(application, (Class<?>) CallForegroundService.class).setAction("com.pickle.client.platform.audio.CALL_UPDATE").putExtra("character_name", strH).putExtra("status_label", strA).putExtra("muted", c53Var.u.j).putExtra("muted_label", xpc.e.a()).putExtra("hang_up_label", xpc.c.a());
            intentPutExtra.getClass();
            if (lValueOf != null) {
                intentPutExtra.putExtra("connected_at", lValueOf.longValue());
            }
            try {
                application.startForegroundService(intentPutExtra);
            } catch (Exception unused) {
            }
        }
    }
}
