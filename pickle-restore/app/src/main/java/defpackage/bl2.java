package defpackage;

import androidx.compose.runtime.j;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class bl2 {
    public static final DayOfWeek z = DayOfWeek.SUNDAY;
    public final g02 a;
    public final kotlinx.coroutines.CoroutineScope b;
    public zj2 c;
    public final androidx.compose.runtime.MutableState<Object> d;
    public final androidx.compose.runtime.MutableState<Object> e;
    public final dq7 f;
    public final androidx.compose.runtime.MutableState<Object> g;
    public final androidx.compose.runtime.MutableState<Object> h;
    public final androidx.compose.runtime.MutableState<Object> i;
    public final androidx.compose.runtime.MutableState<Object> j;
    public final androidx.compose.runtime.MutableState<Object> k;
    public final androidx.compose.runtime.MutableState<Object> l;
    public final androidx.compose.runtime.MutableState<Object> m;
    public final androidx.compose.runtime.MutableState<Object> n;
    public int o;
    public int p;
    public final androidx.compose.runtime.MutableState<Object> q;
    public final androidx.compose.runtime.MutableState<Object> r;
    public final androidx.compose.runtime.MutableState<Object> s;
    public kotlinx.coroutines.Job t;
    public kotlinx.coroutines.Job u;
    public int v;
    public boolean w;
    public int x;
    public uk2 y;

    public bl2(g02 g02Var, kotlinx.coroutines.CoroutineScope ye3Var, zj2 zj2Var) {
        ye3Var.getClass();
        this.a = g02Var;
        this.b = ye3Var;
        this.c = zj2Var;
        this.d = j.f("");
        vj4 vj4Var = vj4.a;
        this.e = j.f(vj4Var);
        this.f = j.c(0);
        this.g = j.f(vj4Var);
        this.h = j.f("");
        Boolean bool = Boolean.FALSE;
        this.i = j.f(bool);
        Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        zoneIdSystemDefault.getClass();
        LocalDate localDate = instantOfEpochMilli.atZone(zoneIdSystemDefault).toLocalDate();
        localDate.getClass();
        LocalDate localDateWithDayOfMonth = localDate.withDayOfMonth(1);
        localDateWithDayOfMonth.getClass();
        this.j = j.f(localDateWithDayOfMonth);
        this.k = j.f(null);
        this.l = j.f(wj4.a);
        this.m = j.f(null);
        this.n = j.f(null);
        this.o = 150;
        this.p = 150;
        this.q = j.f(Boolean.TRUE);
        this.r = j.f(bool);
        this.s = j.f(null);
        i();
    }

    public final boolean a(String str, t92 t92Var) {
        List list = t92Var.a;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (x16.d(((cz1) it.next()).a, str)) {
                this.v++;
                kotlinx.coroutines.Job wzaVar = this.u;
                if (wzaVar != null) {
                    wzaVar.cancel(null);
                }
                ((jra) this.n).setValue(str);
                this.o = 150;
                this.p = 150;
                this.y = null;
                c(t92Var);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, mc3 mc3Var) {
        wk2 wk2Var;
        if (mc3Var instanceof wk2) {
            wk2Var = (wk2) mc3Var;
            int i = wk2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                wk2Var.e = i - Integer.MIN_VALUE;
            } else {
                wk2Var = new wk2(this, mc3Var);
            }
        } else {
            wk2Var = new wk2(this, mc3Var);
        }
        Object objK = wk2Var.c;
        int i2 = wk2Var.e;
        if (i2 == 0) {
            ac5.d(objK);
            wk2Var.a = this;
            wk2Var.b = str;
            wk2Var.e = 1;
            objK = this.a.k(str, 150, 150, wk2Var);
            af3 af3Var = af3.a;
            if (objK == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = wk2Var.b;
            this = wk2Var.a;
            ac5.d(objK);
        }
        return Boolean.valueOf(this.a(str, (t92) objK));
    }

    public final void c(t92 t92Var) {
        ((jra) this.g).setValue(xne.e(t92Var.a, null, this.c));
        this.w = t92Var.b;
        ((jra) this.q).setValue(Boolean.valueOf(t92Var.c));
        ((jra) this.r).setValue(Boolean.TRUE);
        uk2 uk2Var = this.y;
        if (uk2Var != null) {
            this.y = null;
            int i = this.x + 1;
            this.x = i;
            tk2 tk2Var = uk2Var instanceof tk2 ? (tk2) uk2Var : null;
            ((jra) this.s).setValue(new vk2(tk2Var != null ? tk2Var.a : null, i));
        }
    }

    public final LocalDate d() {
        return (LocalDate) ((jra) this.j).getValue();
    }

    public final boolean e() {
        return ((Boolean) ((jra) this.i).getValue()).booleanValue();
    }

    public final int f() {
        return ((era) this.f).k();
    }

    public final List g() {
        return (List) ((jra) this.e).getValue();
    }

    public final List h() {
        return (List) ((jra) this.g).getValue();
    }

    public final void i() {
        int i = this.v + 1;
        this.v = i;
        String str = (String) ((jra) this.n).getValue();
        int i2 = this.o;
        int i3 = this.p;
        kotlinx.coroutines.Job wzaVar = this.u;
        if (wzaVar != null) {
            wzaVar.cancel(null);
        }
        this.u = qce.f(this.b, null, null, new yk2(this, str, i2, i3, i, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(boolean z2, mc3 mc3Var) {
        zk2 zk2Var;
        String str;
        String str2;
        if (mc3Var instanceof zk2) {
            zk2Var = (zk2) mc3Var;
            int i = zk2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                zk2Var.f = i - Integer.MIN_VALUE;
            } else {
                zk2Var = new zk2(this, mc3Var);
            }
        } else {
            zk2Var = new zk2(this, mc3Var);
        }
        Object obj = zk2Var.d;
        int i2 = zk2Var.f;
        androidx.compose.runtime.MutableState<Object> lr7Var = this.d;
        if (i2 == 0) {
            ac5.d(obj);
            String str3 = (String) zs2.K(f(), g());
            str = (String) ((jra) lr7Var).getValue();
            zk2Var.b = str3;
            zk2Var.c = str;
            zk2Var.a = z2;
            zk2Var.f = 1;
            Object objF = this.a.f(str, zk2Var);
            af3 af3Var = af3.a;
            if (objF == af3Var) {
                return af3Var;
            }
            str2 = str3;
            obj = objF;
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = zk2Var.a;
            str = zk2Var.c;
            str2 = zk2Var.b;
            ac5.d(obj);
        }
        List list = (List) obj;
        boolean zD = x16.d(str, (String) ((jra) lr7Var).getValue());
        kxb kxbVar = kxb.a;
        if (!zD) {
            return kxbVar;
        }
        ((jra) this.e).setValue(list);
        ((jra) this.h).setValue(d4b.p0(str).toString());
        dq7 dq7Var = this.f;
        if (!z2) {
            int iIndexOf = str2 == null ? -1 : g().indexOf(str2);
            ((era) dq7Var).m(iIndexOf >= 0 ? iIndexOf : 0);
            i();
            return kxbVar;
        }
        ((era) dq7Var).m(0);
        String str4 = (String) zs2.J(g());
        if (str4 == null) {
            i();
            return kxbVar;
        }
        this.y = new tk2(str4);
        ((jra) this.n).setValue(str4);
        this.o = 150;
        this.p = 150;
        i();
        return kxbVar;
    }

    public final void k(boolean z2) {
        androidx.compose.runtime.MutableState<Object> lr7Var = this.i;
        boolean z3 = z2 && !((Boolean) ((jra) lr7Var).getValue()).booleanValue();
        ((jra) lr7Var).setValue(Boolean.valueOf(z2));
        if (z3) {
            qce.f(this.b, null, null, new lj1(this, null, 21), 3);
        }
    }

    public final void l(String str) {
        jra jraVar = (jra) this.d;
        if (x16.d(jraVar.getValue(), str)) {
            return;
        }
        jraVar.setValue(str);
        kotlinx.coroutines.Job wzaVar = this.t;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        if (wzaVar != null) {
            wzaVar.cancel(null);
        }
        this.t = qce.f(this.b, null, null, new xk2(this, lc3Var, 1), 3);
    }

    public final void m(LocalDate localDate) {
        ((jra) this.k).setValue(localDate);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(String str, uu1 uu1Var, mc3 mc3Var) {
        al2 al2Var;
        if (mc3Var instanceof al2) {
            al2Var = (al2) mc3Var;
            int i = al2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                al2Var.e = i - Integer.MIN_VALUE;
            } else {
                al2Var = new al2(this, mc3Var);
            }
        } else {
            al2Var = new al2(this, mc3Var);
        }
        Object objK = al2Var.c;
        int i2 = al2Var.e;
        if (i2 == 0) {
            ac5.d(objK);
            al2Var.a = str;
            al2Var.b = uu1Var;
            al2Var.e = 1;
            objK = this.a.k(str, 150, 150, al2Var);
            af3 af3Var = af3.a;
            if (objK == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            uu1Var = al2Var.b;
            str = al2Var.a;
            ac5.d(objK);
        }
        t92 t92Var = (t92) objK;
        if (!((Boolean) uu1Var.invoke()).booleanValue() || !a(str, t92Var)) {
            return Boolean.FALSE;
        }
        int i3 = this.x + 1;
        this.x = i3;
        ((jra) this.s).setValue(new vk2(str, i3));
        return Boolean.TRUE;
    }
}
